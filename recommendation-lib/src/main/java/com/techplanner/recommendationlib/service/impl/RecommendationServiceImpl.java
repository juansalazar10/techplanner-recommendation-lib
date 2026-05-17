package com.techplanner.recommendationlib.service.impl;

import com.techplanner.recommendationlib.model.ComponentRecommendation;
import com.techplanner.recommendationlib.model.RecommendationRequest;
import com.techplanner.recommendationlib.model.RecommendationResult;
import com.techplanner.recommendationlib.model.UsageType;
import com.techplanner.recommendationlib.service.RecommendationService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de RecommendationService que genera configuraciones
 * de componentes de PC según el tipo de uso.
 *
 * Esta clase puede ser utilizada como bean de Spring en aplicaciones que
 * requieran inyección de dependencias, agregando @Service si es necesario.
 */
public class RecommendationServiceImpl implements RecommendationService {

    @Override
    public RecommendationResult recommend(RecommendationRequest request) {
        // Convertir el tipo de uso a enum
        UsageType usageType = UsageType.from(request.usageType());

        // Generar componentes según el tipo de uso
        List<ComponentRecommendation> components = generateComponents(usageType);

        // Calcular precio total estimado
        BigDecimal totalPrice = calculateTotalPrice(components);

        // Generar notas adicionales
        List<String> notes = generateNotes(usageType, request.budget(), totalPrice);

        return new RecommendationResult(usageType, components, totalPrice, notes);
    }

    private List<ComponentRecommendation> generateComponents(UsageType usageType) {
        return switch (usageType) {
            case GAMING -> generateGamingComponents();
            case DESIGN -> generateDesignComponents();
            case SERVERS -> generateServerComponents();
            case BUDGET -> generateBudgetComponents();
            case OFFICE -> generateOfficeComponents();
        };
    }

    private List<ComponentRecommendation> generateGamingComponents() {
        List<ComponentRecommendation> components = new ArrayList<>();

        // CPU - High end (Ryzen 7 7700X or i7-13700K)
        components.add(new ComponentRecommendation(
                "CPU",
                "AMD Ryzen 7 7700X",
                new BigDecimal("399.99"),
                "AM5",
                null,
                null,
                105,
                null,
                null,
                null,
                List.of("AM5", "AM4"),
                null,
                null
        ));

        // GPU - Powerful dedicated (RTX 4070)
        components.add(new ComponentRecommendation(
                "GPU",
                "NVIDIA GeForce RTX 4070",
                new BigDecimal("599.99"),
                null,
                null,
                null,
                200,
                null,
                null,
                null,
                null,
                null,
                null
        ));

        // RAM - 32GB DDR5
        components.add(new ComponentRecommendation(
                "RAM",
                "Corsair Vengeance DDR5 32GB (2x16GB) 5600MHz",
                new BigDecimal("199.99"),
                null,
                "DDR5",
                32,
                null,
                null,
                128,
                null,
                null,
                List.of("DDR5", "DDR4"),
                null
        ));

        // Storage - 1TB NVMe
        components.add(new ComponentRecommendation(
                "Storage",
                "Samsung 990 Pro 1TB NVMe SSD",
                new BigDecimal("149.99"),
                null,
                null,
                1024,
                null,
                null,
                null,
                "NVMe M.2",
                null,
                null,
                List.of("NVMe M.2", "SATA")
        ));

        // PSU - 750W
        components.add(new ComponentRecommendation(
                "PSU",
                "Seasonic Focus Plus 750W Gold",
                new BigDecimal("129.99"),
                null,
                null,
                null,
                null,
                750,
                null,
                null,
                null,
                null,
                null
        ));

        return components;
    }

    private List<ComponentRecommendation> generateOfficeComponents() {
        List<ComponentRecommendation> components = new ArrayList<>();

        // CPU - Budget/Mid range (Ryzen 3 or i3)
        components.add(new ComponentRecommendation(
                "CPU",
                "AMD Ryzen 5 5500",
                new BigDecimal("119.99"),
                "AM4",
                null,
                null,
                65,
                null,
                null,
                null,
                List.of("AM4", "AM5"),
                null,
                null
        ));

        // GPU - Integrated
        components.add(new ComponentRecommendation(
                "GPU",
                "Integrated (Radeon Vega 7)",
                new BigDecimal("0.00"),
                null,
                null,
                null,
                0,
                null,
                null,
                null,
                null,
                null,
                null
        ));

        // RAM - 16GB DDR4
        components.add(new ComponentRecommendation(
                "RAM",
                "Kingston Fury Beast 16GB (2x8GB) DDR4 3200MHz",
                new BigDecimal("59.99"),
                null,
                "DDR4",
                16,
                null,
                null,
                64,
                null,
                null,
                List.of("DDR4", "DDR3"),
                null
        ));

        // Storage - 512GB SSD
        components.add(new ComponentRecommendation(
                "Storage",
                "Samsung 870 QVO 512GB SATA SSD",
                new BigDecimal("49.99"),
                null,
                null,
                512,
                null,
                null,
                null,
                "SATA",
                null,
                null,
                List.of("SATA", "NVMe M.2")
        ));

        // PSU - 450W
        components.add(new ComponentRecommendation(
                "PSU",
                "Corsair CV 450W",
                new BigDecimal("49.99"),
                null,
                null,
                null,
                null,
                450,
                null,
                null,
                null,
                null,
                null
        ));

        return components;
    }

    private List<ComponentRecommendation> generateDesignComponents() {
        List<ComponentRecommendation> components = new ArrayList<>();

        // CPU - High end (i7 or Ryzen 7)
        components.add(new ComponentRecommendation(
                "CPU",
                "Intel Core i7-13700K",
                new BigDecimal("429.99"),
                "LGA1700",
                null,
                null,
                125,
                null,
                null,
                null,
                List.of("LGA1700", "LGA1200"),
                null,
                null
        ));

        // GPU - Mid to High dedicated (RTX 4060 Ti or RTX 3070)
        components.add(new ComponentRecommendation(
                "GPU",
                "NVIDIA GeForce RTX 4070 Super",
                new BigDecimal("749.99"),
                null,
                null,
                null,
                220,
                null,
                null,
                null,
                null,
                null,
                null
        ));

        // RAM - 32GB or 48GB DDR5
        components.add(new ComponentRecommendation(
                "RAM",
                "Corsair Vengeance DDR5 32GB (2x16GB) 5600MHz",
                new BigDecimal("199.99"),
                null,
                "DDR5",
                32,
                null,
                null,
                128,
                null,
                null,
                List.of("DDR5", "DDR4"),
                null
        ));

        // Storage - 1TB NVMe
        components.add(new ComponentRecommendation(
                "Storage",
                "WD Black SN850X 1TB NVMe SSD",
                new BigDecimal("119.99"),
                null,
                null,
                1024,
                null,
                null,
                null,
                "NVMe M.2",
                null,
                null,
                List.of("NVMe M.2", "SATA")
        ));

        // PSU - 650W+
        components.add(new ComponentRecommendation(
                "PSU",
                "Seasonic Focus Plus 750W Gold",
                new BigDecimal("129.99"),
                null,
                null,
                null,
                null,
                750,
                null,
                null,
                null,
                null,
                null
        ));

        return components;
    }

    private List<ComponentRecommendation> generateServerComponents() {
        List<ComponentRecommendation> components = new ArrayList<>();

        // CPU - Server class (Xeon or EPYC)
        components.add(new ComponentRecommendation(
                "CPU",
                "Intel Xeon W5-2455X",
                new BigDecimal("1299.99"),
                "LGA4677",
                null,
                null,
                210,
                null,
                null,
                null,
                List.of("LGA4677", "FCLGA4094"),
                null,
                null
        ));

        // GPU - Optional server GPU (Tesla or RTX)
        components.add(new ComponentRecommendation(
                "GPU",
                "NVIDIA L40S",
                new BigDecimal("7299.99"),
                null,
                null,
                null,
                320,
                null,
                null,
                null,
                null,
                null,
                null
        ));

        // RAM - 64GB+ ECC
        components.add(new ComponentRecommendation(
                "RAM",
                "SK Hynix HMA84GR7MFR4N-TF ECC 32GB DDR4",
                new BigDecimal("349.99"),
                null,
                "DDR4-ECC",
                32,
                null,
                null,
                2048,
                null,
                null,
                List.of("DDR4-ECC", "DDR5-ECC"),
                null
        ));

        // Storage - 2TB NVMe or SSD
        components.add(new ComponentRecommendation(
                "Storage",
                "Samsung PM1735 3.2TB NVMe SSD",
                new BigDecimal("1799.99"),
                null,
                null,
                3200,
                null,
                null,
                null,
                "NVMe U.2",
                null,
                null,
                List.of("NVMe U.2", "SAS SSD")
        ));

        // PSU - 1000W+ Redundant
        components.add(new ComponentRecommendation(
                "PSU",
                "Seasonic X1000 1000W Titanium (Redundant)",
                new BigDecimal("299.99"),
                null,
                null,
                null,
                null,
                1000,
                null,
                null,
                null,
                null,
                null
        ));

        return components;
    }

    private List<ComponentRecommendation> generateBudgetComponents() {
        List<ComponentRecommendation> components = new ArrayList<>();

        // CPU - Entry level (Pentium or Ryzen 3)
        components.add(new ComponentRecommendation(
                "CPU",
                "AMD Ryzen 3 3100",
                new BigDecimal("89.99"),
                "AM4",
                null,
                null,
                65,
                null,
                null,
                null,
                List.of("AM4"),
                null,
                null
        ));

        // GPU - Integrated or Entry level
        components.add(new ComponentRecommendation(
                "GPU",
                "Integrated (Radeon Vega 3)",
                new BigDecimal("0.00"),
                null,
                null,
                null,
                0,
                null,
                null,
                null,
                null,
                null,
                null
        ));

        // RAM - 8GB DDR4
        components.add(new ComponentRecommendation(
                "RAM",
                "Kingston Fury Beast 8GB DDR4 3200MHz",
                new BigDecimal("29.99"),
                null,
                "DDR4",
                8,
                null,
                null,
                32,
                null,
                null,
                List.of("DDR4", "DDR3"),
                null
        ));

        // Storage - 256GB SSD
        components.add(new ComponentRecommendation(
                "Storage",
                "Kingston A400 256GB SATA SSD",
                new BigDecimal("19.99"),
                null,
                null,
                256,
                null,
                null,
                null,
                "SATA",
                null,
                null,
                List.of("SATA")
        ));

        // PSU - 300W
        components.add(new ComponentRecommendation(
                "PSU",
                "Seasonic S12II 520W Bronze",
                new BigDecimal("39.99"),
                null,
                null,
                null,
                null,
                520,
                null,
                null,
                null,
                null,
                null
        ));

        return components;
    }

    private BigDecimal calculateTotalPrice(List<ComponentRecommendation> components) {
        return components.stream()
                .map(ComponentRecommendation::price)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private List<String> generateNotes(UsageType usageType, BigDecimal budget, BigDecimal totalPrice) {
        List<String> notes = new ArrayList<>();

        notes.add("Configuración recomendada para " + usageType.name().toLowerCase());

        if (budget != null && totalPrice.compareTo(budget) > 0) {
            notes.add("⚠️ El precio total estimado (" + totalPrice + ") supera el presupuesto (" + budget + ")");
            notes.add("Considere ajustar algunos componentes o esperar ofertas");
        }

        switch (usageType) {
            case GAMING:
                notes.add("✓ GPU potente para máximo rendimiento en gaming");
                notes.add("✓ CPU de alta gama para no crear cuello de botella");
                notes.add("✓ 32GB DDR5 para mejor rendimiento en juegos modernos");
                notes.add("Recomendado: Monitor 1440p 144Hz+ para aprovechar rendimiento");
                break;
            case OFFICE:
                notes.add("✓ Configuración económica para tareas de oficina");
                notes.add("✓ GPU integrada suficiente para productividad");
                notes.add("✓ 16GB de RAM más que suficiente para multitarea");
                notes.add("Ideal para: navegación, documentos, videoconferencias");
                break;
            case DESIGN:
                notes.add("✓ GPU dedicada para aceleración en software de diseño");
                notes.add("✓ CPU potente para renderizado rápido");
                notes.add("✓ 32GB de RAM para manejar proyectos grandes");
                notes.add("Recomendado: Monitor 4K con amplio espacio de color");
                break;
            case SERVERS:
                notes.add("✓ Componentes servidores con ECC y redundancia");
                notes.add("✓ GPU L40S para AI/ML workloads");
                notes.add("✓ Máximo uptime y confiabilidad");
                notes.add("Nota: Requiere certificación y soporte empresarial");
                break;
            case BUDGET:
                notes.add("✓ Presupuesto ultra bajo para necesidades básicas");
                notes.add("✓ Ideal para estudiantes o usuarios con presupuesto limitado");
                notes.add("✓ Suficiente para navegación y tareas básicas");
                notes.add("Limitaciones: No recomendado para gaming o diseño profesional");
                break;
        }

        return notes;
    }
}
