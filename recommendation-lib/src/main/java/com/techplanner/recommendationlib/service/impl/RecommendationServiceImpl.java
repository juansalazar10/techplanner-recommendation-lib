package com.techplanner.recommendationlib.service.impl;

import com.techplanner.recommendationlib.model.ComponentRecommendation;
import com.techplanner.recommendationlib.model.RecommendationRequest;
import com.techplanner.recommendationlib.model.RecommendationResult;
import com.techplanner.recommendationlib.model.UsageType;
import com.techplanner.recommendationlib.service.RecommendationService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class RecommendationServiceImpl implements RecommendationService {

    @Override
    public RecommendationResult recommend(RecommendationRequest request) {

        UsageType usageType = UsageType.from(request.usageType());

        List<ComponentRecommendation> components = generateComponents(usageType);

        BigDecimal totalPrice = calculateTotalPrice(components);

        List<String> notes = generateNotes(usageType, request.budget(), totalPrice);

        return new RecommendationResult(usageType, components, totalPrice, notes);
    }

    private List<ComponentRecommendation> generateComponents(UsageType usageType) {
        return switch (usageType) {
            case GAMING -> generateGamingComponents();
            case OFFICE -> generateOfficeComponents();
                        case DESIGN -> generateDesignComponents();
                        case WORKSTATION -> generateWorkstationComponents();
                        case SERVERS -> generateServerComponents();
                        case BUDGET -> generateBudgetComponents();
        };
    }

    // =========================
    // GAMING
    // =========================
    private List<ComponentRecommendation> generateGamingComponents() {
        List<ComponentRecommendation> components = new ArrayList<>();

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

        components.add(new ComponentRecommendation(
                "GPU",
                "NVIDIA RTX 4070",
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

        components.add(new ComponentRecommendation(
                "RAM",
                "32GB DDR5",
                new BigDecimal("160.00"),
                null,
                "DDR5",
                32,
                null,
                null,
                128,
                null,
                null,
                List.of("DDR5"),
                null
        ));

        components.add(new ComponentRecommendation(
                "Storage",
                "1TB NVMe",
                new BigDecimal("90.00"),
                null,
                null,
                1000,
                null,
                null,
                null,
                "NVMe",
                null,
                null,
                List.of("NVMe")
        ));

        components.add(new ComponentRecommendation(
                "PSU",
                "750W Gold",
                new BigDecimal("110.00"),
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

    // =========================
    // OFFICE (BÁSICO)
    // =========================
    private List<ComponentRecommendation> generateOfficeComponents() {
        List<ComponentRecommendation> components = new ArrayList<>();

        components.add(new ComponentRecommendation(
                "CPU",
                "Intel i3 13100",
                new BigDecimal("120.00"),
                "LGA1700",
                null,
                null,
                60,
                null,
                null,
                null,
                List.of("LGA1700"),
                null,
                null
        ));

        components.add(new ComponentRecommendation(
                "GPU",
                "Integrated",
                BigDecimal.ZERO,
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

        components.add(new ComponentRecommendation(
                "RAM",
                "16GB DDR4",
                new BigDecimal("50.00"),
                null,
                "DDR4",
                16,
                null,
                null,
                64,
                null,
                null,
                List.of("DDR4"),
                null
        ));

        components.add(new ComponentRecommendation(
                "Storage",
                "512GB SSD",
                new BigDecimal("40.00"),
                null,
                null,
                512,
                null,
                null,
                null,
                "SATA",
                null,
                null,
                List.of("SATA")
        ));

        components.add(new ComponentRecommendation(
                "PSU",
                "450W Bronze",
                new BigDecimal("60.00"),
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

    // =========================
    // WORKSTATION (MEJOR QUE OFFICE)
    // =========================
    private List<ComponentRecommendation> generateWorkstationComponents() {
        List<ComponentRecommendation> components = new ArrayList<>();

        components.add(new ComponentRecommendation(
                "CPU",
                "Intel i7 13700",
                new BigDecimal("320.00"),
                "LGA1700",
                null,
                null,
                125,
                null,
                null,
                null,
                List.of("LGA1700"),
                null,
                null
        ));

        components.add(new ComponentRecommendation(
                "GPU",
                "RTX 4060",
                new BigDecimal("350.00"),
                null,
                null,
                null,
                160,
                null,
                null,
                null,
                null,
                null,
                null
        ));

        components.add(new ComponentRecommendation(
                "RAM",
                "32GB DDR4",
                new BigDecimal("90.00"),
                null,
                "DDR4",
                32,
                null,
                null,
                128,
                null,
                null,
                List.of("DDR4"),
                null
        ));

        components.add(new ComponentRecommendation(
                "Storage",
                "1TB NVMe",
                new BigDecimal("90.00"),
                null,
                null,
                1000,
                null,
                null,
                null,
                "NVMe",
                null,
                null,
                List.of("NVMe")
        ));

        components.add(new ComponentRecommendation(
                "PSU",
                "650W Gold",
                new BigDecimal("90.00"),
                null,
                null,
                null,
                null,
                650,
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

        components.add(new ComponentRecommendation(
                "CPU",
                "Intel i9 13900K",
                new BigDecimal("560.00"),
                "LGA1700",
                null,
                null,
                125,
                null,
                null,
                null,
                List.of("LGA1700"),
                null,
                null
        ));

        components.add(new ComponentRecommendation(
                "GPU",
                "NVIDIA RTX 4080",
                new BigDecimal("1200.00"),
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

        components.add(new ComponentRecommendation(
                "RAM",
                "64GB DDR5",
                new BigDecimal("280.00"),
                null,
                "DDR5",
                64,
                null,
                null,
                192,
                null,
                null,
                List.of("DDR5"),
                null
        ));

        components.add(new ComponentRecommendation(
                "Storage",
                "2TB NVMe",
                new BigDecimal("220.00"),
                null,
                null,
                2000,
                null,
                null,
                null,
                "NVMe",
                null,
                null,
                List.of("NVMe")
        ));

        components.add(new ComponentRecommendation(
                "PSU",
                "1000W Gold",
                new BigDecimal("180.00"),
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

    private List<ComponentRecommendation> generateServerComponents() {
        List<ComponentRecommendation> components = new ArrayList<>();

        components.add(new ComponentRecommendation(
                "CPU",
                "AMD EPYC",
                new BigDecimal("2000.00"),
                "SP5",
                null,
                null,
                280,
                null,
                null,
                null,
                List.of("SP5"),
                null,
                null
        ));

        components.add(new ComponentRecommendation(
                "GPU",
                "None / Optional",
                BigDecimal.ZERO,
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

        components.add(new ComponentRecommendation(
                "RAM",
                "128GB ECC",
                new BigDecimal("800.00"),
                null,
                "DDR5 ECC",
                128,
                null,
                null,
                1024,
                null,
                null,
                List.of("DDR5 ECC"),
                null
        ));

        components.add(new ComponentRecommendation(
                "Storage",
                "4TB SATA RAID",
                new BigDecimal("400.00"),
                null,
                null,
                4000,
                null,
                null,
                null,
                "SATA",
                null,
                null,
                List.of("SATA", "NVMe")
        ));

        components.add(new ComponentRecommendation(
                "PSU",
                "1200W Platinum",
                new BigDecimal("250.00"),
                null,
                null,
                null,
                null,
                1200,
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

        components.add(new ComponentRecommendation(
                "CPU",
                "Intel Pentium Gold",
                new BigDecimal("70.00"),
                "LGA1700",
                null,
                null,
                46,
                null,
                null,
                null,
                List.of("LGA1700"),
                null,
                null
        ));

        components.add(new ComponentRecommendation(
                "GPU",
                "Integrated",
                BigDecimal.ZERO,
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

        components.add(new ComponentRecommendation(
                "RAM",
                "8GB DDR4",
                new BigDecimal("25.00"),
                null,
                "DDR4",
                8,
                null,
                null,
                64,
                null,
                null,
                List.of("DDR4"),
                null
        ));

        components.add(new ComponentRecommendation(
                "Storage",
                "256GB SSD",
                new BigDecimal("25.00"),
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

        components.add(new ComponentRecommendation(
                "PSU",
                "400W Bronze",
                new BigDecimal("50.00"),
                null,
                null,
                null,
                null,
                400,
                null,
                null,
                null,
                null,
                null
        ));

        return components;
    }

    // =========================
    // TOTAL
    // =========================
    private BigDecimal calculateTotalPrice(List<ComponentRecommendation> components) {
        return components.stream()
                .map(ComponentRecommendation::price)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private List<String> generateNotes(UsageType usageType, BigDecimal budget, BigDecimal totalPrice) {
        List<String> notes = new ArrayList<>();

        notes.add("Configuración para: " + usageType.name());

        if (budget != null && totalPrice.compareTo(budget) > 0) {
            notes.add("⚠️ Excede presupuesto");
        }

        switch (usageType) {
            case GAMING -> notes.add("Alto rendimiento gaming");
            case OFFICE -> notes.add("Uso básico oficina");
            case DESIGN -> notes.add("Diseño profesional");
                        case WORKSTATION -> notes.add("Productividad avanzada y multitarea");
            case SERVERS -> notes.add("Servidor / enterprise");
            case BUDGET -> notes.add("Económico");
        }

        return notes;
    }
}