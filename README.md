## Descripción
SmartTask es una aplicación de terminal sencilla diseñada para la administración de tareas, utiliza Java JDK 25.

## Cómo compilar
Para compilar las clases
```
git clone https://github.com/kanalla/EvModulo4-SmartTask.git

cd EvModulo4-SmartTask

mvn compile
```

Para generar un .jar con mvn
```
mvn package
```
## Cómo ejecutar
```
cd target/

java -jar smarttask.jar
```

## Estructura de clases
```
src/
└── main/
    └── java/
        └── com/
            └── smarttask/
                ├── Main.java
                ├── model/
                │   ├── Tarea.java
                │   ├── TareaNormal.java
                │   └── TareaUrgente.java
                └── service/
                    ├── Accionable.java
                    └── GestorTareas.java
```
## Enlace al repositorio
https://github.com/kanalla/EvModulo4-SmartTask.git
