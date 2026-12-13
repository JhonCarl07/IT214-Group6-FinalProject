package com.medisync;

public class CrudConfig {
    public final String title, table, idColumn;
    public final String[] columns, labels, searchColumns;

    public CrudConfig(String title, String table, String idColumn,
                      String[] columns, String[] labels, String[] searchColumns) {
        this.title = title; this.table = table; this.idColumn = idColumn;
        this.columns = columns; this.labels = labels; this.searchColumns = searchColumns;
    }

    public static final CrudConfig PATIENTS = new CrudConfig(
        "Patients", "patients", "patient_id",
        new String[]{"first_name","last_name","birth_date","gender","contact_number","address"},
        new String[]{"First name","Last name","Birth date (YYYY-MM-DD)","Gender","Contact number","Address"},
        new String[]{"first_name","last_name","contact_number"});

    public static final CrudConfig DOCTORS = new CrudConfig(
        "Doctors", "doctors", "doctor_id",
        new String[]{"first_name","last_name","specialization","contact_number","email"},
        new String[]{"First name","Last name","Specialization","Contact number","Email"},
        new String[]{"first_name","last_name","specialization"});

    public static final CrudConfig APPOINTMENTS = new CrudConfig(
        "Appointments", "appointments", "appointment_id",
        new String[]{"patient_id","doctor_id","appointment_date","appointment_time","reason","status"},
        new String[]{"Patient ID","Doctor ID","Date (YYYY-MM-DD)","Time (HH:MM:SS)","Reason","Status"},
        new String[]{"status","reason"});

    public static final CrudConfig CONSULTATIONS = new CrudConfig(
        "Consultation Records", "consultation_records", "consultation_id",
        new String[]{"appointment_id","diagnosis","prescription","notes","consultation_date"},
        new String[]{"Appointment ID","Diagnosis","Prescription","Notes","Consultation Date (YYYY-MM-DD)"},
        new String[]{"diagnosis","prescription"});
}
