# Llanquihue Tour App - Evaluación Final Transversal

Prototipo en Java de un sistema de gestión para la agencia de turismo **Llanquihue Tour**. Permite cargar clientes desde un archivo `.txt`, buscarlos y filtrarlos, crear reservas de tours, y registrar guías, vehículos y colaboradores externos. Aplica encapsulamiento, composición, herencia, interfaces, polimorfismo, colecciones y excepciones personalizadas.

## Qué hace el programa

Al ejecutarlo aparece un menú de consola:

1. **Registrar cliente:** pide nombre, RUT (formato `12345678-5`) y correo. Si algún dato es inválido, avisa el motivo y no lo guarda.
2. **Cargar clientes desde archivo:** lee `resources/clientes.txt`. Las líneas con datos inválidos (nombre vacío, RUT con formato inválido, campos faltantes) se omiten con un aviso.
3. **Ver clientes:** muestra todos los clientes registrados o cargados.
4. **Buscar cliente por RUT:** devuelve el cliente o avisa que no existe.
5. **Filtrar clientes por dominio:** muestra los clientes cuyo correo contiene el dominio indicado (por ejemplo `@mail.cl`).
6. **Crear una reserva:** elige un cliente (por RUT) y un tour leído de `resources/tours.txt`, e indica la cantidad de personas. Calcula el total, rechaza cantidades inválidas y guarda la reserva en una lista.
7. **Ver reservas:** muestra las reservas creadas durante la ejecución (se guardan en memoria, no en archivo).
8. **Gestionar guías, vehículos y colaboradores:** abre un menú de ventanas (`JOptionPane`) para registrarlos y ver el resumen de todos.
0. **Salir.**

## Estructura del proyecto

| Paquete | Clases | Función |
|---|---|---|
| `app` | `Main` | Único punto de entrada: menú de consola |
| `model` | `Persona`, `Cliente`, `Reserva`, `Tour`, `Operador`, `RecursoAgencia`, `Guia`, `Vehiculo`, `ColaboradorExterno`, `ServicioTuristico`, `RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural`, `Registrable`, `DatoInvalidoException` | Clases del dominio, herencia e interfaz |
| `data` | `GestorClientes`, `GestorEntidades`, `GestorServicios` | Colecciones: agregar, recorrer, buscar y filtrar |
| `utils` | `LectorClientes`, `GestorDatos` | Lectura de los archivos `.txt` y conversión a objetos |
| `ui` | `MenuEntidades` | Menú gráfico con `JOptionPane` |

## Resumen de clases

- **`Persona`** (base) y **`Cliente`** (hija): nombre y RUT (formato `12345678-5`) validados con `DatoInvalidoException`; el cliente agrega el correo.
- **`RecursoAgencia`** (base) con **`Guia`**, **`Vehiculo`** y **`ColaboradorExterno`** (hijas): cada una agrega sus atributos y sobrescribe `toString()` reutilizando `super.toString()`.
- **`Registrable`** (interfaz): define `registrar()` y `mostrarDatos()`. La implementan `Cliente`, `Guia`, `Vehiculo` y `ColaboradorExterno`, y `GestorEntidades` las guarda juntas en una `List<Registrable>` usando `instanceof` para mostrar un detalle propio de cada tipo.
- **`Reserva`**: composición, tiene un `Cliente` y un `Tour`; calcula el total.
- **`Tour`**: tiene un `Guia`, que a su vez tiene un `Operador`.
- **`ServicioTuristico`** con **`RutaGastronomica`**, **`PaseoLacustre`** y **`ExcursionCultural`**: sobrescritura de `toString()` y `mostrarInformacion()`.
- **`DatoInvalidoException`**: excepción propia para datos inválidos (nombre vacío, RUT con formato inválido —número, guion y un dígito verificador—, cantidad de personas menor o igual a cero).
- **`LectorClientes`** y **`GestorDatos`**: clases utilitarias que leen los `.txt`.

## Cómo clonar y ejecutar

1. Clonar el repositorio:
   ```
   git clone https://github.com/joacomunozr/llanquihue-tour-app-EFT.git
   ```
2. Abrir la carpeta como proyecto en NetBeans (**File > Open Project**).
3. Ejecutar con **Run Project** (F6). La clase principal es `app.Main`.

También se puede compilar y ejecutar desde la terminal, parado en la carpeta del proyecto (las rutas `resources/...` son relativas a esa carpeta):

```
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out app.Main
```

Requiere JDK 21 o superior.

## Autor

Joaquín Muñoz
