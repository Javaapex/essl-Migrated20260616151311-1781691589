package com.example.project.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceRecordTest {

    @Mock
    private AttendanceRecord attendanceRecord;

    @BeforeEach
    void setup() {
        attendanceRecord = new AttendanceRecord();
    }

    @Test
    void testGetUserId() {
        attendanceRecord.setUserId("testUser");
        assertEquals("testUser", attendanceRecord.getUserId());
    }

    @Test
    void testSetUserId() {
        attendanceRecord.setUserId("testUser");
        assertEquals("testUser", attendanceRecord.getUserId());
    }

    @Test
    void testGetUserName() {
        attendanceRecord.setUserName("testUser");
        assertEquals("testUser", attendanceRecord.getUserName());
    }

    @Test
    void testSetUserName() {
        attendanceRecord.setUserName("testUser");
        assertEquals("testUser", attendanceRecord.getUserName());
    }

    @Test
    void testGetDate() {
        attendanceRecord.setDate(LocalDate.now());
        assertEquals(LocalDate.now(), attendanceRecord.getDate());
    }

    @Test
    void testSetDate() {
        attendanceRecord.setDate(LocalDate.now());
        assertEquals(LocalDate.now(), attendanceRecord.getDate());
    }

    @Test
    void testGetInTime() {
        attendanceRecord.setInTime(LocalDateTime.now());
        assertEquals(LocalDateTime.now(), attendanceRecord.getInTime());
    }

    @Test
    void testSetInTime() {
        attendanceRecord.setInTime(LocalDateTime.now());
        assertEquals(LocalDateTime.now(), attendanceRecord.getInTime());
    }

    @Test
    void testGetOutTime() {
        attendanceRecord.setOutTime(LocalDateTime.now());
        assertEquals(LocalDateTime.now(), attendanceRecord.getOutTime());
    }

    @Test
    void testSetOutTime() {
        attendanceRecord.setOutTime(LocalDateTime.now());
        assertEquals(LocalDateTime.now(), attendanceRecord.getOutTime());
    }

    @Test
    void testGetDuration() {
        attendanceRecord.setInTime(LocalDateTime.now());
        attendanceRecord.setOutTime(LocalDateTime.now().plusHours(1).plusMinutes(30));
        assertEquals("1h 30m", attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDuration() {
        attendanceRecord.setInTime(LocalDateTime.now());
        attendanceRecord.setOutTime(LocalDateTime.now().plusHours(1).plusMinutes(30));
        attendanceRecord.updateDuration();
        assertEquals("1h 30m", attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDurationNullInTime() {
        attendanceRecord.setOutTime(LocalDateTime.now());
        assertThrows(NullPointerException.class, () -> attendanceRecord.updateDuration());
    }

    @Test
    void testUpdateDurationNullOutTime() {
        attendanceRecord.setInTime(LocalDateTime.now());
        assertThrows(NullPointerException.class, () -> attendanceRecord.updateDuration());
    }

    @Test
    void testUpdateDurationBothNull() {
        assertThrows(NullPointerException.class, () -> attendanceRecord.updateDuration());
    }
}