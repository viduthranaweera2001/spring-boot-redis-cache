package com.example.spring_boot_redis_cache.controller;

import com.example.spring_boot_redis_cache.controller.response.StudentListItem;
import com.example.spring_boot_redis_cache.controller.response.StudentListResponse;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class StudentController {

    //static key
    @GetMapping(value = "/students")
    @Cacheable(cacheNames = {"studentItemCache"}, key = "'student_key'")
    public StudentListResponse getAll(){

        System.out.println("getting all students (Not from cache)");

        StudentListItem studentListItem1 = StudentListItem.builder()
                .id(1L)
                .name("viduth")
                .build();

        StudentListItem studentListItem2 = StudentListItem.builder()
                .id(1L)
                .name("ranaweera")
                .build();

        return StudentListResponse.builder()
                .studentListItems(List.of(studentListItem1, studentListItem2))
                .build();
    }


    //get path variable as cache key
    @GetMapping(value = "/students/{student-id}/students")
    @Cacheable(cacheNames = {"studentItemCache"}, key = "#studentId")
    public StudentListResponse getAllStudentsByStudentId(@PathVariable("student-id") Long studentId) {

        System.out.println("getting all students (Not from cache)");
        StudentListItem studentListItem1 = StudentListItem
                .builder()
                .id(1L)
                .name("Viduth")
                .build();

        StudentListItem studentListItem2 = StudentListItem.builder()
                .id(2L)
                .name("Ranaweera")
                .build();

        return StudentListResponse.builder()
                .studentListItems(List.of(studentListItem1, studentListItem2))
                .build();
    }


    //delete all keys associated with cache
    @DeleteMapping("/students")
    @CacheEvict(cacheNames = {"studentItemCache"}, allEntries = true)
    public void deleteAllEntriesInCache() {
        System.out.println("deleting all students in given cache");
    }


    //delete only the specific key stored in the cache
    @DeleteMapping("/students/{student-id}/students")
    @CacheEvict(cacheNames = {"studentItemCache"}, key = "#studentId")
    public void deleteAll(@PathVariable("student-id") Long studentId) {
        System.out.println("delete specific entry in the given cache");
    }


    //update the cache
    @PutMapping("/students/{student-id}/students")
    @CachePut(cacheNames = {"studentItemCache"}, key = "#studentId")
    public StudentListResponse updateCache(@PathVariable("student-id") Long studentId) {
        System.out.println("updating the cache ");
        StudentListItem studentListItem1 = StudentListItem
                .builder()
                .id(1L)
                .name("viduth - Updated")
                .build();

        StudentListItem studentListItem2 = StudentListItem.builder()
                .id(2L)
                .name("Ranaweera - Updated")
                .build();

        return StudentListResponse.builder()
                .studentListItems(List.of(studentListItem1, studentListItem2))
                .build();
    }


    //caching (combining all operation in one annotation)
    @GetMapping("/students/{student-id}/remove-and-update")
    @Caching(
            evict = {@CacheEvict(value = "studentItemCache", allEntries = true)},
            put = {@CachePut(value = "newItemCache", key = "#studentId")}
    )
    public StudentListResponse deleteAndUpdate(@PathVariable("student-id") Long studentId) {
        System.out.println(" updating the cache ");
        StudentListItem studentListItem1 = StudentListItem
                .builder()
                .id(1L)
                .name("Viduth - 1")
                .build();

        StudentListItem studentListItem2 = StudentListItem.builder()
                .id(2L)
                .name("Ranaweera - 2")
                .build();

        return StudentListResponse.builder()
                .studentListItems(List.of(studentListItem1, studentListItem2))
                .build();
    }
}
