package org.example.ehealth.service;

import org.example.ehealth.dto.request.MedicalRecordRequest;
import org.example.ehealth.dto.response.MedicalRecordResponse;
import org.example.ehealth.entities.Appointment;
import org.example.ehealth.entities.Doctor;
import org.example.ehealth.entities.MedicalRecord;
import org.example.ehealth.entities.Patient;
import org.example.ehealth.exception.AppException;
import org.example.ehealth.exception.ErrorCode;
import org.example.ehealth.mapper.MedicelRecordMapper;
import org.example.ehealth.reponsitory.AppointmentRepository;
import org.example.ehealth.reponsitory.DoctorReponsitory;
import org.example.ehealth.reponsitory.MedicalRecordRepository;
import org.example.ehealth.reponsitory.PatientReponsitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MedicalRecordService {
    @Autowired
    private MedicalRecordRepository medicalRecordRepository;
    @Autowired
    private PatientReponsitory patientReponsitory;
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private DoctorReponsitory doctorReponsitory;
    @Autowired
    private MedicelRecordMapper medicelRecordMapper;

    public List<MedicalRecordResponse> getAllMedicalRecords() {
        return medicalRecordRepository.findAll().stream()
                .map(medicelRecordMapper::toMedicalRecordResponse).collect(Collectors.toList());
    }
    public MedicalRecordResponse getMedicalRecordById(Long id) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id).orElseThrow(
                ()-> new AppException(ErrorCode.NOT_FOUND)
        );
        return medicelRecordMapper.toMedicalRecordResponse(medicalRecord);
    }
    public List<MedicalRecordResponse> getMedicalRecordsByPatient(Long patientId) {
        List<MedicalRecordResponse> result = medicalRecordRepository.findAllByPatient_Id(patientId)
                .stream()
                .map(medicelRecordMapper::toMedicalRecordResponse).collect(Collectors.toList());
        return result;
    }
    public MedicalRecordResponse createMedicalRecord(MedicalRecordRequest medicalRecordRequest) {
        MedicalRecord medicalRecord = medicelRecordMapper.toMedicalRecord(medicalRecordRequest);
        Appointment appointment = appointmentRepository.findById(medicalRecordRequest.getAppointmentId()).orElseThrow(
                () -> new AppException(ErrorCode.NOT_FOUND)
        );
        medicalRecord.setAppointment(appointment);
        Patient patient = patientReponsitory.findById(medicalRecordRequest.getPatientId()).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        medicalRecord.setPatient(patient);
        Doctor doctor= doctorReponsitory.findById(medicalRecordRequest.getDoctorId()).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        medicalRecord.setDoctor(doctor);
        medicalRecordRepository.save(medicalRecord);
        return medicelRecordMapper.toMedicalRecordResponse(medicalRecord);
    }
    public MedicalRecordResponse updateMedicalRecord(Long id, MedicalRecordRequest medicalRecordRequest) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.NOT_FOUND)
        );

        if (medicalRecordRequest.getAppointmentId() != null) {
            Appointment appointment = appointmentRepository.findById(medicalRecordRequest.getAppointmentId()).orElseThrow(
                    () -> new AppException(ErrorCode.NOT_FOUND)
            );
            medicalRecord.setAppointment(appointment);
        }

        if (medicalRecordRequest.getPatientId() != null) {
            Patient patient = patientReponsitory.findById(medicalRecordRequest.getPatientId()).orElseThrow(
                    () -> new AppException(ErrorCode.USER_NOT_FOUND)
            );
            medicalRecord.setPatient(patient);
        }

        if (medicalRecordRequest.getDoctorId() != null) {
            Doctor doctor = doctorReponsitory.findById(medicalRecordRequest.getDoctorId()).orElseThrow(
                    () -> new AppException(ErrorCode.USER_NOT_FOUND)
            );
            medicalRecord.setDoctor(doctor);
        }


        if (medicalRecordRequest.getSymptom() != null) {
            medicalRecord.setSymptom(medicalRecordRequest.getSymptom());
        }
        if (medicalRecordRequest.getDiagnosis() != null) {
            medicalRecord.setDiagnosis(medicalRecordRequest.getDiagnosis());
        }
        if (medicalRecordRequest.getPrescription() != null) {
            medicalRecord.setPrescription(medicalRecordRequest.getPrescription());
        }
        if (medicalRecordRequest.getNotes() != null) {
            medicalRecord.setNotes(medicalRecordRequest.getNotes());
        }


        medicalRecord.setStatus(medicalRecordRequest.getStatus());

        medicalRecordRepository.save(medicalRecord);
        return medicelRecordMapper.toMedicalRecordResponse(medicalRecord);
    }

    public void deleteMedicalRecord(Long id) {
        if (medicalRecordRepository.findById(id).isPresent()) {
            medicalRecordRepository.deleteById(id);
        }else {
            throw new AppException(ErrorCode.NOT_FOUND);
        }
    }
}
