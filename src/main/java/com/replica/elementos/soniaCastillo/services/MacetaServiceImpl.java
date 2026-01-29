package com.replica.elementos.soniaCastillo.services;

import com.replica.elementos.soniaCastillo.entities.Maceta;
import com.replica.elementos.soniaCastillo.repositories.MacetaReposirory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class MacetaServiceImpl implements MacetaService{

    MacetaReposirory reposirory;

    @Override
    public List<Maceta> findAll() {
        return reposirory.findAll();
    }
}
