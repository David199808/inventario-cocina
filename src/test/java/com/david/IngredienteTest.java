package com.david;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class IngredienteTest {

  @Test
  void registrarSalidaRestaLaCantidad() {
    Ingrediente carne = new Ingrediente(1L, "Carne", Unidad.KILO,
        new BigDecimal("10"), new BigDecimal("5"), Categoria.COMIDA);

    carne.registrarSalida(new BigDecimal("3"));

    assertThat(carne.getCantidad()).isEqualByComparingTo("7");
  }

  @Test
  void registrarSalidaRestaLaCantidadTotal() {
    Ingrediente carne = new Ingrediente(1L, "Carne", Unidad.KILO,
        new BigDecimal("10"), new BigDecimal("5"), Categoria.COMIDA);

    carne.registrarSalida(new BigDecimal("10"));

    assertThat(carne.getCantidad()).isEqualByComparingTo("0");
  }

  @Test
  void lanzarErrorRegistrarSalidaMasDeLaCantidad() {
    Ingrediente carne = new Ingrediente(1L, "Carne", Unidad.KILO,
        new BigDecimal("10"), new BigDecimal("5"), Categoria.COMIDA);

    assertThatThrownBy(() -> carne.registrarSalida(new BigDecimal("10.5"))).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("No hay suficiente Carne para sacar");
  }

  @Test
  void lanzarErrorRegistrarSalidaConCero() {
    Ingrediente carne = new Ingrediente(1L, "Carne", Unidad.KILO,
        new BigDecimal("10"), new BigDecimal("5"), Categoria.COMIDA);

    assertThatThrownBy(() -> carne.registrarSalida(new BigDecimal("0"))).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("La cantidad debe ser mayor a 0");
  }

  @Test
  void lanzarErrorRegistrarSalidaConNull() {
    Ingrediente carne = new Ingrediente(1L, "Carne", Unidad.KILO,
        new BigDecimal("10"), new BigDecimal("5"), Categoria.COMIDA);

    assertThatThrownBy(() -> carne.registrarSalida(null)).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("La cantidad debe ser mayor a 0");
  }

  private Ingrediente carneCon(String cantidad, String minimo) {
    return new Ingrediente(1L, "Carne", Unidad.KILO,
        new BigDecimal(cantidad), new BigDecimal(minimo), Categoria.COMIDA);
  }

  @Test
  void noNecesitaComprarSiHayDeSobra() {
    assertThat(carneCon("12", "5").necesitaComprar()).isFalse();
  }

  @Test
  void noNecesitaComprarJustoEncimaDelMinimo() {
    assertThat(carneCon("5.1", "5").necesitaComprar()).isFalse();
  }

  @Test
  void necesitaComprarAlLlegarAlMinimo() {
    assertThat(carneCon("5", "5").necesitaComprar()).isTrue();
  }

  @Test
  void necesitaComprarPorDebajoDelMinimo() {
    assertThat(carneCon("2", "5").necesitaComprar()).isTrue();
  }

  @Test
  void conMinimoCeroAvisaCuandoSeAcaba() {
    assertThat(carneCon("0", "0").necesitaComprar()).isTrue();
  }
}
