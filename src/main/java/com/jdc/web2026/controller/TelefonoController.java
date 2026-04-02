package com.jdc.web2026.controller;

import com.jdc.web2026.entities.TelefonoEntity;
import com.jdc.web2026.entities.SeccionalEntity;
import com.jdc.web2026.servicies.TelefonoService;
import com.jdc.web2026.servicies.SeccionalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
public class TelefonoController {

    @Autowired
    private TelefonoService telefonoService;

    @Autowired
    private SeccionalService seccionalService;

    @GetMapping("/listarTelefono")
    public String listarTelefonos(Model model) {
        model.addAttribute("titulo", "Listado de Teléfonos");
        model.addAttribute("telefonos", telefonoService.findAll());
        return "listarTelefono";
    }

    @GetMapping("/crearTelefono")
    public String crearTelefono(Model model) {
        model.addAttribute("titulo", "Crear Teléfono");
        model.addAttribute("objtelefono", new TelefonoEntity());
        model.addAttribute("seccionales", seccionalService.findAll());
        return "CrearTelefono";
    }

    @PostMapping("/crearTelefono")
    public String guardarTelefono(@Valid TelefonoEntity telefono,
                                  @RequestParam("idSeccional") Long idSeccional,
                                  SessionStatus status) {
        SeccionalEntity seccional = seccionalService.findById(idSeccional);
        telefono.setSeccional(seccional);
        telefonoService.save(telefono);
        return "redirect:/listarTelefono";
    }

    @GetMapping("/editarTelefonoBy/{id}")
    public String editarTelefono(@PathVariable Long id, Model model) {
        model.addAttribute("titulo", "Editar Teléfono");
        model.addAttribute("telefonoActualizar", telefonoService.findById(id));
        model.addAttribute("seccionales", seccionalService.findAll());
        return "editarTelefono";
    }

    @PostMapping("/editarTelefonoBy/{id}")
    public String guardarEditarTelefono(@PathVariable Long id,
                                        @Valid TelefonoEntity telefono,
                                        @RequestParam("idSeccional") Long idSeccional) {
        TelefonoEntity existente = telefonoService.findById(id);
        existente.setNumero(telefono.getNumero());
        existente.setTipo(telefono.getTipo());
        SeccionalEntity seccional = seccionalService.findById(idSeccional);
        existente.setSeccional(seccional);
        telefonoService.save(existente);
        return "redirect:/listarTelefono";
    }

    @GetMapping("/eliminarTelefonoBy/{id}")
    public String eliminarById(@PathVariable Long id) {
        if (id != null && id > 0) {
            telefonoService.delete(id);
        }
        return "redirect:/listarTelefonos";
    }
}