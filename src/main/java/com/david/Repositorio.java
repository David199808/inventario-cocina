package com.david;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Repositorio<T> {

  private Map<Long, T> datos = new HashMap<>();

  public void guardar(Long id, T elemento) {
    datos.put(id, elemento);
  }

  public Optional<T> buscar(Long id) {
    return Optional.ofNullable(datos.get(id));
  }

  public List<T> listar() {
    return List.copyOf(datos.values());
  }

  public void eliminar(Long id) {
    if (!datos.containsKey(id)) {
      throw new IllegalArgumentException("No existe un elemento con id " + id);
    }
    datos.remove(id);
  }
}
