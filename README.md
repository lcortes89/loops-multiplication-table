# Loops - Tabla de Multiplicar

🔗 [Repositorio en GitHub](https://github.com/lcortes89/loops-multiplication-table)

Clase en Java que genera la tabla de multiplicar de cualquier número entero, con tests unitarios y cobertura verificada con JaCoCo.

![Java](https://img.shields.io/badge/Java-11-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white)
![JUnit5](https://img.shields.io/badge/tested%20with-JUnit%205-25A162?logo=junit5&logoColor=white)
![JaCoCo](https://img.shields.io/badge/coverage-JaCoCo-D2232A)

<a id="indice"></a>

# 📑 Índice

- [📖 Descripción](#descripcion)
- [🚀 Demo](#demo)
- [✨ Características](#caracteristicas)
- [🛠 Tecnologías](#tecnologias)
- [⚙ Instalación](#instalacion)
- [▶ Uso](#uso)
- [🧪 Testing y cobertura](#testing)
- [📂 Estructura del proyecto](#estructura)
- [👩‍💻 Autora](#autora)

<a id="descripcion"></a>

## Descripción

Ejercicio de programación orientada a objetos: dado un número entero n, la clase MultiplicationTable calcula y expone su tabla de multiplicar (del 1 al 10), tanto como lista de datos (generate()) como impresa en consola (print()).

<p align="center">

<a href="#indice">↑ Índice</a> •
<a href="#demo">Demo →</a>

</p>

<a id="demo"></a>

## Demo

```
$ java -cp target/classes com.loops.App

5 x 1 = 5
5 x 2 = 10
5 x 3 = 15
5 x 4 = 20
5 x 5 = 25
5 x 6 = 30
5 x 7 = 35
5 x 8 = 40
5 x 9 = 45
5 x 10 = 50
```

<p align="center">

<a href="#descripcion">← Descripción</a> •
<a href="#indice">↑ Índice</a> •
<a href="#caracteristicas">Características →</a>

</p>

<a id="caracteristicas"></a>

## Características

- Genera la tabla de multiplicar de cualquier número entero (positivo, negativo o cero).
- Expone el resultado como List<String> (generate()) o impreso en consola (print()).
- Permite seleccionar filas específicas en vez de la tabla completa (generate(int...)).
- Suite de tests unitarios con JUnit 5, incluyendo casos límite (negativos, cero).
- Cobertura medida y verificada automáticamente con JaCoCo (mínimo 70% configurado en el build).

<p align="center">

<a href="#demo">← Demo</a> •
<a href="#indice">↑ Índice</a> •
<a href="#tecnologias">Tecnologías →</a>

</p>

<a id="tecnologias"></a>

## Tecnologías

![Java](https://img.shields.io/badge/Java-11-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white)
![JUnit5](https://img.shields.io/badge/tested%20with-JUnit%205-25A162?logo=junit5&logoColor=white)
![JaCoCo](https://img.shields.io/badge/coverage-JaCoCo-D2232A)

<p align="center">

<a href="#caracteristicas">← Características</a> •
<a href="#indice">↑ Índice</a> •
<a href="#instalacion">Instalación →</a>

</p>

<a id="instalacion"></a>

## Instalación

```bash
git clone https://github.com/lcortes89/loops-multiplication-table.git
cd loops-multiplication-table
```

<p align="center">

<a href="#tecnologias">← Tecnologías</a> •
<a href="#indice">↑ Índice</a> •
<a href="#uso">Uso →</a>

</p>

<a id="uso"></a>

## Uso

Compilar y ejecutar la clase directamente:
```bash
mvn compile
java -cp target/classes com.loops.App
```

O usar la clase en tu propio código:

```java
MultiplicationTable table = new MultiplicationTable(7);

table.print();          // Imprime las 10 líneas en consola
table.generate();       // Devuelve una List<String> con las 10 líneas
table.generate(1, 3, 10); // Devuelve solo las filas seleccionadas
```

<p align="center">

<a href="#instalacion">← Instalación</a> •
<a href="#indice">↑ Índice</a> •
<a href="#testing">Testing y cobertura →</a>

</p>

<a id="testing"></a>

## Testing y cobertura

```bash
mvn test
```

Los tests corren y generan el reporte de cobertura en `target/site/jacoco/index.html`. El build está configurado (jacoco-maven-plugin) para fallar automáticamente si la cobertura de líneas cae por debajo del 70%.

![Coverage](./src/images/coverage.png)
<<<<<<< HEAD
![Coverage](./src/images/coverage_jacoco.png)
=======
![Coverage](./src/images/coverage1.png)
>>>>>>> 174bb22b50f44011e1b2efc9ed7df1ec3169938c

<p align="center">

<a href="#uso">← Uso</a> •
<a href="#indice">↑ Índice</a> •
<a href="#estructura">Estructura del proyecto →</a>

</p>

<a id="estructura"></a>

## Estructura del proyecto

```
loops-multiplication-table/
├── src/
│   ├── main/java/com/loops/
│   │   ├── MultiplicationTable.java   # Clase principal
│   │   └── App.java                   # Clase de demostración (main)
│   ├── test/java/com/loops/
│   │   └── MultiplicationTableTest.java # Pruebas unitarias (JUnit 5)
│   └── images/
│       └── coverage.png               # Captura del reporte de coverage
├── pom.xml                            # Configuración de Maven, JUnit y JaCoCo
└── README.md
```

<p align="center">

<a href="#testing">← Testing y cobertura</a> •
<a href="#indice">↑ Índice</a> •
<a href="#autora">Autora →</a>

</p>

<a id="autora"></a>

## Autora

**[Luisa María Cortés](https://github.com/lcortes89)**

<p align="center">

<a href="#estructura">← Estructura del proyecto</a> •
<a href="#indice">↑ Índice</a>

</p>