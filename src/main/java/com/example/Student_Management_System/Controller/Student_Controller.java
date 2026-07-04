package com.example.Student_Management_System.Controller;

import com.example.Student_Management_System.model.Student;
import com.example.Student_Management_System.services.Student_Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Student_Controller {

   @Autowired
   private Student_Services studentServices;

   @GetMapping("/all")
   @ResponseBody
   public List<Student> getAllStudent(){
      return studentServices.getAllStudent();
   }
}