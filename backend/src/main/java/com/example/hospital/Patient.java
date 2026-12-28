package com.example.hospital;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name="patients")
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name;
 @NotBlank @Email @Column(unique=true) private String email;
 @NotBlank private String phone;
 @NotBlank private String gender;
 private Integer age;
 private String conditionName;
 public Patient() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getGender(){return gender;} public void setGender(String v){gender=v;}
 public Integer getAge(){return age;} public void setAge(Integer v){age=v;}
 public String getConditionName(){return conditionName;} public void setConditionName(String v){conditionName=v;}
}
