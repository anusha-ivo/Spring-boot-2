package com.example.mokito.with.spring2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicelayer {
    @Autowired
    Repositorylayer repo;
    public int service(int x,int y){
        return repo.repository(x+y);
    }

}
