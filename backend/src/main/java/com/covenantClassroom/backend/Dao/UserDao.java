package com.covenantClassroom.backend.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao{
    private final NamedParameterJdbcTemplate userJdbcTemplate;

    final String USER_COUNT = "Select count(*) from users";

    @Autowired
    public UserDao(NamedParameterJdbcTemplate userJdbcTemplate){
        this.userJdbcTemplate = userJdbcTemplate;
    }


}
