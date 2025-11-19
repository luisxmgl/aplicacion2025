Alarma Ultrasónica

Aplicación Android conectada a un sistema Arduino con sensor ultrasónico.  
El sistema mide la distancia en tiempo real y activa un buzzer y un LED rojo cuando detecta objetos a menos de 15 cm.  
La aplicación muestra la distancia en una sola línea y añade el mensaje "Alarma sonando?" cuando la alarma está activa.  
Incluye gestión de usuarios con SQLite (registro, login, edición de contraseña y eliminación).


-Características principales
- Lectura de distancia mediante sensor ultrasónico HC-SR04.
- Activación automática de buzzer y LED cuando la distancia es menor a 15 cm.
- Visualización en la app Android de la distancia recibida desde Arduino.
- Mensaje dinámico "Alarma sonando?" cuando el buzzer está activo.
- Gestión de usuarios con SQLite:
  - Registro de nuevos usuarios.
  - Inicio de sesión.
  - Edición de contraseña.
  - Eliminación de usuarios.

  Requisitos de hardware
- Arduino UNO (o compatible).
- Sensor ultrasónico HC-SR04.
- Buzzer activo.
- LED rojo.
- Resistencias y cables de conexión.
- Protoboard para montaje.

-Requisitos de software
- Android Studio (versión 2022.1 o superior recomendada).
- Kotlin para la aplicación Android.
- Librería `usb-serial-for-android` para comunicación USB.
- SQLite integrado en Android para gestión de usuarios.


## Autores
Paulina Mabel, Sebastián Riquelme y Luis Inostroza

luis.inostroza1998@gmail.com

Proyecto desarrollado como entrega académica, con enfoque en modularidad, integración con hardware y buenas prácticas de desarrollo Android.
