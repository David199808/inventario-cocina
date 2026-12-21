package com.david;

import java.util.List;
import java.math.BigDecimal;

public class Inventario {

  private Repositorio<Ingrediente> repositorio = new Repositorio<>();

  public void registrar(Ingrediente ingrediente) {
    repositorio.guardar(ingrediente.getId(), ingrediente);
  }

  public List<Ingrediente> listar() {
    return repositorio.listar();
  }

  public void eliminar(Long id) {
    repositorio.eliminar(id);
  }

  public List<Ingrediente> listarPorCategoria(Categoria categoria) {
    return listar().stream().filter(i -> i.getCategoria() == categoria).toList();
  }

  public void registrarEntrada(Long id, BigDecimal entrada) {
    buscaIngrediente(id).registrarEntrada(entrada);
  }

  public void registrarSalida(Long id, BigDecimal salida) {
    buscaIngrediente(id).registrarSalida(salida);
  }

  public List<Ingrediente> ingredientesPorComprar() {
    return listar().stream().filter(Ingrediente::necesitaComprar).toList();
  }

  private Ingrediente buscaIngrediente(Long id) {
    return repositorio.buscar(id)
        .orElseThrow(() -> new IllegalArgumentException("No existe el ingrediente con id " + id));
  }
}
