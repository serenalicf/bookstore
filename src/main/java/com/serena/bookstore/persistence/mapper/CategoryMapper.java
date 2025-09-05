package com.serena.bookstore.persistence.mapper;

import com.serena.bookstore.persistence.entity.Category;
import org.apache.ibatis.annotations.Many;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.mapping.FetchType;

import java.util.List;

@Mapper
public interface CategoryMapper {

    @Results(id = "categoryMap", value = {
            @Result(id = true, property = "id", column = "id"),
            @Result(property = "parentId", column = "parent_id"),
            @Result(property = "children", column = "id", many = @Many(select = "findChildrenByParentId", fetchType = FetchType.EAGER)) // one to many
    })
    @Select("select * from category where root = 1")
    List<Category> findAll();


    //find its child categories by parent category
    @ResultMap("categoryMap")
    @Select("select * from category where parent_id = #{parentId}")
    List<Category> findChildrenByParentId(int parentId);

    //find category by id
    @Results({
            @Result(id = true, property = "id", column="id"),
            @Result(property = "parentId", column = "parent_id")
    })
    @Select("select id, name, root, parent_id from category where id = #{id}")
    Category findById(int id);


}
