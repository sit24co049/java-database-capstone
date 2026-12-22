# User Stories

## Admin

### 1. Admin login
**Story:** As an admin, I want to log in with my username and password, so that I can manage the system securely.
**Acceptance criteria:** Valid details open the admin dashboard. Invalid details show an error.
**Priority:** High
**Story points:** 3

### 2. Add doctor
**Story:** As an admin, I want to add a doctor, so that patients can book with them.
**Acceptance criteria:** All required fields are checked. A duplicate email is rejected.
**Priority:** High
**Story points:** 5

### 3. Update doctor
**Story:** As an admin, I want to update a doctor's details, so that records stay accurate.
**Acceptance criteria:** Only existing doctors can be updated. A success message is shown.
**Priority:** Medium
**Story points:** 3

### 4. Delete doctor
**Story:** As an admin, I want to delete a doctor, so that unavailable doctors are not listed.
**Acceptance criteria:** The doctor and their appointments are removed. A success message is shown.
**Priority:** Medium
**Story points:** 3

### 5. Search doctors
**Story:** As an admin, I want to search and filter doctors, so that I can find them quickly.
**Acceptance criteria:** Search works by name, speciality and time. Matching doctors are listed.
**Priority:** Low
**Story points:** 2

## Doctor

### 1. Doctor login
**Story:** As a doctor, I want to log in, so that I can access my appointments.
**Acceptance criteria:** Valid details open the doctor dashboard. Invalid details show an error.
**Priority:** High
**Story points:** 3

### 2. View appointments
**Story:** As a doctor, I want to view my appointments by date, so that I can plan my day.
**Acceptance criteria:** Only my appointments for the selected date are listed.
**Priority:** High
**Story points:** 3

### 3. Search by patient
**Story:** As a doctor, I want to search appointments by patient name, so that I can find a patient quickly.
**Acceptance criteria:** The list is filtered by the name entered.
**Priority:** Medium
**Story points:** 2

### 4. Add prescription
**Story:** As a doctor, I want to add a prescription, so that the treatment is recorded.
**Acceptance criteria:** Medication and dosage are required. One prescription per appointment.
**Priority:** High
**Story points:** 5

### 5. View patient records
**Story:** As a doctor, I want to view patient records, so that I can give informed care.
**Acceptance criteria:** Past appointments and prescriptions of the patient are shown.
**Priority:** Medium
**Story points:** 3

## Patient

### 1. Sign up
**Story:** As a patient, I want to create an account, so that I can use the clinic services.
**Acceptance criteria:** Required fields are checked. A duplicate email or phone is rejected.
**Priority:** High
**Story points:** 3

### 2. Patient login
**Story:** As a patient, I want to log in, so that I can manage my appointments.
**Acceptance criteria:** Valid details open my dashboard. Invalid details show an error.
**Priority:** High
**Story points:** 3

### 3. Find doctors
**Story:** As a patient, I want to filter doctors by name, speciality and time, so that I can find a suitable one.
**Acceptance criteria:** Filters can be combined. Matching doctors are listed.
**Priority:** Medium
**Story points:** 3

### 4. Book appointment
**Story:** As a patient, I want to book an appointment, so that I can consult a doctor.
**Acceptance criteria:** Login is required. The time must be free and in the future.
**Priority:** High
**Story points:** 5

### 5. Cancel appointment
**Story:** As a patient, I want to cancel my appointment, so that I can change my plans.
**Acceptance criteria:** Only my own appointment can be cancelled. The slot becomes free.
**Priority:** Medium
**Story points:** 2
