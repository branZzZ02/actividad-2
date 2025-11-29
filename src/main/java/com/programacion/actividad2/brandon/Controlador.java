/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.programacion.actividad2.brandon;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
/**
 *
 * @author USUARIO
 */
@Controller
public class Controlador {
  
    // cuando se busque url raiz (/) el getmapping accionara y mandara el metodo inicio
    @GetMapping("/")
    public String inicio() {
        return "home"; // Busca home.html
    }

    // ruta2 Pruebas (/pruebas) muestra página tradicional
    @GetMapping("/pruebas")
    public String pruebas() {
        return "index"; // esto lo que hace es buscar el index y mostrarlo
    }
}
