 package com.bliss.www.controler;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bliss.www.dto.PasswordUpdateRequest;
import com.bliss.www.dto.UsernameCheckResponse;
import com.bliss.www.model.Application;
import com.bliss.www.service.ApplicationService;

@CrossOrigin(origins = "https://hostelmobileapp.netlify.app/")
@ComponentScan(basePackages = {"com.bliss.www.controller", "com.bliss.www.service"})
@RestController
@RequestMapping("/api/applications")
public class ApplicationController  {
   
	@Autowired
    private ApplicationService applicationService;

    @PostMapping("/addapplication")
    public ResponseEntity<Application> createApplication(@RequestBody Application application) {
    	
    	
    	
    	
        Application savedApplication = applicationService.saveApplication(application);
        return ResponseEntity.ok(savedApplication);
    }
    
    @GetMapping("/by-hostel/{hostelname}")
    public List<Application> getApplicationsByHostelName(@PathVariable String hostelname) {
        return applicationService.getApplicationsByHostelName(hostelname);
    }

    @GetMapping("/getapplication")
    public List<Application> getRoomsByHostelName(@RequestParam String hostelname) {
        return applicationService.getRoomsByHostelName(hostelname);
    }
    
    @GetMapping("/get/{id}")
    public ResponseEntity<Optional<Application>> getApplicationById(@PathVariable Long id) {
        Optional<Application> application = applicationService.getApplicationById(id);
        return ResponseEntity.ok(application);
    }
    
    @DeleteMapping("/deleteapplication/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        applicationService.deleteApplication(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/vacate/{id}")
    public ResponseEntity<Void> vacateApplication(@PathVariable Long id) {
        boolean isUpdated = applicationService.vacateApplicationById(id);
        if (isUpdated) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Application> updateApplication(@PathVariable Long id, @RequestBody Application application) {
        if (!id.equals(application.getId())) {
            return ResponseEntity.badRequest().build(); // Return bad request if IDs don't match
        }

        Application updatedApplication = applicationService.updateApplication(id, application);

        if (updatedApplication != null) {
            return ResponseEntity.ok(updatedApplication);
        } else {
            return ResponseEntity.notFound().build(); // Return not found if the application does not exist
        }
    }
     

    @GetMapping("/vacate/{hostelName}")
    public List<Application> getVacatedApplicationsByHostelName(@PathVariable String hostelName) {
        return applicationService.getVacatedApplicationsByHostelName(hostelName);
    }
    
    
    @PostMapping("/login")
    public ResponseEntity<Application> login(@RequestBody Application application) {
        Application loggedInUser = applicationService.loginByUsernameAndPassword(application.getUsername(), application.getPassword());

        if (loggedInUser != null) {
            return ResponseEntity.ok(loggedInUser);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null); // Unauthorized
        }
    }
    @PostMapping("/reset-password")
    public String Application(@RequestBody Application request) {
        boolean isReset = applicationService.Application(request.getUsername(), request.getEmail(), request.getPassword());
        if (isReset) {
            return "Password reset successfully.";
        } else {
            return "Invalid username or email.";
        }
    }
    @GetMapping("/checkusername")
    public UsernameCheckResponse checkUsername(@RequestParam String username) {
        boolean exists = applicationService.doesUsernameExist(username);
        return new UsernameCheckResponse(exists);
    }

 // Endpoint to get applications by 'did'
    @GetMapping("/getByDid/{did}")
    public List<Application> getApplicationsByDid(@PathVariable String did) {
        return applicationService.getApplicationsByDid(did);
    }
    
    @PutMapping("/update-password")
    public ResponseEntity<String> updatePassword(@RequestBody PasswordUpdateRequest request) {
        boolean isUpdated = applicationService.updatePassword(request.getDid(), request.getPassword());
        if (isUpdated) {
            return ResponseEntity.ok("Password updated successfully.");
        } else {
            return ResponseEntity.badRequest().body("Failed to update password. Did not found.");
        }
    }
    @GetMapping("/applications/role/{role}")
    public List<Application> getApplicationsByRole(@PathVariable String role) {
        return applicationService.getApplicationsByRole(role);
    }
    
    @GetMapping("/with-did")
    public ResponseEntity<List<Application>> getApplicationsWithDid() {
        List<Application> applications = applicationService.findByDidIsNotNull();
        return ResponseEntity.ok(applications);
    }
    
    @PostMapping("/addapplications")
    public ResponseEntity<Application> createApplication1(@RequestBody Application application) {
        
        // Link both sides of the relationship
        if (application.getImage() != null) {
            application.getImage().setApplication(application); // ✅ Important
        }

        Application savedApplication = applicationService.saveApplication(application);
        return ResponseEntity.ok(savedApplication);
    }
     
    
    @GetMapping("/hi/{applicationId}")
    public Optional<com.bliss.www.model.Application> getApplicationData(@PathVariable Long applicationId) {
        return applicationService.getApplicationById(applicationId);
    }
    
    @GetMapping("/applications/{hostelname}")
    public List<Application> getApplicationsByHostelname(@PathVariable String hostelname) {
        return applicationService.getApplicationsByHostelname(hostelname);
    }
     
}