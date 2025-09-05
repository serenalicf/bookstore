package com.serena.bookstore.persistence.mapper;

import com.serena.bookstore.persistence.entity.Book;
import com.serena.bookstore.persistence.entity.BookDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.One;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.mapping.FetchType;

import java.util.List;

@Mapper
public interface BookMapper {

    //get hot books
    @Results(id = "bookMap", value = {
            @Result(id = true, property = "id", column = "id"),
            @Result(property = "imgUrl", column = "img"),
            @Result(property = "imgBigUrl", column = "img_big")
    })
    @Select("select id, title, author, price, discount, img, img_big, inventory from books where is_hot = 1")
    List<Book> findBooksByHot();

    //get new books
    @ResultMap("bookMap")
    @Select("select id, title, author, price, discount, img, img_big, inventory from books where is_new = 1")
    List<Book> findBooksByNew();

    //get book by book id
    @Results(id = "bookDetailMap", value = {
            @Result(id = true, property = "id", column = "id"),
            @Result(property = "imgUrl", column = "img"),
            @Result(property = "imgBigUrl", column = "img_big"),
            @Result(property = "newness", column = "is_new"),
            @Result(property = "hot", column = "is_hot"),
            @Result(property = "specialOffer", column = "is_special_offer"),
            @Result(property = "category", column = "category_id", one = @One(select =
                    "om.serena.book.persistence.mapper.CategoryMapper.findByid", fetchType = FetchType.EAGER))
    })
    @Select("select * from books where id = #{id}")
    BookDetail findById(int id);

    //paginated query books under certain category
    @ResultMap("bookMap")
    @Select("select id, title, author, price, discount, img, img_big, inventory, publish_date, book_concern, breif from books where category_id = #{categoryId}")
    List<Book> findCategoryBooksByPage(int categoryId, @Param("pageNum") int pageNum,
                                       @Param("pageSize") int pageSize);


    //paginated query books by keyword
    @ResultMap("bookMap")
    @Select("select id, title, author, price, discount, img, img_big, inventory, publish_date, book_concern, breif from books where title like '%${keyword}%'")
    List<Book> findKeywordBooksByPage(String keyword, @Param("pageNum") int pageNum,
                                      @Param("pageSize") int pageSize);

    //get all books by category id
    //paginated query books under certain category
    @ResultMap("bookMap")
    @Select("select id, title, author, price, discount, img, img_big, inventory, publish_date, book_concern, breif from books where category_id = #{categoryId}")
    List<Book> findBooksByCategory(int categoryId);

    //fuzzy search all books by keywords
    @ResultMap("bookMap")
    @Select("select id, title, author, price, discount, img, img_big, inventory, publish_date, book_concern, breif from books where title like '%${keyword}%'")
    List<Book> findBooksByKeyword(String keyword);


}
