package com.jobseeker.profile.model;


import jakarta.persistence.*;

@Entity
@Table(name = "job_seeker_profile")

public class JobSeekerProfile {
	
	@Id
	@Column(name = "user_account_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userAccountId;

	 @Column(nullable = false)
    private String city;
	 
	 @Column(nullable = false)
    private String country;
	 
	 @Column(name = "employment_type", nullable = false)
    private String employmentType;
	 
	 @Column(name = "first_name", nullable = false)
    private String firstName;
	 
	 @Column(name = "last_name", nullable = false)
    private String lastName;
	 
	 @Column(nullable = false)
    private String email;
	 
	 @Column(nullable = false)
    private String state;
	 
	 @Column(nullable = false)
    private String phone;

    // Getters and Setters
    public int getUserAccountId() {
        return userAccountId;
    }

    public void setUserAccountId(int userAccountId) {
        this.userAccountId = userAccountId;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

}
