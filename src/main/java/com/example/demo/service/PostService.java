package com.example.demo.service;

import com.example.demo.dto.CreatePost;
import com.example.demo.dto.PostResponse;
import com.example.demo.dto.UpdatePost;
import com.example.demo.entity.Post;
import com.example.demo.exception.PostNotFoundException;
import com.example.demo.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // 게시글 생성
    public PostResponse create(
            CreatePost request
    ) {
        // CreatePost에 담겨져있는 데이터를 토대로 Entity 생성
        Post post = new Post(
                request.getTitle(),
                request.getContents()
        );

        Post savedPost = postRepository.save(post); // insert

        return new PostResponse(savedPost);
    }

    // 게시글 단건 조회
    public PostResponse findById(Long id) {
        // select * from posts where id = ?
        Post findPost = getElseThrow(id);

        // entity -> dto
        return new PostResponse(findPost);
    }

    // 전체 조회
    public List<PostResponse> findAll() {
        /*
        List<PostResponse> postResponseList = new ArrayList<>();

        // select * from posts;
        List<Post> postList = postRepository.findAll();
        // List<Post> -> List<PostResponse>
        for (Post post : postList) {
            // Post -> PostResponse
            PostResponse response = new PostResponse(post);
            postResponseList.add(response);
        }

        return postResponseList;
        */
        // 람다 & 스트림
        return postRepository.findAll().stream()
                .map(PostResponse::new)
                .toList();
    }

    // 수정
    @Transactional
    public PostResponse update(
            Long id,
            UpdatePost request
    ) {
        // 수정할 대상의 고유 ID로 조회
        Post findPost = getElseThrow(id);

        // 수정할 대상에 수정할 데이터를 활용해서 데이터 수정
        findPost.update(
                request.getTitle(),
                request.getContents()
        );

        // 변경 감지: 조회해온 entity에 데이터가 수정된걸 감지해서 Update
        return new PostResponse(findPost);
    }

    public void delete(Long id) {
        Post findPost = getElseThrow(id);

        postRepository.delete(findPost); // delete
    }

    private Post getElseThrow(Long id) {
        return postRepository.findById(id).orElseThrow(
                () -> new PostNotFoundException("해당 게시글은 존재하지 않습니다.")
        );
    }

}
