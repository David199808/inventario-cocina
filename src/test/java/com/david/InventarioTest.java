package com.david;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class InventarioTest {

  @Test
  void registrarEntradaSumaAlIngredienteCorrecto() {
    Inventario inventario = new Inventario();
    inventario.registrar(new Ingrediente(1L, "Carne", Unidad.KILO,
        new BigDecimal("10"), new BigDecimal("5"), Categoria.COMIDA));

    inventario.registrarEntrada(1L, new BigDecimal("4"));

    assertThat(inventario.listar().get(0).getCantidad()).isEqualByComparingTo("14");
  }

  @Test
  void lanzarErrorConIngredienteQueNoExiste() {
    Inventario inventario = new Inventario();

    assertThatThrownBy(() -> inventario.registrarSalida(99L, new BigDecimal("1")))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("No existe el ingrediente con id 99");
  }

  @Test
  void ingredientesPorComprarDevuelveSoloLosDelMinimo() {
    Inventario inventario = new Inventario();
    Ingrediente carne = new Ingrediente(1L, "Carne", Unidad.KILO,
        new BigDecimal("3"), new BigDecimal("5"), Categoria.COMIDA);
    Ingrediente pan = new Ingrediente(2L, "Pan", Unidad.UNIDAD,
        new BigDecimal("40"), new BigDecimal("20"), Categoria.COMIDA);
    inventario.registrar(carne);
    inventario.registrar(pan);

    assertThat(inventario.ingredientesPorComprar()).containsExactly(carne);
  }

  @Test
  void listarPorCategoriaDevuelveSoloEsaCategoria() {
    Inventario inventario = new Inventario();
    Ingrediente carne = new Ingrediente(1L, "Carne", Unidad.KILO,
        new BigDecimal("10"), new BigDecimal("5"), Categoria.COMIDA);
    Ingrediente gaseosa = new Ingrediente(2L, "Gaseosa", Unidad.LITRO,
        new BigDecimal("12"), new BigDecimal("6"), Categoria.BEBIDA);
    inventario.registrar(carne);
    inventario.registrar(gaseosa);

    assertThat(inventario.listarPorCategoria(Categoria.BEBIDA)).containsExactly(gaseosa);
  }
}
