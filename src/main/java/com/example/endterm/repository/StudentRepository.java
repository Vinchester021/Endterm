package com.example.endterm.repository;

import com.example.endterm.dto.StudentResponseDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<StudentResponseDto> findAll() {
        String sql = """
            SELECT 
                e.id,
                p.name,
                p.email,
                c.name AS course,
                c.level
            FROM enrollments e
            JOIN students s ON s.person_id = e.student_id
            JOIN persons p ON p.id = s.person_id
            JOIN courses c ON c.id = e.course_id
            ORDER BY e.id
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new StudentResponseDto(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("course"),
                        rs.getString("level")
                )
        );
    }

    public StudentResponseDto findById(int enrollmentId) {
        String sql = """
            SELECT 
                e.id,
                p.name,
                p.email,
                c.name AS course,
                c.level
            FROM enrollments e
            JOIN students s ON s.person_id = e.student_id
            JOIN persons p ON p.id = s.person_id
            JOIN courses c ON c.id = e.course_id
            WHERE e.id = ?
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                        new StudentResponseDto(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("email"),
                                rs.getString("course"),
                                rs.getString("level")
                        ),
                enrollmentId
        ).stream().findFirst().orElse(null);
    }
}
