package com.example.Mockito.test2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
class ServiceclsTest {
    @Mock
    Repositorycls rep;
    @InjectMocks
    Servicecls ser;
    @Test
    public void test(){
        when(rep.save(34)).thenReturn(34);
        int res=ser.show(30,4);
        assertEquals(34,res);
        verify(rep).save(34);

    }


}