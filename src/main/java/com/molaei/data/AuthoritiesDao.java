package com.molaei.data;

import com.molaei.data.entities.Authorities;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthoritiesDao extends JpaRepository<Authorities, Long> {

    Authorities findAllByUsername(String username);
}
