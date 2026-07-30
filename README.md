# Loops - Tabla de Multiplicar

🔗 [Repositorio en GitHub](https://github.com/lcortes89/loops-multiplication-table)

Clase en JavaScript que genera la tabla de multiplicar de cualquier número entero, con 100% de cobertura de tests.

![Node.js](https://img.shields.io/badge/Node.js-18%2B-339933?logo=node.js&logoColor=white)
![Vitest](https://img.shields.io/badge/tested%20with-Vitest-6E9F18?logo=vitest&logoColor=white)
![Coverage](https://img.shields.io/badge/coverage-100%25-brightgreen)
![License](https://img.shields.io/badge/license-ISC-blue)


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

Ejercicio de programación orientada a objetos: dado un número entero `n`, la clase `MultiplicationTable` calcula y expone su tabla de multiplicar (del 1 al 10), tanto como array de datos (`generate()`) como impresa en consola (`print()`). Incluye validación de entrada y una suite de tests unitarios con cobertura completa.

<p align="center">

<a href="#indice">↑ Índice</a> •
<a href="#demo">Demo →</a>

</p>

<a id="demo"></a>

## Demo

```
$ node index.js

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
<a href="#caracteristicas">Caracteristicas →</a>

</p>

<a id="caracteristicas"></a>

## Características

- Genera la tabla de multiplicar de cualquier número entero (positivo, negativo o cero).
- Valida la entrada y lanza un error descriptivo si no es un número entero.
- Expone el resultado como array de strings (`generate()`) o impreso en consola (`print()`).
- Tests unitarios con casos límite (negativos, cero, entradas inválidas).

<p align="center">

<a href="#demo">← Demo</a> •
<a href="#indice">↑ Índice</a> •
<a href="#tecnologias">Tecnologías →</a>

</p>


<a id="tecnologias"></a>

## Tecnologías

![JavaScript](https://img.shields.io/badge/JavaScript-ES%20Modules-F7DF1E?logo=javascript&logoColor=black)
![Vitest](https://img.shields.io/badge/Vitest-testing-6E9F18?logo=vitest&logoColor=white)

<p align="center">

<a href="#caracteristicas">← Características</a> •
<a href="#indice">↑ Índice</a> •
<a href="#instalación">Intalación →</a>

</p>


<a id="instalacion"></a>

## Instalación

```bash
git clone https://github.com/lcortes89/loops-multiplication-table.git
cd loops-multiplication-table
npm install
```

<p align="center">

<a href="#tecnologia">← Tecnologías</a> •
<a href="#indice">↑ Índice</a> •
<a href="#uso">Uso →</a>

</p>

<a id="uso"></a>

## Uso

```bash
node index.js
```

O importando la clase directamente en el código:

```js
import { MultiplicationTable } from './src/MultiplicationTable.js'

const table = new MultiplicationTable(7)

table.print()
table.generate()
```

<p align="center">

<a href="#instalacion">← Instalación</a> •
<a href="#indice">↑ Índice</a> •
<a href="#testing y cobertura">Testing y cobertura →</a>

</p>

<a id="testing"></a>

## Testing y cobertura

```bash
npm test             
npm run test:coverage 
```

**Cobertura actual: 100%** en statements, branches, funciones y líneas.

![Coverage](./src/images/coverage.png)
![Coverage](./src/images/coverage1.png)

<a href="#instalacion">← Uso</a> •
<a href="#indice">↑ Índice</a> •
<a href="#Estructura del proyecto">Estructura del proyecto →</a>


<a id="estructura"></a>

## Estructura del proyecto

```
loops-multiplication-table/
├── __tests__/
│   └── MultiplicationTable.spec.js   # Pruebas unitarias (Vitest)
├── src/
│   ├── MultiplicationTable.js        # Clase principal
│   └── images/
│       └── coverage.png              # Captura del reporte de coverage
├── index.js                          # Ejemplo de uso
├── vitest.config.js                  # Configuración de Vitest + coverage
└── package.json
```

<p align="center">

<a href="#scripts">← Testing y cobertura</a> •
<a href="#indice">↑ Índice</a> •
<a href="#autora">Autora →</a>

</p>


<a id="autora"></a>

## Autora

**[Luisa María Cortés](https://github.com/lcortes89)**

<p align="center">

<a href="#estructura del proyecto">← Estructura del proyecto</a> •
<a href="#indice">↑ Índice</a> •

</p>


