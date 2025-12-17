







# Sistema Salmontt

## 📌 Descripción general del sistema

El **Sistema Salmontt** es un software desarrollado en Java que modela parte de los procesos administrativos básicos de la empresa.

Busca ser una solución inicial, flexible y escalable para futuras versiones del sistema.




---

## 🧩 Clases principales y funciones

### 🔹 `Persona` (clase abstracta)
Clase base que representa a una persona dentro del sistema.  
Contiene atributos comunes como nombre, apellido, RUT y dirección.

Subclases:
- `Empleado`
- `Cliente`

---

### 🔹 `Empleado`
Representa a un trabajador de la empresa.  
Incluye información adicional como cargo y sueldo.

---

### 🔹 `Cliente`
Representa a un cliente de la empresa.  
Hereda los atributos básicos de la clase `Persona`.

---

### 🔹 `Rut`
Clase de valor que encapsula el RUT chileno.  
Incluye validación de formato mediante expresiones regulares y manejo de excepciones personalizadas.

---

### 🔹 `Direccion`
Clase de valor que representa la dirección de una persona, incluyendo calle, número, ciudad y región.

---

### 🔹 `Producto`
Representa un producto comercializado por la empresa.  
Incluye código, nombre y precio.

---

### 🔹 `OrdenDeCompra`
Modela una orden de compra asociada a un cliente y una colección de productos.  
Calcula el total de la orden a partir de los productos agregados.

---

### 🔹 `Registrable` (interfaz)
Define un comportamiento común para las entidades registrables del sistema, obligando a implementar el método `mostrarDatos()`.

---

### 🔹 `GestorSistema`
Clase encargada de administrar una colección polimórfica de objetos `Registrable`.  
Permite agregar y mostrar registros del sistema.

---

### 🔹 `RutInvalidoException`
Excepción personalizada utilizada para validar el formato del RUT ingresado por el usuario.

---

## ▶️ Instrucciones para clonar y ejecutar el proyecto

### 🔸 Requisitos
- Java JDK 17 o superior
- IntelliJ IDEA (recomendado) u otro IDE compatible con Java

---

### 🔸 Clonar el repositorio

```bash
git clone https://github.com/usuario/sistema-salmontt.git











