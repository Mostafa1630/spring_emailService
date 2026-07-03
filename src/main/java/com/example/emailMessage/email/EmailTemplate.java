package com.example.emailMessage.email;

public enum EmailTemplate {

    WELCOME("Welcome to Student System", "Hello %s, welcome to our platform!"),
    PASSWORD_RESET("Password Reset Request", "Hello %s, click the link to reset your password: %s"),
    ENROLLMENT_CONFIRMATION("Enrollment Confirmed", "Hello %s, you have been enrolled in %s successfully.");

    private final String subject;
    private final String bodyTemplate;

    EmailTemplate(String subject, String bodyTemplate) {
        this.subject = subject;
        this.bodyTemplate = bodyTemplate;
    }

    public String getSubject() {
        return subject;
    }

    public String buildBody(Object... args) {
        return String.format(bodyTemplate, args);
    }
}
