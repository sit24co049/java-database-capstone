# Smart Clinic Database Design

## MySQL

### admin
| Column | Type | Constraints |
|---|---|---|
| id | BIGINT | Primary key, auto increment |
| username | VARCHAR(255) | Not null |
| password | VARCHAR(255) | Not null |

### doctor
| Column | Type | Constraints |
|---|---|---|
| id | BIGINT | Primary key, auto increment |
| name | VARCHAR(100) | Not null |
| specialty | VARCHAR(50) | Not null |
| email | VARCHAR(255) | Not null |
| password | VARCHAR(255) | Not null |
| phone | VARCHAR(255) | Not null, 10 digits (checked by the app) |

### doctor_available_times
| Column | Type | Constraints |
|---|---|---|
| doctor_id | BIGINT | Foreign key to doctor(id) |
| available_times | VARCHAR(255) | Time slot, e.g. 09:00-10:00 |

### patient
| Column | Type | Constraints |
|---|---|---|
| id | BIGINT | Primary key, auto increment |
| name | VARCHAR(100) | Not null |
| email | VARCHAR(255) | Not null |
| password | VARCHAR(255) | Not null |
| phone | VARCHAR(255) | Not null, 10 digits (checked by the app) |
| address | VARCHAR(255) | Not null |

### appointment
| Column | Type | Constraints |
|---|---|---|
| id | BIGINT | Primary key, auto increment |
| doctor_id | BIGINT | Not null, foreign key to doctor(id) |
| patient_id | BIGINT | Not null, foreign key to patient(id) |
| appointment_time | DATETIME(6) | Not null |
| status | INT | Not null (0 = scheduled, 1 = completed) |

## MongoDB

### prescriptions collection
Fields: id, patientName, appointmentId, medication, dosage, doctorNotes.
