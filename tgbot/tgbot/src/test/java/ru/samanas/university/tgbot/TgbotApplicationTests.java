package ru.samanas.university.tgbot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import ru.samanas.university.tgbot.tgbot.TgbotApplication;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = TgbotApplication.class)  // ← добавляем ссылку на основной класс
class TgbotApplicationTests {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void testUserExists() {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users WHERE id = 1", Integer.class);
        assertThat(count).isEqualTo(1);
    }
}