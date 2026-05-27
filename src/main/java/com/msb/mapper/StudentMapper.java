package com.msb.mapper;

import com.msb.pojo.Student;

import java.util.List;

/**
 * @Author: 奇端
 * @Date: 2026/5/26 - 05 - 26 - 00:56
 * @Description: com.msb.Mapper
 * @version: 1.0
 */
public interface StudentMapper {

//    查询学生信息通过id
    Student findStudentById(Integer id);
//    增加学生信息
    Integer save(Student student);
//    修改学生信息
    Integer update(Student student);
//    删除学生信息
    Integer delete(Integer id);

    List<Student> findAll();

}
