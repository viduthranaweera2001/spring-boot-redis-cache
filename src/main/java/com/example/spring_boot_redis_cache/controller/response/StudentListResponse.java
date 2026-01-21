package com.example.spring_boot_redis_cache.controller.response;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
public class StudentListResponse implements Serializable {

    private List<StudentListItem> studentListItems;
}
