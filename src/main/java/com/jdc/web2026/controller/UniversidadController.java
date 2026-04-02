package com.jdc.web2026.controller;

import com.jdc.web2026.entities.UniversidadEntity;
import com.jdc.web2026.servicies.UniversidadService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
public class UniversidadController {

    @Autowired
    private UniversidadService universidadService;

    @GetMapping("/listarUniversidades")
    public String listarUniversidad(Model model) {
        model.addAttribute("titulo", "Listar Universidades");
        model.addAttribute("universidades", universidadService.findAll());
        return "listarUniversidad";
    }

    @GetMapping("/crearUniversidad")
    public String crearUniversidad(Model model) {
        model.addAttribute("titulo", "Crear Universidad");
        model.addAttribute("objuniversidad", new UniversidadEntity());
        return "crearUniversidad";
    }

    @PostMapping("/crearUniversidad")
    public String guardarUniversidad(@Valid @ModelAttribute("objuniversidad") UniversidadEntity universidad,
                                     BindingResult result,
                                     SessionStatus status) {
        if (result.hasErrors()) {
            return "crearUniversidad";
        }
        universidadService.save(universidad);
        status.setComplete();
        return "redirect:/listarUniversidades";
    }

    @RequestMapping("/eliminarUniversidadBy/{id}")
    public String eliminarByid(@PathVariable(value = "id") Integer id) {
        if (id > 0) {
            universidadService.delete(id);
        }
        return "redirect:/listarUniversidades";
    }

    @GetMapping("/editarUniversidadBy/{id}")
    public String editarUniversidad(@PathVariable Integer id, Model model) {
        model.addAttribute("titulo", "Actualizar universidad");
        model.addAttribute("universidadActualizar", universidadService.findById(id));
        return "editarUniversidad";
    }

    @PostMapping("/editarUniversidadBy/{id}")
    public String guardarEditarUniversidad(@PathVariable Integer id,
                                           @Valid @ModelAttribute("universidadActualizar") UniversidadEntity universidad,
                                           BindingResult result) {
        if (result.hasErrors()) {
            return "editarUniversidad";
        }
        UniversidadEntity universidadExistente = universidadService.findById(id);
        if (universidadExistente != null) {
            universidadExistente.setNombre(universidad.getNombre());
            universidadExistente.setNit(universidad.getNit());
            universidadExistente.setEstado(universidad.getEstado());
            universidadExistente.setDescripcion(universidad.getDescripcion());
            universidadService.save(universidadExistente);
        }
        return "redirect:/listarUniversidades";
    }

    @GetMapping("/universidadesPorLetra")
    public String universidadPorLetra(@RequestParam("letra") String letra, Model model) {
        model.addAttribute("titulo", "Universidades que comienzan con: " + letra);
        model.addAttribute("universidades", universidadService.findByNombreStartingWith(letra));
        return "listarUniversidad";
    }
}