package com.jobseeker.profile.controller;

import com.jobseeker.profile.model.JobSeekerProfile;
import com.jobseeker.profile.service.JobSeekerProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/job/profile")

public class JobSeekerProfileController {
	
	
	 @Autowired
	    private JobSeekerProfileService service;

	    @PostMapping("/add")
	    public JobSeekerProfile addProfile(@RequestBody JobSeekerProfile profile) {
	        return service.addProfile(profile);
	    }

	    @PutMapping("/update")
	    public JobSeekerProfile updateProfile(@RequestBody JobSeekerProfile profile) {
	        return service.updateProfile(profile);
	    }



	    @GetMapping("/find/{id}")
	    public JobSeekerProfile getProfileById(@PathVariable int id) {
	        return service.getProfileById(id);
	    }

	    @GetMapping("/findAll")
	    public List<JobSeekerProfile> getAllProfiles() {
	        return service.getAllProfiles();
	    }

	    @DeleteMapping("/delete/{id}")
	    public String deleteProfile(@PathVariable int id) {
	        service.deleteProfile(id);
	        return "Profile with ID " + id + " deleted successfully.";
	    }
	}



