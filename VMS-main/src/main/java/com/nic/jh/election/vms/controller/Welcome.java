package com.nic.jh.election.vms.controller;

import com.nic.jh.election.vms.PersonService;
import com.nic.jh.election.vms.entity.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api")
public class Welcome   {

    @Autowired
    PersonService personService;

    @GetMapping("info")
    String hello(){
        return "Hello "+ (new Date());

    }
    @GetMapping("/list")
    public List<Person> getAll(){
        return personService.getall();

    }
}
