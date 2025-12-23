package com.travis.Staff.Management.API.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.travis.Staff.Management.API.model.Staff;
import com.travis.Staff.Management.API.service.StaffService;

import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api")
public class APIController {

    @Autowired
    private StaffService service;
    
    @GetMapping("/")
    public String home(){
        return "Welcome to the Staff Management API";
    }

    // get all staffs
    @GetMapping("/staffs")
    public ResponseEntity<List<Staff>> getAllStaffs(){
        return new ResponseEntity<>(service.getAllStaffs(), HttpStatus.OK);
    }

    // get a staff by ID
    @GetMapping("/staffs/{id}")
    public ResponseEntity<?> getAStaffById(@PathVariable int id){
        Staff staff = service.getAStaffById(id);

        if(staff != null)
            return new ResponseEntity<>(staff, HttpStatus.FOUND);
        else
            return new ResponseEntity<>("No Staff with that ID found!", HttpStatus.NOT_FOUND);
    }


    // get a staff image
    @GetMapping("/staffs/{id}/image")
    public ResponseEntity<?> getStaffId(@PathVariable int id){
        Staff staff = service.getAStaffById(id);

        if(staff != null)
            if(staff.getImageData() != null && staff.getImageType() != null)
                return ResponseEntity.ok().contentType(MediaType.valueOf(staff.getImageType())).body(staff.getImageData());
            else
                return new ResponseEntity<>("No image found!!", HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>("No staff or image found!!", HttpStatus.NOT_FOUND);
    }

    // post a new staff with/without image
    @PostMapping("/staff")
    public ResponseEntity<?> saveNewStaff(@RequestPart("staff") String staffJson, @RequestPart(value="image", required = false) MultipartFile image){ 
        try {
            ObjectMapper mapper = new ObjectMapper();
            Staff newStaff = mapper.readValue(staffJson, Staff.class);

            Staff savedStaff = service.saveStaff(newStaff, image);
            return new ResponseEntity<>(savedStaff, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // update a staff by id
    @PutMapping("/staffs/{id}/update")
    public ResponseEntity<?> updateAStaff(@PathVariable int id, @RequestPart("staff") String staffJson, @RequestPart(value = "image", required = false) MultipartFile image){
        ObjectMapper mapper = new ObjectMapper();
        Staff staff = mapper.readValue(staffJson, Staff.class);

        try {
            Staff updatedStaff = service.updateStaffById(id, staff, image);

            if(updatedStaff != null)
                return new ResponseEntity<>(updatedStaff, HttpStatus.OK);
            else
                return new ResponseEntity<>("No staff with that ID was found", HttpStatus.NOT_FOUND);

        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    // delete a staff
    @DeleteMapping("/staffs/{id}/delete")
    public ResponseEntity<String> deleteAStaff(@PathVariable int id){
        String deleteMsg = service.deleteStaffById(id);

        if(deleteMsg != null)
            return new ResponseEntity<>(deleteMsg, HttpStatus.OK);
        else
            return new ResponseEntity<>("Staff with that ID not found!", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
