package com.project.Student_Dashboard.auth.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(
    name = "auth_users",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "email"),
        @UniqueConstraint(columnNames = "mobile"),
        @UniqueConstraint(columnNames = "aadhaar")
    }
)
public class AuthUser {

    @Id
    @Column(name = "registration_number")
    private String registrationNumber;

    private String name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false, length = 10)
    private String mobile;

    @Column(nullable = false, length = 12)
    private String aadhaar;

    private Integer age;
    private LocalDate dob;
    private String gender;

    private String role; // STUDENT | FACULTY | ADMIN

    private String country;
    private String state;
    private String city;
    private String pincode;

    private String password;
    @Column(name = "profile_image")
    private String profileImage;
    private String resetOtp;

    private LocalDateTime otpExpiry;

    private int otpAttempts;

    private LocalDateTime otpLockTime;


    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }


	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getAadhaar() {
		return aadhaar;
	}

	public void setAadhaar(String aadhaar) {
		this.aadhaar = aadhaar;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getResetOtp() {
		return resetOtp;
	}

	public void setResetOtp(String resetOtp) {
		this.resetOtp = resetOtp;
	}

	public LocalDateTime getOtpExpiry() {
		return otpExpiry;
	}

	public void setOtpExpiry(LocalDateTime otpExpiry) {
		this.otpExpiry = otpExpiry;
	}

	public int getOtpAttempts() {
		return otpAttempts;
	}

	public void setOtpAttempts(int otpAttempts) {
		this.otpAttempts = otpAttempts;
	}

	public LocalDateTime getOtpLockTime() {
		return otpLockTime;
	}

	public void setOtpLockTime(LocalDateTime otpLockTime) {
		this.otpLockTime = otpLockTime;
	}

    
}
