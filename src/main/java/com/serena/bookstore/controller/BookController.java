package com.serena.bookstore.controller;

import com.github.pagehelper.Page;
import com.serena.bookstore.core.BaseResult;
import com.serena.bookstore.core.DataResult;
import com.serena.bookstore.core.PaginationResult;
import com.serena.bookstore.persistence.entity.Book;
import com.serena.bookstore.persistence.entity.Comment;
import com.serena.bookstore.service.BookService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/{id}")
    public ResponseEntity<BaseResult> getBook(@PathVariable int id) {
        Book book = bookService.getBook(id);
        if (book != null) {
            List<Book> books = new ArrayList<>();
            books.add(book);
            translateBookImgUrl(books);
            DataResult<Book> result = new DataResult<>();
            result.setCode(HttpStatus.OK.value());
            result.setMsg("success");
            result.setData(book);
            return ResponseEntity.ok(result);
        } else {
            BaseResult baseResult = new BaseResult(HttpStatus.BAD_REQUEST.value(), "Invalid Params");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(baseResult);
        }
    }

    @GetMapping("/hot")
    public ResponseEntity<BaseResult> getHotBooks() {
        List<Book> books = bookService.getBooksByHot();
        translateBookImgUrl(books);
        DataResult<List<Book>> result = new DataResult<>();
        result.setCode(HttpStatus.OK.value());
        result.setMsg("success");
        result.setData(books);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/new")
    public ResponseEntity<BaseResult> getNewBooks() {
        List<Book> books = bookService.getBooksByNew();
        translateBookImgUrl(books);
        DataResult<List<Book>> result = new DataResult<>();
        result.setCode(HttpStatus.OK.value());
        result.setMsg("success");
        result.setData(books);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<BaseResult> getCategoryBooks(@PathVariable int id,
                                                       @RequestParam int pageNum,
                                                       @RequestParam int pageSize) {
        List<Book> books = bookService.getCategoryBooksByPage(id, pageNum, pageSize);
        return getPaginationResult(books);

    }

    @GetMapping("/search")
    public ResponseEntity<BaseResult> searchBooks(@RequestParam String keyword, @RequestParam int pageNum, @RequestParam int pageSize) {
        List<Book> books = bookService.getKeywordBooksByPage(keyword, pageNum, pageSize);
        return getPaginationResult(books);
    }

    @GetMapping("/{id}/comment")
    public ResponseEntity<BaseResult> getBookComment(@PathVariable int id) {
        List<Comment> comments = bookService.getCommentsByBookId((id));

        DataResult result = new DataResult<>();
        result.setCode(HttpStatus.OK.value());
        result.setMsg("success");
        result.setData(comments);
        return ResponseEntity.ok(result);
    }

    private ResponseEntity<BaseResult> getPaginationResult(List<Book> books) {
        long total = ((Page) books).getTotal();
        translateBookImgUrl(books);
        PaginationResult<List<Book>> result = new PaginationResult<>();
        result.setCode(HttpStatus.OK.value());
        result.setMsg("success");
        result.setData(books);
        result.setTotal(total);
        return ResponseEntity.ok(result);
    }


    private void translateBookImgUrl(List<Book> books) {
        for (Book book : books) {
            book.setImgUrl(getServerInfo() + "/img" + book.getImgUrl());
            book.setImgBigUrl((getServerInfo() + "/img" + book.getImgBigUrl()));
        }
    }

    private String getServerInfo() {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        StringBuilder sb = new StringBuilder();
        HttpServletRequest request = requestAttributes.getRequest();
        sb.append(request.getContextPath());
        return sb.toString();
    }
}
