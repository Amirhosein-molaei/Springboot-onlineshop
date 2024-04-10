package com.molaei.data;

import com.molaei.data.entities.CustomerContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerContactDao extends JpaRepository<CustomerContact, Long> {

}
