package io.rushhour;

import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Api {

    private final JdbcTemplate db;

    public Api(JdbcTemplate db) {
        this.db = db;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {

        Integer result = db.queryForObject(
            "select 1",
            Integer.class
        );

        return Map.of(
            "status", "ok",
            "databaseCheck", result
        );
    }
}