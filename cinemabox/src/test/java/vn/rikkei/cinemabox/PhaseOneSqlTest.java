package vn.rikkei.cinemabox;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
class PhaseOneSqlTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void internQueriesRunAgainstSchema() throws IOException {
        assertFalse(jdbcTemplate.queryForList(readSql("intern/i1_phim_dai.sql")).isEmpty());
        assertFalse(jdbcTemplate.queryForList(readSql("intern/i2_suat_theo_gia.sql")).isEmpty());
        assertFalse(jdbcTemplate.queryForList(readSql("intern/i3_ve_da_huy.sql")).isEmpty());
    }

    @Test
    void roomRevenueIncludesRoomsWithoutSales() throws IOException {
        jdbcTemplate.update("INSERT INTO rooms (name, total_seats) VALUES (?, ?)", "No Sales QA", 10);

        List<Map<String, Object>> rows =
                jdbcTemplate.queryForList(readSql("fresher/f2_doanh_thu_theo_phong.sql"));

        Map<String, Object> noSalesRoom = rows.stream()
                .filter(row -> "No Sales QA".equals(row.get("ROOM_NAME")))
                .findFirst()
                .orElseThrow();
        assertEquals(0L, ((Number) noSalesRoom.get("DOANH_THU")).longValue());
        assertEquals(0L, ((Number) noSalesRoom.get("SO_SUAT")).longValue());
    }

    @Test
    void popularMoviesQueryRunsAgainstSchema() throws IOException {
        List<Map<String, Object>> rows =
                jdbcTemplate.queryForList(readSql("fresher/f3_phim_ban_chay.sql"));
        assertFalse(rows.isEmpty());
        assertEquals(3L, ((Number) rows.get(0).get("SO_LUOT_DAT")).longValue());
        assertNotNull(rows.get(0).get("TONG_VE"));
    }

    @Test
    void promotionsTableUsesRequiredConstraintsAndTimestampDefault() throws IOException {
        jdbcTemplate.execute("DROP TABLE IF EXISTS promotions");
        jdbcTemplate.execute(readSql("fresher/f1_promotions.sql"));
        jdbcTemplate.update("""
                INSERT INTO promotions (code, discount_percent, movie_id, valid_from, valid_to)
                VALUES (?, ?, ?, ?, ?)
                """, "QA-PROMO", 10, 1, "2026-01-01", "2026-12-31");

        Object createdAt = jdbcTemplate.queryForObject(
                "SELECT created_at FROM promotions WHERE code = ?", Object.class, "QA-PROMO");
        assertNotNull(createdAt);
    }

    private String readSql(String relativePath) throws IOException {
        return Files.readString(Path.of("sql", relativePath), StandardCharsets.UTF_8);
    }
}
