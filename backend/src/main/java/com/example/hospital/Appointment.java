package com.example.hospital;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
@Entity
@Table(name="appointments")
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String patientName;
 @NotBlank private String doctorName;
 @NotBlank private String appointmentDate;
 @NotBlank private String department;
 private String status="Scheduled";
 public Appointment() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getPatientName(){return patientName;} public void setPatientName(String v){patientName=v;}
 public String getDoctorName(){return doctorName;} public void setDoctorName(String v){doctorName=v;}
 public String getAppointmentDate(){return appointmentDate;} public void setAppointmentDate(String v){appointmentDate=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
