package com.personal.vinculo.Controller;

import com.personal.vinculo.Models.Perfil;
import com.personal.vinculo.Service.PerfilService;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/controller")
public class PerfilController {

    private PerfilService perfil;

    public PerfilController(PerfilService perfil) {
        this.perfil = perfil;
    }

    @GetMapping("perfil")
    public Perfil sacarPerfil() {
        return perfil.sacarUsuario().stream().findFirst().orElse(null);
    }

    @PostMapping("/registrar")
    public String registro(@RequestBody Perfil nuevoPerfil) {
       String respuesta = perfil.registrarPerfil(nuevoPerfil);
       return respuesta;
    }
}