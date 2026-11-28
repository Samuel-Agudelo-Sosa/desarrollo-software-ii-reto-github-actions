# Informe y guía de ejecución — Centro de control de misiones

## 1. Identificación de la entrega

- **Repositorio:** [desarrollo-software-ii-reto-github-actions](https://github.com/Samuel-Agudelo-Sosa/desarrollo-software-ii-reto-github-actions)
- **Rama:** `grupo9/mision`
- **Commit (HEAD):** `[Completar hash del commit]`
- **Integrantes:**
  - Samuel Agudelo Sosa — código: `202459419`
  - Juan Manuel Gómez Álvarez — código: `202459450`

---

## 2. Pasos de ejecución

Desde la raíz del proyecto (Java 21, Git y Docker):

### Pruebas y compilación
```bash
./gradlew clean test
./gradlew classes
```
Reporte JUnit en `build/reports/tests/test/index.html` (en Windows usar `gradlew.bat`).

### Consola
```bash
java -cp build/classes/java/main CentroControl Aurora 1000 400 600
java -cp build/classes/java/main CentroControl Aurora 1000 400 601
java -cp build/classes/java/main CentroControl Aurora 1000 -1
java -cp build/classes/java/main CentroControl --galeria
```

### Docker
```bash
docker build -t centro-misiones:1.0 .
docker run --rm centro-misiones:1.0 Aurora 1000 400 600
docker run --rm centro-misiones:1.0 Aurora 1000 400 601
```

---

## 3. Regla, pruebas, CI, Docker y API

- **Regla (`EvaluadorMision`):** exige misión no nula, `capacidadKg > 0` y pesos `>= 0` (lanza `IllegalArgumentException` si no); acumula en `long` para evitar desbordamiento con enteros grandes y evalúa `totalKg <= capacidadKg`.
- **Pruebas (`MisionTest`):** cubren capacidad exacta, carga inferior, carga superior, peso negativo, capacidad inválida, lista vacía y suma grande (`long`).
- **GitHub Actions (`.github/workflows/ci.yml`):** corre en `push` y `pull_request` con Java 21 y `./gradlew clean test`, subiendo el reporte con `if: always()` cuando exista.
- **Docker (`Dockerfile`):** multi-etapa con JDK 21 (`./gradlew clean test`) y JRE 21 (`ENTRYPOINT ["java", "-cp", "classes", "CentroControl"]`). Imagen = plantilla inmutable; contenedor = instancia en ejecución (`--rm` borra el contenedor al terminar); hay que reconstruir (`docker build`) tras cambiar código.
- **API NASA (`GaleriaNasa`):** consulta por `GET` a `https://images-api.nasa.gov/search?q=apollo&media_type=image&page_size=3` (`connectTimeout` 5s, `timeout` 8s, valida HTTP `200`). `GaleriaNasaTest` usa `HttpServer` local para aislar la prueba de red o fallos externos. La consulta real `--galeria` respondió con JSON (`total_hits: 5940`, ítems de Apollo).

---
