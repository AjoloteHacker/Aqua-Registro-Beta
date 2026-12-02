fun main() {
    println("==================================================")
    println("  BIENVENIDO A AQUA-REGISTRO (MVP - Smiling Friends)")
    println("==================================================")

    // Simulación de flujo interactivo de la App
    var sesionIniciada = false

    while (!sesionIniciada) {
        println("\n--- [ PANTALLA: LOGIN / AUTENTICACIÓN ] ---")
        print("Ingrese RUT del Prevencionista: ")
        val rut = readlnOrNull()
        print("Ingrese Contraseña: ")
        val pass = readlnOrNull()

        if (!rut.isNullOrBlank() && !pass.isNullOrBlank()) {
            sesionIniciada = true
            println("\n[Éxito] ¡Credenciales validadas! Acceso concedido.")
        } else {
            println("[Error] Debe ingresar datos válidos.")
        }
    }

    // Menú Principal (Dashboard)
    var salir = false
    while (!salir) {
        println("\n==================================================")
        println("       DASHBOARD PRINCIPAL - FAENAS AQUACHILE")
        println("==================================================")
        println("1. Registrar Buzo")
        println("2. Verificar Equipos de Buceo")
        println("3. Realizar Encuesta de Salud Pre-Buceo")
        println("4. Registrar Trabajo / Inmersión")
        println("5. Salir de la aplicación")
        print("\nSeleccione una opción (1-5): ")

        when (readlnOrNull()) {
            "1" -> {
                println("\n--- [ PANTALLA: REGISTRO DE BUZO ] ---")
                print("Ingrese Nombre Completo del Buzo: ")
                val nombre = readlnOrNull()
                print("Ingrese Empresa Contratista: ")
                val empresa = readlnOrNull()
                println("¡Ficha guardada con éxito para el buzo: $nombre de la empresa $empresa!")
            }
            "2" -> {
                println("\n--- [ PANTALLA: REGISTRO DE EQUIPOS ] ---")
                print("¿El tanque de oxígeno cuenta con presión óptima? (s/n): ")
                val tanque = readlnOrNull()
                print("¿El regulador está operativo? (s/n): ")
                val regulador = readlnOrNull()
                if (tanque == "s" && regulador == "s") {
                    println("[ESTADO: EQUIPO APROBADO] Listo para faena.")
                } else {
                    println("[ESTADO: ALERTA] El equipo presenta fallas. No autorizado.")
                }
            }
            "3" -> {
                println("\n--- [ PANTALLA: ENCUESTA DE SALUD PRE-BUCEO ] ---")
                print("¿El buzo reporta buen descanso y salud física óptima? (s/n): ")
                val salud = readlnOrNull()
                if (salud == "s") {
                    println("[APTO] El buzo cumple con los parámetros médicos.")
                } else {
                    println("[NO APTO] El buzo queda bloqueado para la inmersión.")
                }
            }
            "4" -> {
                println("\n--- [ PANTALLA: REGISTRO DE TRABAJO ] ---")
                println("Asociando buzo validado, equipos y encuesta de salud...")
                println("¡Faena e inmersión registrada formalmente en la bitácora digital!")
            }
            "5" -> {
                println("\nCerrando sesión de Aqua-Registro. ¡Hasta luego!")
                salir = true
            }
            else -> println("Opción no válida, intente nuevamente.")
        }
    }
}