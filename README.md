## Compilacion
1. Compilar el proyecto:
```bash
mvn clean compile
```
### Ejecutar el main

```bash
mvn exec:java -Dexec.mainClass="com.buo.queue.PhoneQueueApplication"
```

### Ejecutar las pruebas

```bash
mvn test
```

### Generar el archivo JAR

```bash
mvn clean package
```

Ejecutar el JAR generado:
```bash
java -jar target/phone-queue-processor-1.0-SNAPSHOT.jar
```