package com.david;

import java.math.BigDecimal;

public class Ingrediente {

  private Long id;
  private String nombre;
  private Unidad unidad;
  private Categoria categoria;
  private BigDecimal cantidad;
  private BigDecimal minimo;

  public Ingrediente(Long id, String nombre, Unidad unidad, BigDecimal cantidad, BigDecimal minimo,
      Categoria categoria) {

    if (cantidad == null || cantidad.compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("La cantidad no puede ser negativa");
    }
    if (minimo == null || minimo.compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("El mínimo no puede ser negativo");
    }
    if (unidad == null) {
      throw new IllegalArgumentException("La unidad es obligatoria");
    }
    if (categoria == null) {
      throw new IllegalArgumentException("La categoría es obligatoria");
    }
    if (nombre == null || nombre.isBlank()) {
      throw new IllegalArgumentException("El nombre es obligatorio");
    }
    this.id = id;
    this.nombre = nombre;
    this.unidad = unidad;
    this.cantidad = cantidad;
    this.minimo = minimo;
    this.categoria = categoria;
  }

  public Long getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public Unidad getUnidad() {
    return unidad;
  }

  public BigDecimal getCantidad() {
    return cantidad;
  }

  public BigDecimal getMinimo() {
    return minimo;
  }

  public Categoria getCategoria() {
    return categoria;
  }

  public void registrarEntrada(BigDecimal entrada) {
    if (entrada == null || entrada.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
    }
    this.cantidad = this.cantidad.add(entrada);
  }

  public void registrarSalida(BigDecimal salida) {
    if (salida == null || salida.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
    }
    if (salida.compareTo(this.cantidad) > 0) {
      throw new IllegalArgumentException("No hay suficiente " + nombre + " para sacar");
    }
    this.cantidad = this.cantidad.subtract(salida);
  }

  public boolean necesitaComprar() {
    return cantidad.compareTo(this.minimo) <= 0;
  }
}