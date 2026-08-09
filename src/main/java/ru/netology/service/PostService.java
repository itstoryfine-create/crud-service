package ru.netology.service;

import ru.netology.model.Post;
import ru.netology.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PostService {
    private final PostRepository repository;

    @Autowired
    public PostService(PostRepository repository) {
        this.repository = repository;
    }

    public List<Post> findAll() { return repository.findAll(); }
    public Post findById(long id) { return repository.findById(id); }
    public Post save(Post post) { return repository.save(post); }
    public void deleteById(long id) { repository.deleteById(id); }
}