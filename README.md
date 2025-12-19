# Dragon Ball API - Spring Boot

## 📖 Descripción
Aplicación de consola en Spring Boot que consume la [Dragon Ball API](https://dragonball-api.com) para obtener información de personajes del universo Dragon Ball.

## 📁 Estructura del Proyecto

```
src/main/java/com/aluracursos/DragonBallApi_Spring/
├── DragonBallApiSpringApplication.java  # Clase principal
├── model/
│   ├── Datos.java
│   ├── DatosPersonajes.java             # Record con datos del personaje
│   └── DatosRespuesta.java              # Record para respuesta paginada
├── principal/
│   └── Principal.java                   # Lógica principal del menú
└── service/
    ├── ApiConsume.java                  # Consumo de la API REST
    ├── ConvierteDatos.java              # Deserialización JSON
    └── IConvierteDatos.java             # Interfaz del conversor
```

## ⚡ Funcionalidades

### 1. Obtención de Personajes
- Consulta la API iterando por ID desde 1 hasta que no encuentre más personajes
- Detecta el error `"Character ID not found"` para detener la búsqueda
- Almacena todos los personajes en memoria para su posterior análisis

### 2. Top 5 Personajes por KI
- Ordena los personajes por nivel de KI de mayor a menor
- Convierte valores de KI como `"8 Billion"`, `"65.600.000"` a números comparables
- Soporta sufijos: **Billion**, **Million**, **Trillion**

### 3. Búsqueda por Raza
- Permite filtrar personajes por raza ingresada por el usuario
- Razas disponibles: 
  - `Human`
  - `Saiyan`
  - `Namekian`
  - `Majin`
  - `Frieza Race`
  - `Android`
  - `Jiren Race`
  - `God`
  - `Angel`
  - `Evil`
  - `Nucleico`
  - `Unknown`

### 4. Estadísticas de KI
- **Máximo**: Mayor nivel de KI entre todos los personajes
- **Mínimo**: Menor nivel de KI entre todos los personajes
- **Promedio**: Promedio de todos los niveles de KI

## 🚀 Ejecución

### Requisitos
- Java 17 o superior
- Maven 3.6+

### Comandos

```bash
# Compilar el proyecto
mvn clean install

# Ejecutar la aplicación
mvn spring-boot:run
```

## 🌐 API Utilizada

| Endpoint | Descripción |
|----------|-------------|
| `GET /api/characters/{id}` | Obtiene un personaje por ID |
| `GET /api/characters?race={raza}` | Filtra personajes por raza |
| `GET /api/characters?page={n}&limit={n}` | Obtiene personajes paginados |

### Ejemplo de respuesta JSON

```json
{
  "id": 1,
  "name": "Goku",
  "ki": "60.000.000",
  "maxKi": "90 Septillion",
  "race": "Saiyan",
  "gender": "Male",
  "description": "El protagonista de la serie...",
  "image": "https://dragonball-api.com/characters/goku_normal.webp",
  "affiliation": "Z Fighter"
}
```

## 💻 Ejemplo de Salida

```
Total de personajes obtenidos: 58

DatosPersonajes[id=1, nombre=Goku, ki=60.000.000, ...]
DatosPersonajes[id=2, nombre=Vegeta, ki=54.000.000, ...]
...

Top 5 personajes con mayor nivel de KI:
Goku - KI: 60.000.000
Vegeta - KI: 54.000.000
Gohan - KI: 45.000.000
...

Ingresa una raza para buscar personajes (Human, Saiyan, Name, etc.): 
Saiyan

Personajes de la raza Saiyan:
Goku - Raza: Saiyan
Vegeta - Raza: Saiyan
Gohan - Raza: Saiyan
...

Mayor nivel de KI: 6.0E10
Menor nivel de KI: 0.0
Promedio de nivel de KI: 1.5E9
Datos estadisticos del nivel de KI: DoubleSummaryStatistics{count=58, sum=...}
```

## 🛠️ Tecnologías

- **Java 17+**
- **Spring Boot 3.x**
- **Maven**
- **Jackson** (deserialización JSON)
- **HttpClient** (consumo de API REST)

## 📦 Dependencias principales

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter</artifactId>
    </dependency>
    <dependency>
        <groupId>com.fasterxml.jackson.core</groupId>
        <artifactId>jackson-databind</artifactId>
    </dependency>
</dependencies>
```

## 👨‍💻 Autor

Desarrollado como proyecto del curso de Alura Latam.

## 📄 Licencia

Este proyecto está bajo la Licencia MIT.

