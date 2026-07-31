# Recuperación de ArlightLuckyBlock 1.2.2

Este proyecto se recuperó comparando la fuente completa 1.2.1 con el JAR compilado 1.2.2.

La comparación binaria mostró únicamente estos cambios funcionales:

1. La versión pasó de 1.2.1 a 1.2.2.
2. `AnimatedAbilityItem` ahora procesa tanto clic derecho al aire como uso sobre bloques.
3. En servidor ejecuta `lucky use <visualId>` con el jugador como origen del comando.
4. La animación GeckoLib de uso se activa antes de ejecutar el comando.

Todas las demás clases y recursos del JAR 1.2.2 son idénticos a los compilados desde la fuente 1.2.1.
