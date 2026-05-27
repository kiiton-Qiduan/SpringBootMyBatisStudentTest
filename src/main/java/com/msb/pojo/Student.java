package com.msb.pojo;

import lombok.*;

/**
 * @Author: 奇端
 * @Date: 2026/5/26 - 05 - 26 - 00:54
 * @Description: com.msb.pojo
 * @version: 1.0
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Student {
    private Integer id;
    private String name;
    private Integer age;
    private Double score;
}
