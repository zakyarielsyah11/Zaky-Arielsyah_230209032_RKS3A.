package com.siakad.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk NotificationService (mock behavior)
 * Menggunakan dummy implementation untuk menguji kontrak fungsi
 */
public class NotificationServiceTest {

    private NotificationService notificationService;
    private StringBuilder log;

    @BeforeEach
    void setUp() {
        log = new StringBuilder();

        // Dummy implementation
        notificationService = new NotificationService() {
            @Override
            public void sendEmail(String email, String subject, String message) {
                log.append("EMAIL|").append(email).append("|").append(subject).append("|").append(message).append("\n");
            }

            @Override
            public void sendSMS(String phone, String message) {
                log.append("SMS|").append(phone).append("|").append(message).append("\n");
            }
        };
    }

    // ===================================================
    // TEST: sendEmail()
    // ===================================================

    @Test
    void testSendEmail_Success() {
        notificationService.sendEmail("student@pnc.ac.id", "Test Subject", "Hello from test!");
        String output = log.toString();

        assertTrue(output.contains("EMAIL|student@pnc.ac.id|Test Subject|Hello from test!"));
    }

    @Test
    void testSendEmail_EmptyMessage() {
        notificationService.sendEmail("student@pnc.ac.id", "Empty Msg", "");
        String output = log.toString();

        assertTrue(output.contains("EMAIL|student@pnc.ac.id|Empty Msg|"));
    }

    @Test
    void testSendEmail_NullParameters() {
        assertDoesNotThrow(() -> notificationService.sendEmail(null, null, null));
    }

    // ===================================================
    // TEST: sendSMS()
    // ===================================================

    @Test
    void testSendSMS_Success() {
        notificationService.sendSMS("08123456789", "Test SMS message");
        String output = log.toString();

        assertTrue(output.contains("SMS|08123456789|Test SMS message"));
    }

    @Test
    void testSendSMS_EmptyMessage() {
        notificationService.sendSMS("08123456789", "");
        String output = log.toString();

        assertTrue(output.contains("SMS|08123456789|"));
    }

    @Test
    void testSendSMS_NullParameters() {
        assertDoesNotThrow(() -> notificationService.sendSMS(null, null));
    }

    // ===================================================
    // TEST: Combined calls
    // ===================================================

    @Test
    void testSendEmailAndSMS_Together() {
        notificationService.sendEmail("a@pnc.ac.id", "Subj", "EmailMsg");
        notificationService.sendSMS("081234", "SMSMsg");

        String output = log.toString();

        assertTrue(output.contains("EMAIL|a@pnc.ac.id|Subj|EmailMsg"));
        assertTrue(output.contains("SMS|081234|SMSMsg"));
    }
}
