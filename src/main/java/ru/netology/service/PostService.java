package ru.netology.service;

import ru.netology.model.Post;
import ru.netology.repository.PostRepository;
import java.util.List;

public class PostService {
    private final PostRepository repository;

    public PostService(PostRepository repository) {
        this.repository = repository;
    }

    public List<Post> findAll() { return repository.findAll(); }
    public Post findById(long id) { return repository.findById(id); }
    public Post save(Post post) { return repository.save(post); }
    public void deleteById(long id) { repository.deleteById(id); }
}