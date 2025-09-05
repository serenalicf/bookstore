//package com.serena.book.service.jpa;
//
//
//import com.serena.book.persistence.jpa.Book;
//import com.serena.book.persistence.entity.Comment;
//import com.serena.book.persistence.mapper.CommentMapper;
//import com.serena.book.repository.BookRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class BookJpaService {
//    @Autowired
//    private BookRepository bookRepository;
//
//    @Autowired
//    private CommentMapper commentMapper;
//
//    public Optional<Book> getBookById(int id) {
//        return bookRepository.findById(id);
//    }
//
//    public List<Book> getBooksByHot() {
//        return bookRepository.findByIsHot();
//    }
//
//    public List<Book> getBooksByNew() {
//        return bookRepository.findByIsNew();
//    }
//
////    public BookDetail getBook(int id) {
////        return bookRepository.findById(id).get();
////    }
//
//    public Page<Book> getCategoryBooksByPage(Long categoryId, int pageNum, int pageSize) {
//        Pageable pageable = PageRequest.of(pageNum - 1, pageSize);
//        return bookRepository.findByCategoryId(categoryId, pageable);
//    }
//
//    public Page<Book> getKeywordBooksByPage(String keyword, int pageNum, int pageSize) {
//        Pageable pageable = PageRequest.of(pageNum - 1, pageSize);
//
//        // Use one of the repository methods
//        return bookRepository.findByTitleContaining(keyword, pageable);
//    }
//
//    public List<Comment> getCommentsByBookId(int bookId) {
//        return commentMapper.findByBookId(bookId);
//    }
//}
