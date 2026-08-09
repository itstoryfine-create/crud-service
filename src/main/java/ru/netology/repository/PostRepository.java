package ru.netology.repository;

import ru.netology.model.Post;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PostRepository {
    private final ConcurrentHashMap<Long, Post> posts = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public Post save(Post post) {
        long id = post.getId();
        if (id == 0) {
            long newId = counter.getAndIncrement();
            post.setId(newId);
            posts.put(newId, post);
            return post;
        } else {
            if (posts.containsKey(id)) {
                posts.put(id, post);
                return post;
            } else {
                throw new IllegalArgumentException("Post with id " + id + " not found");
            }
        }
    }

    public List<Post> findAll() {
        return new ArrayList<>(posts.values());
    }

    public Post findById(long id) {
        return posts.get(id);
    }

    public void deleteById(long id) {
        posts.remove(id);
    }
}