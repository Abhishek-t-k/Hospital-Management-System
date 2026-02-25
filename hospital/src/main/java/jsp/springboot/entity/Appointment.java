package jsp.springboot.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jsp.springboot.enums.AppointmentStatus;

@Entity
@Table(
    name = "appointment",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"doctor_id", "appointment_date_time"}),
        @UniqueConstraint(columnNames = {"patient_id", "appointment_date_time"})
    }
)
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;

    @Column(name = "appointment_date_time", nullable = false)
    private LocalDateTime appointmentDateTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus status;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

	public Long getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(Long appointmentId) {
		this.appointmentId = appointmentId;
	}

	public LocalDateTime getAppointmentDateAndTime() {
		return appointmentDateTime;
	}

	public void setAppointmentDateAndTime(LocalDateTime appointmentDateAndTime) {
		this.appointmentDateTime= appointmentDateAndTime;
	}

	public AppointmentStatus getStatus() {
		return status;
	}

	public void setStatus(AppointmentStatus status) {
		this.status = status;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

    
}
