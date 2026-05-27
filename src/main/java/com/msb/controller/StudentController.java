package com.msb.controller;

import com.github.pagehelper.PageInfo;
import com.msb.pojo.Student;
import com.msb.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Author: 奇端
 * @Date: 2026/5/26 - 05 - 26 - 01:20
 * @Description: com.msb.controller
 * @version: 1.0
 */
@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    //    查询学生信息通过id
    @GetMapping("/student/{id}")
    public Student findStudentById(@PathVariable Integer id){
        return studentService.findStudentById(id);
    }
    //    增加学生信息
    @PostMapping("/student")
    public Integer save(@RequestBody Student student){
        return studentService.save(student);
    }
    //    修改学生信息
    @PutMapping("/student")
    public Integer update(@RequestBody Student student){
        return studentService.update(student);
    }
    //    删除学生信息
    @DeleteMapping("/student/{id}")
    public Integer delete(@PathVariable Integer id){
        return studentService.delete(id);
    }

    @GetMapping("/student/list")
    public PageInfo<Student> findAll(Integer pageNum,Integer pageSize){
        return studentService.findAll(pageNum,pageSize);
    }
}
