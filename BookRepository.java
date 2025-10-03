package com.example.jdbc;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {

    private final JdbcTemplate template;
    private final RowMapper<Book> bookRowMapper;

    public BookRepository(JdbcTemplate template) {
        this.template = template;
        this.bookRowMapper = new BeanPropertyRowMapper<>(Book.class);
    }

    public List<Book> findAll () {
        String sql = "SELECT * FROM Books";
        return template.query(sql, bookRowMapper);
    }

    public Optional<Book> findById (Long id) {
        String sql = "SELECT * FROM Books where id = ?";
        List<Book> books = template.query(sql, bookRowMapper, id);
        if (books.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.of(books.get(0));
        }
    }

    public Book save (Book book) {
        String sql = "INSERT INTO Books (title, author, publication_year) VALUES(?,?,?)";
        template.update(sql, book.getTitle(), book.getAuthor(), book.getPublicationYear());
        return book;
    }

    public Book update (Long id, Book updateBook) {
        String sql = "UPDATE Books SET title=?, author=?, publication_year=? WHERE id=?";
        template.update(sql, updateBook.getTitle(), updateBook.getAuthor(), updateBook.getPublicationYear(), id);
        return updateBook;
    }

    public void deleteById (Long id) {
        String sql = "DELETE FROM Books WHERE id=?";
        template.update(sql, id);
    }
}
