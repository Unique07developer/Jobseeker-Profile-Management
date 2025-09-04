package com.jobseeker.profile.service;

import com.jobseeker.profile.exception.ResourceNotFoundException;
import com.jobseeker.profile.model.JobSeekerProfile;

import com.jobseeker.profile.repository.JobSeekerProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class JobSeekerProfileService {
	
	@Autowired
    private JobSeekerProfileRepository repository;

    public JobSeekerProfile addProfile(JobSeekerProfile profile) {
        return repository.save(profile);
    }

    public JobSeekerProfile updateProfile(JobSeekerProfile profile) {
        JobSeekerProfile existing = repository.findById(profile.getUserAccountId())
            .orElseThrow(() -> new ResourceNotFoundException("Profile with ID " + profile.getUserAccountId() + " not found"));

        existing.setFirstName(profile.getFirstName());
        existing.setLastName(profile.getLastName());
        existing.setEmail(profile.getEmail());
        existing.setPhone(profile.getPhone());
        existing.setCity(profile.getCity());
        existing.setState(profile.getState());
        existing.setCountry(profile.getCountry());
        existing.setEmploymentType(profile.getEmploymentType());

        return repository.save(existing);
    }


    public JobSeekerProfile getProfileById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profile with ID " + id + " not found"));
    }

    public List<JobSeekerProfile> getAllProfiles() {
        return repository.findAll();
    }

    public void deleteProfile(int id) {
        repository.deleteById(id);
    }
	
   
}


