package com.molaei.service;

import com.molaei.data.entities.Authorities;

public interface AuthoritiesService {

    void addAuthorities(Authorities authorities);

    Authorities findAuthoritiesByUsername(String username);
}
