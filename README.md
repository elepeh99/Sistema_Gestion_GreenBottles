# Sistema de Gestión de Producción - GreenBottles Manufacturing 

Este es una aplicación de escritorio desarrollada en Java para la gestión integral de órdenes de producción y control de calidad de una fábrica de botellas ecológicas.

## Características Principales

* **Sistema de Login y Seguridad:**
    * Roles diferenciados: **ADMIN** (Acceso total) y **OPERADOR** (Acceso restringido).
* **Gestión de Órdenes (CRUD):**
    * Crear, Editar, Eliminar y Cambiar Estado de órdenes.
    * Filtrado dinámico por Estado y Tipo.
* **Control de Calidad:**
    * Registro de inspecciones técnicas por lote.
    * Historial completo de controles por orden.
* **Dashboard Interactivo:**
    * Métricas en tiempo real (Pendientes vs Finalizadas).
    * Barra de progreso de producción global.

## Tecnologías Utilizadas

* **Lenguaje:** Java (JDK 21)
* **Interfaz Gráfica:** Java Swing (JFrame, JTabbedPane)
* **Arquitectura:** MVC (Modelo - Vista - Controlador)
* **IDE:** Apache NetBeans
* **Gestión de Dependencias:** Maven

## Instalación y Uso

1.  Clonar el repositorio.
2.  Abrir con NetBeans o cualquier IDE compatible con Maven.
3.  Ejecutar el archivo `Visual/Bienvenida.java`.
4.  **Credenciales de prueba:**
    * Admin: `admin` / `1234`
    * Operador: `operador` / `1234`

---
*Proyecto realizado para la asignatura de Programación Orientada a Objetos.*