package com.example.proj.model;

public record Statistics(
        int properties, int apartments, int houses,
        double minPrice, double maxPrice, double avgPrice, double avgPricePerSqm,
        double avgArea, double avgMaintenance, double avgLandArea) {}