package com.example.spring_test;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UkolRepository {

    List<String> najdiVse();

}
