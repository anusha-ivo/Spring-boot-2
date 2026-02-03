package com.example.mokito.with.spring2;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class ServicelayerTest {
    @MockitoBean
    Repositorylayer repo;
    @Autowired
    Servicelayer ser;
    @Test
    public void test(){
        when(repo.repository(25)).thenReturn(25);

        int res=ser.service(20,5);
        assertEquals(25,res);

    }



}