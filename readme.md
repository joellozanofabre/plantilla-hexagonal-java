

identity-validation/               <-- Carpeta raíz del proyecto (Padre)
│
├─ pom.xml                        <-- POM padre (packaging: pom)
│
├─ domain/                         <-- Módulo de dominio (entidades y lógica pura)
│   ├─ pom.xml
│   └─ src/main/java/
│       └─ com/saas/domain/
│
├─ application/                    <-- Módulo de casos de uso (servicios de aplicación)
│   ├─ pom.xml
│   └─ src/main/java/
│       └─ com/saas/application/
│
├─ infrastructure/                 <-- Módulo de implementación de repositorios y servicios externos
│   ├─ pom.xml
│   └─ src/main/java/
│       └─ com/saas/infrastructure/
│
└─ api/                            <-- Módulo REST / adaptadores de entrada
    ├─ pom.xml
    └─ src/main/java/
        └─ com/saas/api/
            └─ ApiApplication.java  <-- Clase principal Spring Boot



Flujo de dependencias (Hexagonal):

          +----------------+
          |      API       |  <-- Adaptadores de entrada (REST Controllers)
          +-------+--------+
                  |
                  v
          +-------+--------+
          |  Application   |  <-- Casos de uso, lógica de aplicación
          +-------+--------+
                  |
                  v
          +-------+--------+
          |    Domain      |  <-- Entidades, reglas de negocio puras
          +-------+--------+
                  ^
                  |
          +-------+--------+
          | Infrastructure |  <-- Implementación de repositorios, persistencia, clientes externos
          +----------------+


1
mvn archetype:generate -DgroupId=com.saas -DartifactId=identity-validation -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false

luego agregar en el pom.xml del padre
    <packaging>pom</packaging>

    <modules>
        <module>domain</module>
        <module>application</module>
        <module>infrastructure</module>
        <module>api</module>
    </modules>

En la misma carpeta raiz ejecutar lac reacion de los proyectos.

mvn archetype:generate -DgroupId=com.saas.domain -DartifactId=domain -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false
mvn archetype:generate -DgroupId=com.saas.application -DartifactId=application -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false
mvn archetype:generate -DgroupId=com.saas.infrastructure -DartifactId=infrastructure -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false
mvn archetype:generate -DgroupId=com.saas.api -DartifactId=api -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false





domain	        ✅ lombok (opcional, para modelos de dominio)	spring-boot-starter-test (o JUnit puro)
application	    ✅ lombok (para casos de uso)	spring-boot-starter-test
infrastructure	✅ spring-boot-starter-data-jpa
                ✅ postgresql
                ✅ spring-boot-starter-validation
                ✅ lombok	spring-boot-starter-test
api (o rest-api)✅ spring-boot-starter-web
                ✅ spring-boot-starter-validation
                ✅ spring-boot-starter-actuator
                ✅ spring-boot-devtools (opcional, solo en dev)
                ✅ lombok