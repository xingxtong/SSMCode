package org.example.spring.tx.dao;

import org.example.spring.tx.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class BookDao {

    //使用template查实例
    @Autowired
    JdbcTemplate jdbcTemplate;

    public Book getBookById(Integer id){

        //1.定义查询sql
        String sql="SELECT * FROM saler1.book WHERE id=?";

        /**
         * 1.传入查询SQL
         * 2.要传入一个列映射表：RowMapper
         *      它的一个子类：BeanPropertyRowMapper<>
         * 3.传入参数为SQL里的？占位符替换的为真实数据
         */

        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Book.class), id);

    }

    //新增一个图书
    public int addBook(Book book){
        String sql="INSERT INTO saler1.book (book_name,price,stock) VALUES (?,?,?)";
        //jdbcTemplate里的插入要用update
        return jdbcTemplate.update(sql,book.getBookName(),book.getPrice(),book.getStock());
    }
}
