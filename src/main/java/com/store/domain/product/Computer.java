package com.store.domain.product;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
// Builder Pattern + LSP: Computer extends Product and can be created using Builder.
public class Computer extends Product {
    private final String processor;
    private final int ram;
    private final int disk;
    private final String graphicCard;
    private final String powerSupply;
    // Builder Pattern: simplifies creation of Computer objects with many attributes.
    @Builder
    public Computer (
            String id,
            String name,
            BigDecimal price,
            int availableQuantity,
            String processor,
            int ram,
            int disk,
            String graphicCard,
            String powerSupply) {
        super(id, name, price, availableQuantity);

        validateSpecification(processor, ram, disk, graphicCard, powerSupply);

        this.processor = processor;
        this.ram = ram;
        this.disk = disk;
        this.graphicCard = graphicCard;
        this.powerSupply = powerSupply;
    }
    // DRY: computer specification validation is centralized in one method.
    private void validateSpecification (
            String processor,
            int ram,
            int disk,
            String graphicCard,
            String powerSupply) {
        Objects.requireNonNull(processor, "processor cannot be null");
        Objects.requireNonNull(graphicCard, "graphicCard cannot be null");
        Objects.requireNonNull(powerSupply, "powerSupply cannot be null");

        if (processor.isBlank()) {
            throw new IllegalArgumentException("Processor cannot be blank");
        }

        if (graphicCard.isBlank()) {
            throw new IllegalArgumentException("Graphic card cannot be blank");
        }

        if (powerSupply.isBlank()) {
            throw new IllegalArgumentException("Power supply cannot be blank");
        }

        if (ram <= 0) {
            throw new IllegalArgumentException("RAM must be greater than 0");
        }

        if (disk <= 0) {
            throw new IllegalArgumentException("Disk size must be greater than 0");
        }
    }
}
