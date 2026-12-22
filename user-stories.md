# User Stories

## Admin

### Admin manages doctors
**Story:** As an admin, I want to add, update and delete doctors, so that the doctor list stays accurate.

**Acceptance criteria:**
- Only a logged-in admin can make changes.
- A doctor with an existing email cannot be added again.
- A success or error message is shown.

**Priority:** High
**Story points:** 5

## Doctor

### Doctor views appointments
**Story:** As a doctor, I want to view my appointments by date and search by patient name, so that I can plan my day.

**Acceptance criteria:**
- Only a logged-in doctor can view appointments.
- Appointments for the selected date are listed.
- Searching by patient name filters the list.

**Priority:** High
**Story points:** 3

### Doctor adds prescriptions
**Story:** As a doctor, I want to add a prescription, so that the treatment is recorded.

**Acceptance criteria:**
- Medication and dosage are required.
- One appointment has only one prescription.

**Priority:** Medium
**Story points:** 3

## Patient

### Patient finds doctors
**Story:** As a patient, I want to filter doctors by name, speciality and time, so that I can find a suitable one.

**Acceptance criteria:**
- Matching doctors are listed.
- Filters can be combined.

**Priority:** Medium
**Story points:** 3

### Patient books appointments
**Story:** As a patient, I want to sign up, log in and book an appointment, so that I can consult a doctor.

**Acceptance criteria:**
- Login is required to book.
- The appointment time must be in the future.
- A booked slot is not shown as available.

**Priority:** High
**Story points:** 5
