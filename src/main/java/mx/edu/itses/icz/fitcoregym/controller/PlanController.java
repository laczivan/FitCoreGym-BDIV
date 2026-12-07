package mx.edu.itses.icz.fitcoregym.controller;

import lombok.RequiredArgsConstructor;
import mx.edu.itses.icz.fitcoregym.model.Plan;
import mx.edu.itses.icz.fitcoregym.service.PlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/planes")
@RequiredArgsConstructor
public class PlanController {

    private final PlanService planService;

    // 1. Listar catálogo de planes activos usando DTO proyectado
    @GetMapping
    public String listarPlanes(Model model) {
        model.addAttribute("planes", planService.obtenerCatalogoPlanesActivos());
        return "planes/index";
    }

    // 2. Consultar ficha de detalle completa de un plan
    @GetMapping("/ver/{id}")
    public String verPlan(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Plan> planOpt = planService.obtenerPorId(id);
        if (planOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se encontró el plan solicitado.");
            return "redirect:/planes";
        }
        model.addAttribute("plan", planOpt.get());
        return "planes/ver/detalle";
    }

    // 3. Consultar datos del plan en JSON para precargar el modal en modo edición
    @GetMapping("/modificar/{id}")
    @ResponseBody
    public ResponseEntity<Plan> obtenerPlanParaEditar(@PathVariable String id) {
        return planService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 4. Registrar nuevo plan (solo cuando modoEdicion == false)
    @PostMapping("/nuevo")
    public String nuevoPlan(
            @RequestParam(defaultValue = "false") boolean modoEdicion,
            @RequestParam String nombre,
            @RequestParam Double precio,
            @RequestParam Integer duracionDias,
            @RequestParam(required = false) String beneficiosTexto,
            RedirectAttributes redirectAttributes
    ) {
        if (modoEdicion) {
            redirectAttributes.addFlashAttribute("mensajeError", "Operación inválida para registro de plan.");
            return "redirect:/planes";
        }

        planService.crearPlan(nombre, precio, duracionDias, beneficiosTexto);
        redirectAttributes.addFlashAttribute("mensajeExito", "Plan registrado correctamente en el catálogo.");
        return "redirect:/planes";
    }

    // 5. Guardar cambios de plan existente (solo cuando modoEdicion == true)
    @PostMapping("/modificar")
    public String modificarPlan(
            @RequestParam(defaultValue = "false") boolean modoEdicion,
            @RequestParam String id,
            @RequestParam String nombre,
            @RequestParam Double precio,
            @RequestParam Integer duracionDias,
            @RequestParam(required = false) String beneficiosTexto,
            RedirectAttributes redirectAttributes
    ) {
        if (!modoEdicion || id == null || id.isBlank()) {
            redirectAttributes.addFlashAttribute("mensajeError", "Operación inválida para modificación de plan.");
            return "redirect:/planes";
        }

        boolean actualizado = planService.actualizarPlan(id, nombre, precio, duracionDias, beneficiosTexto);
        if (actualizado) {
            redirectAttributes.addFlashAttribute("mensajeExito", "Plan actualizado correctamente.");
        } else {
            redirectAttributes.addFlashAttribute("mensajeError", "No se encontró el plan para actualizar.");
        }
        return "redirect:/planes";
    }

    // 6. Eliminación lógica (Soft Delete)
    @PostMapping("/eliminar/{id}")
    public String eliminarPlan(@PathVariable String id, RedirectAttributes redirectAttributes) {
        boolean eliminado = planService.eliminarPlanLogico(id);
        if (eliminado) {
            redirectAttributes.addFlashAttribute("mensajeExito", "Plan eliminado del catálogo.");
        } else {
            redirectAttributes.addFlashAttribute("mensajeError", "No se encontró el plan a eliminar.");
        }
        return "redirect:/planes";
    }
}