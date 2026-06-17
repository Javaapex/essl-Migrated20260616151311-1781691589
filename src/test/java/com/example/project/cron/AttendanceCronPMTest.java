package com.example.project.cron;

import com.example.project.controller.AttendanceController;
import com.example.project.service.WeeklyAttendanceReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceCronPMTest {

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceController attendanceController;

    @InjectMocks
    private AttendanceCronPM attendanceCronPM;

    @BeforeEach
    public void setup() {
        attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
    }

    @Test
    public void testSendDailyEmail_NoArgs() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenReturn("Email sent");

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    public void testSendDailyEmail_ThrowsException() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenThrow(new RuntimeException("Test exception"));

        // Act and Assert
        assertThrows(RuntimeException.class, () -> attendanceCronPM.sendDailyEmail());
    }

    @Test
    public void testSendWeeklyEmail() {
        // Arrange
        LocalDate today = LocalDate.now();
        when(weeklyReportService.getWeekStartMonday(today)).thenReturn(today.minusDays(1));
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenReturn("Weekly email sent");

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(anyString(), anyString());
        verify(weeklyReportService, times(1)).getWeekStartMonday(today);
        verifyNoMoreInteractions(attendanceController, weeklyReportService);
    }

    @Test
    public void testSendWeeklyEmail_PreviousWeek() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(1);
        when(weeklyReportService.getWeekStartMonday(today)).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(currentMonday.toString(), anyString())).thenReturn("Weekly email sent");

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(currentMonday.toString(), anyString());
        verify(weeklyReportService, times(1)).getWeekStartMonday(today);
        verifyNoMoreInteractions(attendanceController, weeklyReportService);
    }

    @Test
    public void testSendWeeklyEmail_PreviousWeekSunday() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(1);
        LocalDate previousSunday = currentMonday.plusDays(6);
        when(weeklyReportService.getWeekStartMonday(today)).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(currentMonday.toString(), anyString())).thenReturn("Weekly email sent");

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(currentMonday.toString(), anyString());
        verify(weeklyReportService, times(1)).getWeekStartMonday(today);
        verifyNoMoreInteractions(attendanceController, weeklyReportService);
    }
}