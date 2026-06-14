package com.example.dronemanagement.controller;

import com.example.dronemanagement.entity.Drone;
import com.example.dronemanagement.entity.DroneDTO;
import com.example.dronemanagement.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/drones")
public class DroneController {

    @Autowired
    private DroneService droneService;

    @GetMapping
    public String listDrones(Model model, @RequestParam(required = false) String search) {
        List<Drone> drones;
        if (search != null && !search.isEmpty()) {
            drones = droneService.searchDronesByModel(search);
        } else {
            drones = droneService.getAllDrones();
        }
        model.addAttribute("drones", drones);
        model.addAttribute("search", search);
        return "drone/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("droneDTO", new DroneDTO());
        return "drone/add";
    }

    @PostMapping("/add")
    public String addDrone(@Valid @ModelAttribute DroneDTO droneDTO, BindingResult result) {
        if (result.hasErrors()) {
            return "drone/add";
        }
        droneService.createDrone(droneDTO);
        return "redirect:/drones";
    }

    @GetMapping("/generate")
    public String generateDrone() {
        droneService.generateDroneWithAI();
        return "redirect:/drones";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Drone drone = droneService.getDroneById(id);
        if (drone == null) {
            return "redirect:/drones";
        }
        DroneDTO droneDTO = convertToDTO(drone);
        model.addAttribute("droneDTO", droneDTO);
        model.addAttribute("id", id);
        return "drone/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateDrone(@PathVariable Long id, @Valid @ModelAttribute DroneDTO droneDTO, 
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("id", id);
            return "drone/edit";
        }
        droneService.updateDrone(id, droneDTO);
        return "redirect:/drones";
    }

    @GetMapping("/delete/{id}")
    public String deleteDrone(@PathVariable Long id) {
        droneService.deleteDrone(id);
        return "redirect:/drones";
    }

    @GetMapping("/view/{id}")
    public String viewDrone(@PathVariable Long id, Model model) {
        Drone drone = droneService.getDroneById(id);
        if (drone == null) {
            return "redirect:/drones";
        }
        model.addAttribute("drone", drone);
        return "drone/view";
    }

    private DroneDTO convertToDTO(Drone drone) {
        return DroneDTO.builder()
                .id(drone.getId())
                .model(drone.getModel())
                .manufacturer(drone.getManufacturer())
                .maxAltitude(drone.getMaxAltitude())
                .maxSpeed(drone.getMaxSpeed())
                .batteryCapacity(drone.getBatteryCapacity())
                .weight(drone.getWeight())
                .cameraResolution(drone.getCameraResolution())
                .range(drone.getRange())
                .status(drone.getStatus())
                .build();
    }
}
