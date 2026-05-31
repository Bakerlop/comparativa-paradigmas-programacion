package ec.edu.espe.inventariohardware.controller;

import ec.edu.espe.inventariohardware.service.HardwareService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/hardware")
public class HardwareController {

    private final HardwareService hardwareService;

    public HardwareController(HardwareService hardwareService) {
        this.hardwareService = hardwareService;
    }

    @GetMapping("/imperativo")
    public Map<String, Object> obtenerReporteImperativo() {
        return hardwareService.reporteImperativo();
    }

    @GetMapping("/funcional")
    public Map<String, Object> obtenerReporteFuncional() {
        return hardwareService.reporteFuncional();
    }
}