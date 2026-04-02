package com.jdc.web2026.controller;

import com.jdc.web2026.entities.RectorEntity;
import com.jdc.web2026.entities.UniversidadEntity;
import com.jdc.web2026.servicies.RectorService;
import com.jdc.web2026.servicies.UniversidadService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class RectorController {

    @Autowired
    private RectorService rectorService;

    @Autowired
    private UniversidadService universidadService;

    @GetMapping("/listarRector")
    public String listarRectores(Model model) {
        model.addAttribute("titulo", "Listado de Rectores");
        model.addAttribute("rectores", rectorService.findAll());
        return "listarRector";
    }

    @GetMapping("/crearRector")
    public String crearRector(Model model) {
        model.addAttribute("titulo", "Crear Rector");
        model.addAttribute("objrector", new RectorEntity());
        model.addAttribute("universidades", universidadService.findAll());
        return "crearRector";
    }

    @PostMapping("/crearRector")
    public String guardarRector(@Valid RectorEntity rector,
                                BindingResult result,
                                @RequestParam("idUniversidad") Integer idUniversidad, // ← Long a Integer
                                Model model) {
        if (result.hasErrors()) {
            model.addAttribute("titulo", "Crear Rector");
            model.addAttribute("universidades", universidadService.findAll());
            return "crearRector";
        }
        UniversidadEntity universidad = universidadService.findById(idUniversidad);
        rector.setUniversidad(universidad);
        rectorService.save(rector);
        return "redirect:/listarRector";
    }


    @GetMapping("/eliminarRectorBy/{id}")
    public String eliminarById(@PathVariable Long id) {
        if (id != null && id > 0) {
            rectorService.delete(id);
        }
        return "redirect:/listarRector";
    }

    @GetMapping("/editarRectorBy/{id}")
    public String editarRector(@PathVariable Long id, Model model) {
        model.addAttribute("titulo", "Actualizar Rector");
        model.addAttribute("rectorActualizar", rectorService.findById(id));
        model.addAttribute("universidades", universidadService.findAll());
        return "editarRector";
    }
    @PostMapping("/editarRectorBy/{id}")
    public String guardarEditarRector(@PathVariable Long id,
                                      @Valid RectorEntity rector,
                                      BindingResult result,
                                      @RequestParam("idUniversidad") Integer idUniversidad, // ← Long a Integer
                                      Model model){
        if (result.hasErrors()) {
            model.addAttribute("titulo", "Actualizar Rector");
            model.addAttribute("universidades", universidadService.findAll());
            return "editarRector";
        }
        RectorEntity rectorExistente = rectorService.findById(id);
        rectorExistente.setPrimerApellido(rector.getPrimerApellido());
        rectorExistente.setSegundoApellido(rector.getSegundoApellido());
        rectorExistente.setNombre(rector.getNombre());
        rectorExistente.setNum_documento(rector.getNum_documento());
        rectorExistente.setTipo(rector.getTipo());
        rectorExistente.setFechaNacimiento(rector.getFechaNacimiento());
        UniversidadEntity universidad = universidadService.findById(idUniversidad);
        rectorExistente.setUniversidad(universidad);
        rectorService.save(rectorExistente);
        return "redirect:/listarRector";
    }

    @GetMapping("/rectoresPorTipo")
    public String rectoresPorTipo(@RequestParam("tipo") String tipo, Model model) {
        model.addAttribute("titulo", "Rectores con tipo: " + tipo);
        model.addAttribute("rectores", rectorService.findByTipo(tipo));
        return "listarRector";
    }
}