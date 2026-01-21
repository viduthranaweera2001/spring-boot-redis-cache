package com.example.spring_boot_redis_cache.controller.response;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class StudentListItem implements Serializable {

    private Long id;
    private String name;
}
