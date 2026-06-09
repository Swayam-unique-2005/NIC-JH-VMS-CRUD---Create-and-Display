package com.nic.jh.election.vms;

import com.nic.jh.election.vms.entity.Person;
import com.nic.jh.election.vms.entity.repo.PersonRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {
    @Autowired
    PersonRepo personRepo;

    public List<Person> getall(){
        return personRepo.findAll();
    }

}
