package com.travis.Staff.Management.API.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;

import com.travis.Staff.Management.API.model.Staff;
import com.travis.Staff.Management.API.repository.Repo;

@org.springframework.stereotype.Service
public class StaffService {

    @Autowired
    private  Repo repo;

    //get all staffs
    public List<Staff> getAllStaffs(){
        return repo.findAll();
    }

    // get a staff by ID
    public Staff getAStaffById(int id){
        return repo.findById(id).orElse(null);
    }

    // save a new staff
    public Staff saveStaff(Staff staff, MultipartFile image)throws IOException {
        if(image!= null && !image.isEmpty()) {
            staff.setImageName(image.getOriginalFilename());
            staff.setImageType(image.getContentType());
            staff.setImageData(image.getBytes());
        }
        
        return repo.save(staff);
    }

    // update a staf by ID
    public Staff updateStaffById(int id, Staff staff, MultipartFile image) throws IOException {
        Staff foundStaff = repo.findById(id).orElse(null);

        if(foundStaff != null){
            if(image != null && !image.isEmpty()){
                staff.setImageName(image.getOriginalFilename());
                staff.setImageType(image.getContentType());
                staff.setImageData(image.getBytes());
            }
            
            return repo.save(staff);
        }else{
            return null;
        }
    }

    // delete a staff by ID
    public String deleteStaffById(int id){
        Staff foundStaff = repo.findById(id).orElse(null);

        if(foundStaff != null){
            repo.deleteById(id);
            return "Staff was deleted successfully";
        }else{
            return null;
        }
    }
}
