# MI PRIMER MODELO

## Required
- JDK 21
- JUnit
- Maven

## Dependencies
- Hamcrest
- JUnit 5

---

## Descripción del Ejercicio

Se requiere que modele el concepto de una persona.

Una persona **posee**:  

- nombre
- apellido
- número de documento de identidad
- año de nacimiento. 
- edad (en función de su año de nacimiento)

La clase debe tener un constructor que inicialice los valores de sus respectivos atributos. Ojo, el atributo edad se calculará mediante el uso de un método.

**PD**:  No es necesaria ninguna salida por terminal. No es una aplicación de consola.

### Requisitos

- Modelar la entidad con sus atributos
- Se debe realizar los tests pertinentes para alcanzar un coverage mínimo del 70%

### Entregable:

1. Enlace del repositorio de GitHub (enlace)
2. Diagrama de clase (enlace o captura de pantalla)
3. Captura de pantalla de la sección "Testing" de VSC donde se aprecia la cobertura de los tests.

## Estructura de proyecto

```
primer-modelo,
├─ .editorconfig,
├─ .git,
├─ .gitignore,
├─ pom.xml,
├─ README.md,
└─ src,
   ├─ main,
   │  └─ java,
   │     └─ ruben,
   │        └─ dev,
   │           ├─ App.java,
   │           └─ Persona.java,
   └─ test,
      └─ java,
         └─ ruben,
            └─ dev,
               ├─ AppTest.java,
               └─ PersonaTest.java,

```

## GIT

- `Git init` para inicializar Git en repositorio
- Generar repositorio en GitHub
- Generar las ramas pertinentes | `git checkout -b`
    - main: despliegue
    - dev: rama de unificación de trabajo
    - subramas: donde se van a trabajar los features

![Pasos iniciales](./assets/img/Git-paso-inicial.jpg)

- Enlazar repositorios: `git remote add origin` <HTTPS/SSH de proyecto>
- Subir las ramas pertinentes y ponerse manos a la obra. | `git push -u origin <nombre de rama>`(para la primera vez), luego `git push origin <nombre de rama>`

---

## Buenas prácticas

Dentro del desarrollo del ejercicio se intentará trabajar de forma rigurosa los commit atómicos, correcta formulación de commits mediante Conventional Commits, un buen uso de branches y una correcta estructuración y versionado del proyecto.

---

## Resolución de Ejercicio

Lo primero que hice fue analizar los requerimientos del ejercicio, y en base a aprender sobre el workflow SDD (Spec Driven Development) y TDD (Test Driven Development) primero me enfoqué en realizar los test, pensé en cual es la implementación mínima de código para que se ejecuten como green y seguir avanzando en el proceso refactorizando si es necesario para que todos los test sigan en verde.

Cree la clase Persona y le asigné unos atributos:

![Foto clase persona](assets/img/Clase-Persona.PNG)

**Repaso de metodología:**
- Red - Creas el test y falla porque la lógica aún no está implementada.
- Green - Creas la lógica pertinente, el test verifica la integridad de la misma.
- Blue - Refactorizas o mejoras el código para que todos los test sigan funcionando.

Realicé test unitarios que validasen una cosa, en este caso, un test por cada atributo de la clase Persona:
1. Nombre
2. Apellido
3. Documento de identidad
4. Fecha de nacimiento
5. Edad 

Trabajé de forma **atómica**, es decir, sabiendo lo que tenía que hacer fui creando y validando los test de uno en uno, no avanzando al siguiente hasta que estuviese correcto.

## Entregables

### Test Coverage

![Foto Test Coverage](assets/img/Test-Coverage.PNG)

### Diagrama de Clases

![Foto Diagrama Clases](assets/img/Diagrama-Clases.PNG)