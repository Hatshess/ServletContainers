package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.model.Post;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Stub
@Repository
public class PostRepository {
    private final Map<Long, Post> posts = new ConcurrentHashMap<>();
    private final AtomicLong lastId = new AtomicLong(0L);

    public PostRepository() {
        // Добавляем тестовые данные при инициализации
        var post1 = new Post(1, "Hello, world!");
        var post2 = new Post(2, "Java is great");
        var post3 = new Post(3, "Servlets are low-level but powerful");

        posts.put(post1.getId(), post1);
        posts.put(post2.getId(), post2);
        posts.put(post3.getId(), post3);

        lastId.set(3); // Синхронизируем счётчик
    }

    public List<Post> all() {
        return new ArrayList<>(posts.values());
    }

    public Optional<Post> getById(long id) {
        return Optional.ofNullable(posts.get(id));
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            long newId = lastId.incrementAndGet();
            post.setId(newId);
        }
        posts.put(post.getId(), post);
        return post;
    }

    public void removeById(long id) {
        posts.remove(id);
    }
}

