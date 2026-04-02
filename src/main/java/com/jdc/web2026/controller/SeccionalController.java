package com.jdc.web2026.controller;

import com.jdc.web2026.entities.SeccionalEntity;
import com.jdc.web2026.entities.UniversidadEntity;
import com.jdc.web2026.servicies.SeccionalService;
import com.jdc.web2026.servicies.UniversidadService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class SeccionalController {

    @Autowired
    private SeccionalService seccionalService;

    @Autowired
    private UniversidadService universidadService;

    @GetMapping("/listarSeccional")
    public String listar(Model model) {
        model.addAttribute("titulo", "Listado de Seccionales");
        model.addAttribute("seccionales", seccionalService.findAll());
        return "listarSeccional";
    }

    @GetMapping("/crearSeccional")
    public String crear(Model model) {
        model.addAttribute("titulo", "Crear Seccional");
        model.addAttribute("seccional", new SeccionalEntity());
        model.addAttribute("universidades", universidadService.findAll());
        return "crearSeccional";
    }

    @PostMapping("/crearSeccional")
    public String guardar(@Valid SeccionalEntity seccional, BindingResult result, @RequestParam("idUniversidad") Integer idUniversidad, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("titulo", "Crear Seccional");
            model.addAttribute("universidades", universidadService.findAll());
            return "crearSeccional";
        }
        UniversidadEntity universidad = universidadService.findById(idUniversidad);
        seccional.setUniversidad(universidad);
        seccionalService.save(seccional);
        return "redirect:/listarSeccional";
    }

    @GetMapping("/eliminarSeccional/{id}")
    public String eliminar(@PathVariable Long id) {
        if (id != null && id > 0) {
            seccionalService.delete(id);
        }
        return "redirect:/listarSeccional";
    }

    @GetMapping("/editarSeccional/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("titulo", "Editar Seccional");
        model.addAttribute("seccional", seccionalService.findById(id));
        model.addAttribute("universidades", universidadService.findAll());
        return "editarSeccional";
    }

    @PostMapping("/editarSeccional/{id}")
    public String actualizar(@PathVariable Long id,
                             @Valid SeccionalEntity seccional,
                             BindingResult result,
                             @RequestParam("idUniversidad") Integer idUniversidad,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("titulo", "Editar Seccional");
            model.addAttribute("universidades", universidadService.findAll());
            return "editarSeccional";
        }
        SeccionalEntity existente = seccionalService.findById(id);
        existente.setNombre(seccional.getNombre());
        existente.setDireccion(seccional.getDireccion());
        UniversidadEntity universidad = universidadService.findById(idUniversidad);
        existente.setUniversidad(universidad);
        seccionalService.save(existente);
        return "redirect:/listarSeccional";
    }
}