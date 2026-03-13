# Spring DI Demo (Constructor & Setter Injection)

This small project demonstrates Spring Dependency Injection using XML and Java (annotation) configuration.

Build and run (requires Maven):

1) Compile

```bash
mvn -q compile
```

2) Run XML example

```bash
mvn -q exec:java -Dexec.mainClass="com.example.springdi.XMLMain"
```

3) Run Annotation (Java config) example

```bash
mvn -q exec:java -Dexec.mainClass="com.example.springdi.AnnotationMain"
```

Files added:
- [pom.xml](pom.xml)
- [src/main/java/com/example/springdi/Student.java](src/main/java/com/example/springdi/Student.java)
- [src/main/resources/applicationContext.xml](src/main/resources/applicationContext.xml)
- [src/main/java/com/example/springdi/XMLMain.java](src/main/java/com/example/springdi/XMLMain.java)
- [src/main/java/com/example/springdi/AnnotConfig.java](src/main/java/com/example/springdi/AnnotConfig.java)
- [src/main/java/com/example/springdi/AnnotationMain.java](src/main/java/com/example/springdi/AnnotationMain.java)
