package com.replica.elementos.soniaCastillo.controllers;

import com.replica.elementos.soniaCastillo.entities.Maceta;
import com.replica.elementos.soniaCastillo.services.MacetaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping
@Slf4j
public class MacetaController {

        @Autowired
        MacetaService servicio;


        @GetMapping("/maceta")
        public String listaMacetas(Model model){
        log.info("[listaMacetas]");
        List<Maceta> lista=servicio.findAll();
        log.debug("[Macetas: lista:{}]", lista);
        return "maceta";



        }




}
