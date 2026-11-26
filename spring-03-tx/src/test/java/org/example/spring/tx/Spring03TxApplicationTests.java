package org.example.spring.tx;

import org.example.spring.tx.dao.BookDao;
import org.example.spring.tx.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;

@SpringBootTest
class Spring03TxApplicationTests {

    @Autowired
    DataSource dataSource;

    /**
     * 用于增删改查的类
     */

    @Autowired
    JdbcTemplate jdbcTemplate;
    @Autowired
    BookDao bookDao;

    @Test
    void testAdd(){
        Book book = new Book();
        book.setBookName("元神");
        book.setPrice(new BigDecimal(10));
        book.setStock(100);
        bookDao.addBook(book);
        System.out.println(bookDao.getBookById(3));
    }


    @Test
    void t1() {
        Book book = bookDao.getBookById(1);
        System.out.println(book);
    }

    @Test
    void contextLoads() throws SQLException {
        Connection connection = dataSource.getConnection();
        System.out.println(connection);
        connection.close();
    }

}
