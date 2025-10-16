package com.b1g4.entrysense.database;

public enum Column {
    RFID_ID,
    CREATED_AT,
    ISSUED_AT,
    VALID_FROM,
    VALID_TO,
    IS_ENABLED,
    UPDATED_AT,
    STUDENT_ID,
    EMPLOYEE_ID;

    public String getFieldName() {
        return switch (this) {
            case RFID_ID -> "rfid_id";
            case CREATED_AT -> "created_at";
            case ISSUED_AT -> "issued_at";
            case VALID_FROM -> "valid_from";
            case VALID_TO -> "valid_to";
            case IS_ENABLED -> "is_enabled";
            case UPDATED_AT -> "updated_at";
            case STUDENT_ID -> "student_id";
            case EMPLOYEE_ID -> "employee_id";
        };
    }
}
