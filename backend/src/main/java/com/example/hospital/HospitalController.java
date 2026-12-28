package com.example.hospital;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins={"http://localhost:3000","http://localhost:5173"})
public class HospitalController {
 private final PatientRepository patients;
 private final AppointmentRepository appointments;
 public HospitalController(PatientRepository p, AppointmentRepository a){patients=p;appointments=a;}

 @GetMapping("/health") public String health(){return "Smart Hospital Management API is healthy";}
 @GetMapping("/patients") public List<Patient> patients(){return patients.findAll();}
 @PostMapping("/patients") @ResponseStatus(HttpStatus.CREATED)
 public Patient addPatient(@Valid @RequestBody Patient p){p.setId(null);return patients.save(p);}
 @DeleteMapping("/patients/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void deletePatient(@PathVariable Long id){
  if(!patients.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Patient not found");
  patients.deleteById(id);
 }
 @GetMapping("/appointments") public List<Appointment> appointments(){return appointments.findAll();}
 @PostMapping("/appointments") @ResponseStatus(HttpStatus.CREATED)
 public Appointment addAppointment(@Valid @RequestBody Appointment a){a.setId(null);return appointments.save(a);}
}
