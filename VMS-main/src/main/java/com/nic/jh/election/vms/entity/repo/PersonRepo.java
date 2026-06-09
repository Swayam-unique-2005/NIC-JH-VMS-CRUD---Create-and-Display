package com.nic.jh.election.vms.entity.repo;

import com.nic.jh.election.vms.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepo extends JpaRepository<Person,Integer> {

}
