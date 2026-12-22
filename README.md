# Inventario de cocina

Modelo de dominio en Java para controlar el inventario de la cocina de La Terraza: registrar ingredientes, las entradas cuando llega mercado y las salidas cuando se usan, y saber qué hay que comprar.

## Clases

| Clase            | Tipo    | Qué representa                                               |
| ---------------- | ------- | ------------------------------------------------------------ |
| `Ingrediente`    | `class` | Un ingrediente: nombre, unidad, cantidad, mínimo y categoría |
| `Unidad`         | `enum`  | `KILO`, `LITRO` y `UNIDAD`                                   |
| `Categoria`      | `enum`  | `COMIDA` y `BEBIDA`                                          |
| `Inventario`     | `class` | Registra ingredientes, sus entradas y salidas, y qué comprar |
| `Repositorio<T>` | `class` | CRUD genérico en memoria con un `HashMap`                    |

## Reglas de negocio

- El nombre, la unidad y la categoría son obligatorios.
- La cantidad y el mínimo no pueden ser negativos. El 0 sí se acepta: significa que se acabó.
- Una entrada o una salida debe ser mayor que 0.
- No se puede sacar más de lo que hay.
- Un ingrediente necesita compra cuando su cantidad llega al mínimo o baja de él.

## Decisiones de diseño

- **La cantidad vive en el `Ingrediente`**, que es una clase normal, porque cambia todo el día. El ingrediente se protege solo con `registrarEntrada` y `registrarSalida`, que validan antes de cambiar.
- **`BigDecimal`** para las cantidades, porque en una cocina hay decimales: 2,5 kilos o 1,5 litros.
- **El aviso se dispara al llegar al mínimo** (`<=`), no solo por debajo, para comprar a tiempo.
- **`Inventario` delega:** busca el ingrediente por id con un método privado y le pasa el trabajo.
- **`ingredientesPorComprar`** usa un stream con una _method reference_: `filter(Ingrediente::necesitaComprar)`.
- **Repositorio genérico reutilizado** de los proyectos `terraza-modelo` y `gestor-gastos`, sin cambios.

## Pruebas

14 Pruebas unitarias con JUnit 5 y AssertJ, con casos normales, límite y de error, como sacar exactamente lo que hay o llegar justo al mínimo.

```
mvn test
```

## Tecnologías

Java 25 · Maven · JUnit 5 · AssertJ

## Próximos pasos

- Menú de consola para usarlo en la cocina.
- Guardar el inventario en SQL Server.
- Conectarlo con los pedidos: que cada plato vendido descuente sus ingredientes.
