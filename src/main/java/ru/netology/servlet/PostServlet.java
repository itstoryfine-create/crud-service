package ru.netology.servlet;

import ru.netology.constants.HttpMethodConstants;
import ru.netology.model.Post;
import ru.netology.repository.PostRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/posts/*")
public class PostServlet extends HttpServlet {
    private final PostRepository repository = new PostRepository();
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String method = req.getMethod();
        String path = req.getRequestURI();

        if (path.equals("/api/posts")) {
            if (HttpMethodConstants.GET.equals(method)) {
                getAllPosts(resp);
                return;
            }
            if (HttpMethodConstants.POST.equals(method)) {
                createPost(req, resp);
                return;
            }
        } else if (path.matches("/api/posts/\\d+")) {
            long id = Long.parseLong(path.substring("/api/posts/".length()));
            if (HttpMethodConstants.GET.equals(method)) {
                getPostById(id, resp);
                return;
            }
            if (HttpMethodConstants.DELETE.equals(method)) {
                deletePost(id, resp);
                return;
            }
            if (HttpMethodConstants.PUT.equals(method)) {
                updatePost(id, req, resp);
                return;
            }
        }
        resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
    }

    private void getAllPosts(HttpServletResponse resp) throws IOException {
        List<Post> posts = repository.findAll();
        resp.setContentType("application/json");
        mapper.writeValue(resp.getWriter(), posts);
    }

    private void getPostById(long id, HttpServletResponse resp) throws IOException {
        Post post = repository.findById(id);
        if (post == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        resp.setContentType("application/json");
        mapper.writeValue(resp.getWriter(), post);
    }

    private void createPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Post post = mapper.readValue(req.getReader(), Post.class);
        if (post.getId() == 0) {
            Post saved = repository.save(post);
            resp.setStatus(HttpServletResponse.SC_CREATED);
            mapper.writeValue(resp.getWriter(), saved);
        } else {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    private void updatePost(long id, HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Post post = mapper.readValue(req.getReader(), Post.class);
        post.setId(id);
        try {
            Post updated = repository.save(post);
            resp.setContentType("application/json");
            mapper.writeValue(resp.getWriter(), updated);
        } catch (IllegalArgumentException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void deletePost(long id, HttpServletResponse resp) {
        repository.deleteById(id);
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}