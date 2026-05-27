package com.msb.service.impl;

import com.github.pagehelper.*;
import com.msb.service.StudentService;
import com.msb.mapper.StudentMapper;
import com.msb.pojo.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author: 奇端
 * @Date: 2026/5/26 - 05 - 26 - 01:17
 * @Description: com.msb.Service.impl
 * @version: 1.0
 */
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;


    @Override
    public Student findStudentById(Integer id) {
        return studentMapper.findStudentById(id);
    }

    @Override
    public Integer save(Student student) {
        return studentMapper.save(student);
    }

    @Override
    public Integer update(Student student) {
        return studentMapper.update(student);
    }

    @Override
    public Integer delete(Integer id) {
        return studentMapper.delete(id);
    }

    @Override
    public PageInfo<Student> findAll(Integer pageNum, Integer pageSize) {


        PageHelper.startPage(pageNum,pageSize);
        List<Student> all = studentMapper.findAll();

        PageInfo<Student> info = new PageInfo<>(all);

        return info;
    }
}
