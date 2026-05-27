package com.msb.service;

import com.github.pagehelper.PageInfo;
import com.msb.pojo.Student;

/**
 * @Author: 奇端
 * @Date: 2026/5/26 - 05 - 26 - 01:16
 * @Description: com.msb.Service
 * @version: 1.0
 */
public interface StudentService {

    //    查询学生信息通过id
    Student findStudentById(Integer id);
    //    增加学生信息
    Integer save(Student student);
    //    修改学生信息
    Integer update(Student student);
    //    删除学生信息
    Integer delete(Integer id);

    PageInfo<Student> findAll(Integer pageNum, Integer pageSize);

}
