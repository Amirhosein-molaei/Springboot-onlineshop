package com.molaei.data;

import com.molaei.data.entities.Authorities;

public interface AuthoritiesDao {

    Authorities findAuthoritiesByUsername(String username);
    void save(Authorities authorities);
}
