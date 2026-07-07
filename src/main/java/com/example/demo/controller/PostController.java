package com.example.demo.controller;

import com.example.demo.dto.CreatePost;
import com.example.demo.dto.PostResponse;
import com.example.demo.dto.UpdatePost;
import com.example.demo.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    // 생성
    @PostMapping("/posts")
    public ResponseEntity<PostResponse> create(@RequestBody CreatePost request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.create(request));
    }

    // 단건 조회
    @GetMapping("/posts/{id}")
    public ResponseEntity<PostResponse> findById(@PathVariable Long id){
        return ResponseEntity.ok(postService.findById(id));
    }

    // 전체 조회
    @GetMapping("/posts")
    public ResponseEntity<List<PostResponse>> findAll() {
        return ResponseEntity.ok(postService.findAll());
    }

    // 수정
    @PutMapping("/posts/{id}")
    public ResponseEntity<PostResponse> update(@PathVariable Long id, @RequestBody UpdatePost request) {
        return ResponseEntity.ok(postService.update(id, request));
    }

    // 삭제
    @DeleteMapping("/posts/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        postService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
