# Sistema de Gestión y Simulación de Flota de Transporte de Carga Urbana

Proyecto Integrador (PICS) desarrollado en **Java (JDK 24)** aplicando los pilares de la **Programación Orientada a Objetos (POO)** —encapsulamiento, herencia y polimorfismo— para simular, validar y cotizar costos operativos en flotas urbanas mixtas en Bogotá D.C.

## Arquitectura y Clases

```text
src/
├── Vehiculo.java          # Superclase abstracta con atributos encapsulados y validaciones
├── CamionElectrico.java   # Subclase con tarifa base ($1.200/km + $50/kg) y 15% de descuento ecológico
├── MotocicletaCarga.java  # Subclase ágil ($800/km + $3.000 fijo) con restricción de carga de 150 kg
└── Main.java              # Módulo interactivo de simulación por consola con ciclo continuo y excepciones
```

## Reglas de Negocio y Polimorfismo

* **Camión Eléctrico (`CamionElectrico`):** `((distanciaKm * 1200) + (pesoCargoKg * 50)) * 0.85` (incentivo del 15 % por cero emisiones).
* **Motocicleta de Carga (`MotocicletaCarga`):** `(distanciaKm * 800) + 3000` (sujeto a validación de capacidad máxima de 150 kg).

## Ejecución

1. Clona el repositorio:
   ```bash
   git clone [https://github.com/Diegoss25/flota-carga-urbana-poo.git](https://github.com/Diegoss25/flota-carga-urbana-poo.git)
   ```
2. Abre la carpeta en **IntelliJ IDEA** con **JDK 24** y ejecuta `Main.java`.
3. Ingresa la distancia en kilómetros y el peso en kilogramos para obtener la ficha técnica y la cotización por vehículo.

## Autor

* **Diego Steban Sierra Muñoz** — Ingeniería de Desarrollo de Software (ETITC)