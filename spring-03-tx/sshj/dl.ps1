[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
$ProgressPreference='SilentlyContinue'
New-Item -ItemType Directory -Force sshj/lib | Out-Null
$urls = @(
 'https://repo1.maven.org/maven2/com/hierynomus/sshj/0.27.0/sshj-0.27.0.jar',
 'https://repo1.maven.org/maven2/org/slf4j/slf4j-api/1.7.36/slf4j-api-1.7.36.jar',
 'https://repo1.maven.org/maven2/org/bouncycastle/bcprov-jdk18on/1.78.1/bcprov-jdk18on-1.78.1.jar',
 'https://repo1.maven.org/maven2/org/bouncycastle/bcpkix-jdk18on/1.78.1/bcpkix-jdk18on-1.78.1.jar',
 'https://repo1.maven.org/maven2/org/bouncycastle/bcutil-jdk18on/1.78.1/bcutil-jdk18on-1.78.1.jar',
 'https://repo1.maven.org/maven2/com/jcraft/jzlib/1.1.3/jzlib-1.1.3.jar'
)
foreach ($u in $urls) {
  $f = 'sshj/lib/' + ($u -split '/')[-1]
  if (-not (Test-Path $f)) {
    try { Invoke-WebRequest -Uri $u -OutFile $f -UseBasicParsing -TimeoutSec 60; Write-Host "OK $f" }
    catch { Write-Host "FAIL $u :: $($_.Exception.Message)" }
  } else { Write-Host "HAVE $f" }
}
