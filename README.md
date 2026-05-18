# techplanner-recommendation-lib

Librería desarrollada en lenguaje C que genera recomendaciones de componentes de computador según el tipo de uso y el presupuesto.

## Tipos de uso soportados

- Gaming
- Oficina
- Diseño
- Servidores
- Presupuesto

## Archivos principales

- service.c / service.h
- validator.c / validator.h
- models.c / models.h
- main.c

## Compilación

gcc main.c service.c validator.c models.c -o recommendation-lib.exe

## Ejecución

./recommendation-lib.exe
# techplanner-recommendation-lib