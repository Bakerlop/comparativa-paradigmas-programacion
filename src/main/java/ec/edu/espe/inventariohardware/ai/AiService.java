package ec.edu.espe.inventariohardware.ai;

import org.springframework.stereotype.Service;

@Service
public class AiService {

    public String generarResumenInventario() {

        return """
                Resumen de Inventario:
                Se analizaron equipos activos adquiridos en los últimos 5 años,
                agrupados por categoría para calcular valor total, promedio y equipo más caro.
                """;
    }
}