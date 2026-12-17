package com.mak__flytravel.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AirlineService {

    // প্রয়োজন অনুযায়ী আপনার MySQL টেবিল ও কলামের নাম এখানে পরিবর্তন করুন
    private static final String TABLE_AIRLINES = "airlines";
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_CODE = "code";
    private static final String COL_STATUS = "status";

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AirlineService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List getAllAirlines() {
        String sql = "SELECT * FROM " + TABLE_AIRLINES + " ORDER BY " + COL_ID + " DESC";
        return jdbcTemplate.queryForList(sql);
    }

    public Map getAirlineById(Long id) {
        String sql = "SELECT * FROM " + TABLE_AIRLINES + " WHERE " + COL_ID + " = ?";
        List rows = jdbcTemplate.queryForList(sql, id);
        return rows.isEmpty() ? null : (Map) rows.get(0);
    }

    public int createAirline(String name, String code, String status) {
        String sql = "INSERT INTO " + TABLE_AIRLINES + " (" + COL_NAME + ", " + COL_CODE + ", " + COL_STATUS + ") VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, name, code, status);
    }

    public int updateAirlineStatus(Long id, String status) {
        String sql = "UPDATE " + TABLE_AIRLINES + " SET " + COL_STATUS + " = ? WHERE " + COL_ID + " = ?";
        return jdbcTemplate.update(sql, status, id);
    }

    public int deleteAirline(Long id) {
        String sql = "DELETE FROM " + TABLE_AIRLINES + " WHERE " + COL_ID + " = ?";
        return jdbcTemplate.update(sql, id);
    }
}
