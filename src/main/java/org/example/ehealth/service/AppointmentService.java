package org.example.ehealth.service;

import org.example.ehealth.dto.request.AppoimentRequest;
import org.example.ehealth.dto.response.AppointmentResponse;
import org.example.ehealth.entities.Appointment;
import org.example.ehealth.entities.Doctor;
import org.example.ehealth.entities.Patient;
import org.example.ehealth.exception.AppException;
import org.example.ehealth.exception.ErrorCode;
import org.example.ehealth.mapper.AppointmentMapper;
import org.example.ehealth.reponsitory.AppointmentRepository;
import org.example.ehealth.reponsitory.DoctorReponsitory;
import org.example.ehealth.reponsitory.PatientReponsitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private DoctorReponsitory doctorReponsitory;
    @Autowired
    private PatientReponsitory patientReponsitory;
    @Autowired
    private AppointmentMapper appointmentMapper;

    public AppointmentResponse createAppointment(AppoimentRequest appoimentRequest) {
        Appointment appointment = appointmentMapper.toAppointment(appoimentRequest);
        Doctor doctor = doctorReponsitory.findById(appoimentRequest.getDoctorId()).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        Patient patient = patientReponsitory.findById(appoimentRequest.getPatientId()).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointmentRepository.save(appointment);
        return appointmentMapper.toAppointmentResponse(appointment);
    }
    public AppointmentResponse updateAppointment(Long id, AppoimentRequest appoimentRequest) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.NOT_FOUND)
        );

        if (appoimentRequest.getDoctorId() != null) {
            Doctor doctor = doctorReponsitory.findById(appoimentRequest.getDoctorId()).orElseThrow(
                    () -> new AppException(ErrorCode.USER_NOT_FOUND)
            );
            appointment.setDoctor(doctor);
        }
        if(appoimentRequest.getPatientId() != null) {
            Patient patient = patientReponsitory.findById(appoimentRequest.getPatientId()).orElseThrow(
                    () -> new AppException(ErrorCode.USER_NOT_FOUND)
            );
            appointment.setPatient(patient);
        }

        appointmentRepository.save(appointment);
        return appointmentMapper.toAppointmentResponse(appointment);
    }
    public AppointmentResponse getAppointment(long id) {
        return appointmentMapper.toAppointmentResponse(
                appointmentRepository.findById(id).orElseThrow(
                        ()-> new AppException(ErrorCode.NOT_FOUND)
            )
        );
    }
    public List<AppointmentResponse> getAppointmentByDoctorId(long id) {
        return appointmentRepository.findAllByDoctor_Id(id);
    }
    public List<AppointmentResponse> getAppointmentByPatientId(long id) {
        return appointmentRepository.findAllByPatient_Id(id);
    }
    public List<AppointmentResponse> getAppointments() {
        return appointmentRepository.findAll().stream().map(
                appointmentMapper::toAppointmentResponse
        ).collect(Collectors.toList());
    }
    public void deleteAppointment(long id) {
        if (appointmentRepository.existsById(id)) {
            appointmentRepository.deleteById(id);
        }else {
            throw new AppException(ErrorCode.NOT_FOUND);
        }
    }
}