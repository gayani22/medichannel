
package lk.medichannel.appointment.repository;

import lk.medichannel.appointment.entity.Appointment;
import lk.medichannel.appointment.entity.Appointment.AppointmentStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientId(Long patientId);

    List<Appointment> findBySessionId(Long sessionId);

    List<Appointment> findByAppointmentStatus(
            AppointmentStatus appointmentStatus
    );

    List<Appointment> findByPatientIdOrderByBookedAtDesc(
            Long patientId
    );

    List<Appointment> findBySessionIdAndAppointmentStatus(
            Long sessionId,
            AppointmentStatus appointmentStatus
    );

    List<Appointment> findBySessionIdAndAppointmentStatusOrderByAppointmentNumberAsc(
            Long sessionId,
            AppointmentStatus appointmentStatus
    );

    List<Appointment> findBySessionIdAndAppointmentStatusInOrderByAppointmentNumberAsc(
            Long sessionId,
            List<AppointmentStatus> statuses
    );

    boolean existsBySessionIdAndPatientIdAndAppointmentStatusIn(
            Long sessionId,
            Long patientId,
            List<AppointmentStatus> statuses
    );

    long countBySessionIdAndAppointmentStatusIn(
            Long sessionId,
            List<AppointmentStatus> statuses
    );
}

