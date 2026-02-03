package com.example.Mockito.test2;

public class Servicecls {
    Repositorycls repo;

    public Servicecls(Repositorycls repo) {
        this.repo = repo;
    }

    public int show(int x, int y) {
        return repo.save(x+y);

    }


}

