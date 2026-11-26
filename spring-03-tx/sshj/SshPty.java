import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.connection.channel.direct.Session;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.*;

public class SshPty {
    static BlockingQueue<String> outQ = new LinkedBlockingQueue<>();

    public static void main(String[] args) throws Exception {
        String host = args[0]; int port = Integer.parseInt(args[1]);
        String user = args[2], pass = args[3], command = args[4];
        long timeout = args.length > 5 ? Long.parseLong(args[5]) : 30000;
        SSHClient ssh = new SSHClient();
        ssh.addHostKeyVerifier((h, p, k) -> true);
        ssh.setConnectTimeout(15000);
        ssh.setTimeout(60000);
        ssh.connect(host, port);
        try {
            ssh.authPassword(user, pass);
            try (Session s = ssh.startSession()) {
                s.allocatePTY("xterm", 200, 50, 0, 0, new java.util.HashMap<>());
                Session.Command cmd = s.exec(command);
                Thread t = new Thread(() -> {
                    try (InputStream in = cmd.getInputStream();
                         BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                        StringBuilder sb = new StringBuilder();
                        int c; long last = System.currentTimeMillis();
                        while ((c = r.read()) != -1) {
                            char ch = (char) c;
                            if (ch == '\r') continue;
                            sb.append(ch);
                            if (ch == '\n' || System.currentTimeMillis() - last > 300) {
                                if (sb.length() > 0) { outQ.add(sb.toString()); sb.setLength(0); }
                            }
                            last = System.currentTimeMillis();
                        }
                        if (sb.length() > 0) outQ.add(sb.toString());
                    } catch (IOException e) { /* closed */ }
                });
                t.setDaemon(true); t.start();
                long end = System.currentTimeMillis() + timeout;
                while (System.currentTimeMillis() < end) {
                    String line = outQ.poll(500, TimeUnit.MILLISECONDS);
                    if (line != null) System.out.print(line);
                    if (!t.isAlive()) break;
                }
                System.err.println("\n[EXIT:" + (cmd.getExitStatus() >= 0 ? cmd.getExitStatus() : "n/a") + "]");
                try { cmd.close(); } catch (Exception ignored) {}
            }
        } finally {
            ssh.disconnect();
        }
    }
}
