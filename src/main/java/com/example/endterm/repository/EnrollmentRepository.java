package com.example.endterm.repository;

import com.example.endterm.dto.EnrollmentResponseDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.sql.Date;
import java.util.List;

@Repository
public class EnrollmentRepository {

    private final JdbcTemplate jdbcTemplate;

    public EnrollmentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<EnrollmentResponseDto> findAll() {
        String sql = """
            SELECT id, student_id, course_id, enrolled_at
            FROM enrollments
            ORDER BY id
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new EnrollmentResponseDto(
                        rs.getInt("id"),
                        rs.getInt("student_id"),
                        rs.getInt("course_id"),
                        rs.getDate("enrolled_at").toLocalDate()
                )
        );
    }

    public EnrollmentResponseDto findById(int id) {
        String sql = """
            SELECT id, student_id, course_id, enrolled_at
            FROM enrollments
            WHERE id = ?
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                        new EnrollmentResponseDto(
                                rs.getInt("id"),
                                rs.getInt("student_id"),
                                rs.getInt("course_id"),
                                rs.getDate("enrolled_at").toLocalDate()
                        ),
                id
        ).stream().findFirst().orElse(null);
    }

    public int insert(int studentId, int courseId, java.time.LocalDate enrolledAt) {
        String sql = """
            INSERT INTO enrollments(student_id, course_id, enrolled_at)
            VALUES (?, ?, ?)
            RETURNING id
        """;

        Integer newId = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                studentId,
                courseId,
                Date.valueOf(enrolledAt)
        );

        return newId == null ? 0 : newId;
    }

    public int update(int id, int studentId, int courseId, java.time.LocalDate enrolledAt) {
        String sql = """
            UPDATE enrollments
            SET student_id = ?, course_id = ?, enrolled_at = ?
            WHERE id = ?
        """;

        return jdbcTemplate.update(sql,
                studentId,
                courseId,
                Date.valueOf(enrolledAt),
                id
        );
    }

    public int delete(int id) {
        String sql = "DELETE FROM enrollments WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
