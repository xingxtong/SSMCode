package org.example.spring.tx.Service.Impl;

import org.example.spring.tx.Service.UserService;
import org.example.spring.tx.dao.AccountDao;
import org.example.spring.tx.dao.BookDao;
import org.example.spring.tx.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    AccountDao accountDao;

    @Autowired
    BookDao bookDao;

    /**
     *
     * @param username 用户名
     * @param bookId   书的ID
     * @param num      买几本书
     * @return 买书是否成功
     */

    @Transactional
    @Override
    public boolean buyBookById(String username, Integer bookId, Integer num) {
        Book book = bookDao.getBookById(bookId);
        //要购买的数量与单价的乘积
        BigDecimal count = book.getPrice().multiply(BigDecimal.valueOf(num));
        //扣钱
        int i = accountDao.buyBook(username, count);
        //扣库存
        int k = bookDao.updateStockById(book.getId(), num);
        int k1 = 10 / 0;
        return i != 0 && k != 0;
    }
}
