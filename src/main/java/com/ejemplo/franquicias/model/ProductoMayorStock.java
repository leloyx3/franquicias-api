package com.ejemplo.franquicias.model;

public record ProductoMayorStock(
    String sucursalId,
    String sucursal,
    String productoId,
    String producto,
    int stock
) {}
