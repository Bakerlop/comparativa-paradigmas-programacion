package ec.edu.espe.inventariohardware.service;

import ec.edu.espe.inventariohardware.ai.AiService;
import ec.edu.espe.inventariohardware.dto.ReporteCategoriaDTO;
import ec.edu.espe.inventariohardware.entity.Categoria;
import ec.edu.espe.inventariohardware.entity.Estado;
import ec.edu.espe.inventariohardware.entity.HardwareEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class HardwareService {

    private final AiService aiService;

    public HardwareService(AiService aiService) {
        this.aiService = aiService;
    }

    public List<HardwareEntity> generarDatos() {
        List<HardwareEntity> equipos = new ArrayList<>();
        Categoria[] categorias = Categoria.values();

        for (int i = 1; i <= 10000; i++) {
            HardwareEntity equipo = new HardwareEntity(
                    (long) i,
                    "Equipo-" + i,
                    categorias[i % categorias.length],
                    BigDecimal.valueOf(500 + (i % 5000)),
                    LocalDate.now().minusYears(i % 8),
                    i % 4 == 0 ? Estado.DEBAJA : Estado.ACTIVO
            );

            equipos.add(equipo);
        }

        return equipos;
    }

    public Map<String, Object> reporteImperativo() {
        List<HardwareEntity> datos = generarDatos();
        LocalDate fechaLimite = LocalDate.now().minusYears(5);

        Map<Categoria, List<HardwareEntity>> agrupados = new HashMap<>();

        for (HardwareEntity equipo : datos) {
            if (equipo.getEstado() == Estado.ACTIVO &&
                    equipo.getFechaCompra().isAfter(fechaLimite)) {

                if (!agrupados.containsKey(equipo.getCategoria())) {
                    agrupados.put(equipo.getCategoria(), new ArrayList<>());
                }

                agrupados.get(equipo.getCategoria()).add(equipo);
            }
        }

        List<ReporteCategoriaDTO> reportes = new ArrayList<>();

        for (Map.Entry<Categoria, List<HardwareEntity>> entry : agrupados.entrySet()) {
            Categoria categoria = entry.getKey();
            List<HardwareEntity> equipos = entry.getValue();

            BigDecimal valorTotal = BigDecimal.ZERO;
            HardwareEntity equipoMasCaro = null;

            for (HardwareEntity equipo : equipos) {
                valorTotal = valorTotal.add(equipo.getPrecio());

                if (equipoMasCaro == null ||
                        equipo.getPrecio().compareTo(equipoMasCaro.getPrecio()) > 0) {
                    equipoMasCaro = equipo;
                }
            }

            BigDecimal promedio = valorTotal.divide(
                    BigDecimal.valueOf(equipos.size()),
                    2,
                    RoundingMode.HALF_UP
            );

            ReporteCategoriaDTO reporte = new ReporteCategoriaDTO(
                    categoria,
                    valorTotal,
                    promedio,
                    equipoMasCaro
            );

            reportes.add(reporte);
        }

        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("paradigma", "Imperativo");
        respuesta.put("resumenInventarioAI", aiService.generarResumenInventario());
        respuesta.put("cantidadCategorias", reportes.size());
        respuesta.put("reporte", reportes);

        return respuesta;
    }

    public Map<String, Object> reporteFuncional() {
        List<HardwareEntity> datos = generarDatos();
        LocalDate fechaLimite = LocalDate.now().minusYears(5);

        Map<Categoria, List<HardwareEntity>> agrupados = datos.stream()
                .filter(equipo -> equipo.getEstado() == Estado.ACTIVO)
                .filter(equipo -> equipo.getFechaCompra().isAfter(fechaLimite))
                .collect(Collectors.groupingBy(HardwareEntity::getCategoria));

        List<ReporteCategoriaDTO> reportes = agrupados.entrySet()
                .stream()
                .map(entry -> {
                    Categoria categoria = entry.getKey();
                    List<HardwareEntity> equipos = entry.getValue();

                    BigDecimal valorTotal = equipos.stream()
                            .map(HardwareEntity::getPrecio)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    BigDecimal promedio = valorTotal.divide(
                            BigDecimal.valueOf(equipos.size()),
                            2,
                            RoundingMode.HALF_UP
                    );

                    Optional<HardwareEntity> equipoMasCaroOptional = equipos.stream()
                            .max(Comparator.comparing(HardwareEntity::getPrecio));

                    return new ReporteCategoriaDTO(
                            categoria,
                            valorTotal,
                            promedio,
                            equipoMasCaroOptional.orElse(null)
                    );
                })
                .collect(Collectors.toList());

        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("paradigma", "Funcional / Declarativo con Streams");
        respuesta.put("resumenInventarioAI", aiService.generarResumenInventario());
        respuesta.put("cantidadCategorias", reportes.size());
        respuesta.put("reporte", reportes);

        return respuesta;
    }
}