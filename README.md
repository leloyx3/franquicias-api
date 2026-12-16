# Franquicias API

API REST para la administración de franquicias, sucursales y productos, con control de inventario y consulta del producto de mayor stock por sucursal.

**Autor:** Rubén Cabrera  
**Proyecto:** prueba técnica de desarrollo backend.

## Tecnologías

| Tecnología | Uso |
| --- | --- |
| Java 25 y Spring Boot 4.2.0 | Implementación de la API REST |
| Spring Web MVC | Endpoints HTTP |
| Spring Data MongoDB | Persistencia de datos |
| Jakarta Bean Validation | Validación de entradas |
| MongoDB Atlas | Base de datos en la nube |
| Maven / Maven Wrapper | Dependencias, compilación y pruebas |
| JUnit 5 y Mockito | Pruebas automatizadas |
| Docker | Empaquetado y ejecución de la aplicación |
| Render | Despliegue en la nube |
| Terraform | Infraestructura como código para Render y MongoDB Atlas |
| Postman | Colección de solicitudes y pruebas manuales |
| Git y GitHub | Control de versiones |

## Arquitectura

```mermaid
flowchart TD
    A[Cliente HTTP / Postman] --> B[API REST - Spring Boot]
    B --> C[Controller]
    C --> D[Service]
    D --> E[Repository]
    E --> F[(MongoDB Atlas)]
    G[GitHub] --> H[Render / Docker]
    I[Terraform] -. Configuración del servicio .-> H
    I -. Configuración de persistencia .-> F
    H --> B
```

La aplicación utiliza una arquitectura por capas: los controladores reciben las solicitudes HTTP, los servicios implementan las reglas de negocio y los repositorios gestionan la persistencia. Se utiliza programación funcional mediante Java Streams para operaciones sobre las colecciones, incluida la consulta de mayor stock.

```text
src/
├── main/
│   ├── java/com/ejemplo/franquicias/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── security/
│   │   ├── service/
│   │   └── FranquiciasApplication.java
│   └── resources/application.properties
└── test/java/com/ejemplo/franquicias/
postman/franquicias.postman_collection.json
terraform/
├── main.tf
├── variables.tf
├── outputs.tf
├── .terraform.lock.hcl
└── mongodb-atlas/
    ├── main.tf
    ├── variables.tf
    ├── cluster.tf
    ├── import.tf
    └── .terraform.lock.hcl
Dockerfile
pom.xml
```

## Modelo de datos

Una franquicia contiene sucursales y cada sucursal contiene productos. Los productos tienen nombre y stock. MongoDB almacena esta jerarquía mediante documentos con listas embebidas.

```json
{
  "id": "id-franquicia",
  "nombre": "Supermercado ABC",
  "sucursales": [
    {
      "id": "id-sucursal",
      "nombre": "Soledad",
      "productos": [
        { "id": "id-producto", "nombre": "Arroz", "stock": 120 }
      ]
    }
  ]
}
```

## Ejecución local

### Requisitos

- JDK 25.
- Git.
- Acceso a MongoDB Atlas o una instancia local de MongoDB.
- Docker Desktop (opcional, para ejecución con contenedores).

Maven Wrapper está incluido; no es obligatorio instalar Maven globalmente.

### 1. Clonar el repositorio

```powershell
git clone https://github.com/leloyx3/franquicias-api.git
cd franquicias-api
```

### 2. Configurar MongoDB

Para Atlas, crear o utilizar una base de datos propia, autorizar la IP desde la que se ejecuta la aplicación y configurar un usuario con permisos de lectura y escritura sobre esa base. La URI debe contener el nombre de la base de datos, por ejemplo `franquicias_db`:

```text
mongodb+srv://USUARIO:CONTRASENA@CLUSTER.mongodb.net/franquicias_db?retryWrites=true&w=majority
```

Los valores anteriores son marcadores de ejemplo. Codificar los caracteres reservados del usuario o contraseña según las reglas de URI. No compartir la URI real ni incorporarla al repositorio.

En PowerShell, configurar la URI en la sesión actual:

```powershell
$uri = Read-Host "URI de MongoDB" -AsSecureString
$env:MONGODB_URI = [System.Net.NetworkCredential]::new("", $uri).Password
```

Como alternativa para desarrollo local, si se dispone de Docker, se puede iniciar una base de datos de prueba independiente:

```powershell
docker run -d --name franquicias-mongo-local -p 127.0.0.1:27017:27017 -v franquicias-mongo-data:/data/db mongo:8
$env:MONGODB_URI = "mongodb://localhost:27017/franquicias_db"
```

Esta instancia sin autenticación es únicamente para desarrollo local; no debe exponerse a Internet.

### 3. Iniciar la aplicación

En Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

En Linux/macOS, con `MONGODB_URI` exportada en la terminal:

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

URL local: `http://localhost:8080`

Comprobar que la API responde y puede consultar la base de datos:

```powershell
Invoke-RestMethod http://localhost:8080/api/franquicias
```

Una base de datos nueva puede devolver una lista vacía (`[]`). La raíz `/` no tiene un endpoint de negocio y puede responder `404` aun cuando el servidor esté funcionando.

## Endpoints

Todas las rutas de negocio se encuentran bajo `/api/franquicias`. Sustituir los identificadores entre llaves por los valores devueltos al crear los recursos.

| Método | Ruta | Descripción | Éxito |
| --- | --- | --- | --- |
| POST | `/api/franquicias` | Crear franquicia | 201 |
| GET | `/api/franquicias` | Listar franquicias | 200 |
| POST | `/api/franquicias/{franquiciaId}/sucursales` | Agregar sucursal | 201 |
| POST | `/api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos` | Agregar producto | 201 |
| DELETE | `/api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}` | Eliminar producto | 204 |
| PATCH | `/api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}/stock` | Modificar stock | 200 |
| GET | `/api/franquicias/{franquiciaId}/mayor-stock` | Consultar mayor stock por sucursal | 200 |
| PATCH | `/api/franquicias/{franquiciaId}/nombre` | Actualizar nombre de franquicia | 200 |
| PATCH | `/api/franquicias/{franquiciaId}/sucursales/{sucursalId}/nombre` | Actualizar nombre de sucursal | 200 |
| PATCH | `/api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}/nombre` | Actualizar nombre de producto | 200 |

### Ejemplos de cuerpos JSON

Crear franquicia, crear sucursal o actualizar un nombre (según la ruta correspondiente):

```json
{ "nombre": "Supermercado ABC" }
```

Agregar producto:

```json
{ "nombre": "Arroz", "stock": 50 }
```

Modificar stock (establece el nuevo valor):

```json
{ "stock": 120 }
```

Ejemplo de respuesta de la consulta de mayor stock:

```json
[
  {
    "sucursalId": "id-sucursal",
    "sucursal": "Soledad Centro",
    "productoId": "id-producto",
    "producto": "Arroz Premium",
    "stock": 120
  }
]
```

### Validaciones y errores

| Código HTTP | Caso |
| --- | --- |
| 400 Bad Request | Nombre vacío, stock negativo o stock omitido al crear un producto |
| 401 Unauthorized | API Key ausente o incorrecta en el despliegue con perfil `cloud` |
| 404 Not Found | Recurso solicitado inexistente |
| 405 Method Not Allowed | Método HTTP no admitido para la ruta |

Las actualizaciones de nombre y stock se realizan mediante `PATCH`, no `PUT`.

## Pruebas automatizadas

```powershell
.\mvnw.cmd test
```

En Linux/macOS: `./mvnw test`.

Durante el desarrollo se registró una ejecución con **5 pruebas, 0 fallos, 0 errores y 0 omitidas**. Se incluyen pruebas de la capa de servicio y una prueba de carga del contexto de Spring Boot. La prueba de contexto utiliza una URI de MongoDB de prueba; no equivale a una prueba completa de integración contra Atlas.

## Colección Postman

Importar [postman/franquicias.postman_collection.json](postman/franquicias.postman_collection.json). Contiene 17 solicitudes organizadas en siete carpetas, con ejemplos de operaciones y casos negativos.

| Variable | Uso |
| --- | --- |
| `base_url` | URL de ejecución local |
| `cloud_base_url` | URL de Render |
| `franquicia_id` | ID de franquicia |
| `sucursal_soledad_id`, `sucursal_barranquilla_id` | IDs de sucursales de ejemplo |
| `producto_arroz_soledad_id`, `producto_arroz_barranquilla_id` | IDs de productos de ejemplo |
| `api_key` | Clave de acceso al despliegue; vacía en el archivo compartido |

Para una base nueva: crear una franquicia, copiar el ID devuelto, crear las sucursales y los productos, y actualizar las variables correspondientes. Ejecutar las solicitudes en el orden de sus dependencias. La colección incluye una eliminación y casos negativos; no está diseñada para ejecutar todas las solicitudes indiscriminadamente. Si un producto fue eliminado, volver a crearlo y actualizar su ID antes de repetir la eliminación.

## Docker

Con Docker en funcionamiento y la variable `MONGODB_URI` configurada:

```powershell
docker build -t franquicias-api:1.0 .
docker run --rm --name franquicias-api -p 127.0.0.1:8080:8080 -e MONGODB_URI franquicias-api:1.0
```

Si se utiliza MongoDB en un contenedor o en el equipo anfitrión, `localhost` dentro del contenedor de la API no se refiere al equipo anfitrión. En Docker Desktop, para acceder a la instancia local publicada en el puerto 27017, puede usarse `mongodb://host.docker.internal:27017/franquicias_db`, siempre que la instancia sea alcanzable desde el contenedor. Para Atlas, usar la URI de Atlas.

La API se verificó mediante Postman después de construir y ejecutar su imagen Docker. Detener cualquier instancia previa que utilice el puerto 8080 antes de iniciar otra.

## Despliegue en Render

URL del servicio configurado: `https://franquicias-api-ocij.onrender.com`

El servicio web utiliza Docker, la rama `main` y la región Ohio. Las variables se configuran en Render:

| Variable | Descripción |
| --- | --- |
| `MONGODB_URI` | URI de conexión a MongoDB con nombre de base de datos |
| `SPRING_PROFILES_ACTIVE` | `cloud` |
| `API_KEY` | Clave privada para autorizar las solicitudes |
| `PORT` | Puerto proporcionado por Render; en local se usa 8080 por defecto |

En Atlas se autorizan los rangos de IP saliente indicados por Render. No es necesario habilitar acceso desde cualquier IP.

Para consultar la API desplegada, configurar el encabezado `X-API-Key` con la clave suministrada por un canal privado. Ejemplo en PowerShell:

```powershell
$key = Read-Host "API Key de la aplicacion" -AsSecureString
$headers = @{ "X-API-Key" = [System.Net.NetworkCredential]::new("", $key).Password }
Invoke-RestMethod -Uri "https://franquicias-api-ocij.onrender.com/api/franquicias" -Headers $headers
```

El plan gratuito puede suspender el servicio durante períodos de inactividad, por lo que la primera solicitud puede tardar más de lo habitual. El acceso a la instancia desplegada requiere una clave vigente; alternativamente, se puede evaluar la API localmente con una base propia.

## Infraestructura como código (Terraform)

El directorio `terraform/` define el servicio web de Render ya existente mediante el proveedor `render-oss/render` versión 1.9.2. Se ha importado el servicio y se ha comprobado que `terraform plan` no propone cambios. La configuración incluye protección contra destrucción y excluye de la gestión de cambios las variables de entorno.

**Alcance:** Terraform gestiona la infraestructura existente del servicio web en Render y del clúster de persistencia en MongoDB Atlas. Ambas configuraciones se administran de manera independiente y fueron importadas y validadas sin cambios en la infraestructura remota. El aprovisionamiento desde cero no fue ejecutado.

Para validar la configuración sin acceso a la cuenta original:

```powershell
cd terraform
terraform init
terraform fmt -check
terraform validate
```

La importación y el plan sobre el servicio original requieren permisos autorizados, una clave administrativa de Render diferente de `API_KEY`, el Owner ID y el Service ID. Solo un operador autorizado debe ejecutar estos pasos. Si el recurso no está ya registrado en el estado local:

```powershell
$renderKey = Read-Host "Render API Key" -AsSecureString
$env:RENDER_API_KEY = [System.Net.NetworkCredential]::new("", $renderKey).Password
$env:TF_VAR_render_owner_id = Read-Host "Owner ID"
$serviceId = Read-Host "Service ID"
terraform import render_web_service.franquicias_api $serviceId
terraform plan
```

Si ya está importado, omitir `terraform import`. Durante la validación se obtuvo `No changes. Your infrastructure matches the configuration.` No se requiere ejecutar `terraform apply` ni `terraform destroy`. Los archivos de estado pueden contener secretos y no deben compartirse ni subirse a Git.

### Infraestructura de persistencia con Terraform

La infraestructura de MongoDB Atlas también se encuentra definida mediante Terraform, utilizando el proveedor oficial `mongodb/mongodbatlas`.

La configuración está ubicada en `terraform/mongodb-atlas/` y se administra de manera independiente de la infraestructura de Render.

**Características del clúster:**

- Nombre: EPAM.
- Plan: M0 (gratuito).
- Proveedor de nube: AWS.
- Región: US_EAST_1.
- Motor: MongoDB 8.0.
- Arquitectura: Replica Set.
- Protección contra eliminación accidental mediante `prevent_destroy`.

**Variables de entorno requeridas:**

- `MONGODB_ATLAS_PUBLIC_KEY`
- `MONGODB_ATLAS_PRIVATE_KEY`
- `TF_VAR_atlas_project_id`

**Comandos de inicialización y validación:**

```bash
cd terraform/mongodb-atlas
terraform init
terraform validate
```

Para importar el clúster existente desde PowerShell:

```powershell
terraform import mongodbatlas_advanced_cluster.epam "$($env:TF_VAR_atlas_project_id)/EPAM"
```

Para verificar la sincronización de la infraestructura:

```bash
terraform plan
```

La importación y validación del clúster existente se realizaron exitosamente, obteniendo el siguiente resultado:

```text
No changes. Your infrastructure matches the configuration.
```

La infraestructura existente fue importada sin realizar modificaciones ni generar recursos adicionales. El aprovisionamiento desde cero no fue ejecutado.

Las credenciales y los archivos de estado de Terraform se mantienen fuera del repositorio por razones de seguridad.

## Seguridad

- Las credenciales se inyectan mediante variables de entorno, no en el código fuente.
- El perfil `cloud` utiliza un filtro de API Key para controlar las solicitudes a la API desplegada.
- Se excluyen de Git los estados de Terraform, archivos locales de configuración sensible y variables privadas de Postman.
- No se deben publicar contraseñas, claves administrativas ni valores de `api_key` en el repositorio o en capturas de pantalla.

## Cobertura de la prueba técnica

Se implementaron los ocho criterios de aceptación: Spring Boot, creación de franquicias, sucursales y productos, eliminación de productos, modificación de stock, consulta de mayor stock por sucursal y persistencia en la nube.

Como puntos adicionales se implementaron Docker, programación funcional, actualización de nombres de franquicias, sucursales y productos, despliegue en la nube e infraestructura como código mediante Terraform para Render y MongoDB Atlas. Ambas infraestructuras existentes fueron importadas y validadas exitosamente, obteniendo planes sin cambios. El aprovisionamiento desde cero no fue probado.
