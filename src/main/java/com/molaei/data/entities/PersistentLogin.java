package com.molaei.data.entities;

import org.springframework.security.web.authentication.rememberme.PersistentRememberMeToken;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.util.Date;

public class PersistentLogin {

    @Column(nullable = false,length = 64)
    private String username;

    @Id
    @Column(nullable = false,length = 64)
    private String series;

    @Column(nullable=false,length=64)
    private String token;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="last_used",nullable=false)
    private Date date;


    public PersistentLogin() {

    }

    public PersistentLogin(PersistentRememberMeToken token){
        this.series = token.getSeries();
        this.username = token.getUsername();
        this.token = token.getTokenValue();
        this.date = token.getDate();
    }
}
