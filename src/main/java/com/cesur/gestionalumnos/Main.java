package com.cesur.gestionalumnos;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

import com.cesur.gestionalumnos.model.Alumno;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;
import com.cesur.gestionalumnos.repository.AlumnoRepository;
import com.cesur.gestionalumnos.service.AlumnoService;

/**
 * Gestiona el menú, solicita datos mediante Scanner, muestra los resultados y manejar errores
 */
public class Main {

    public static void main(String[] args) {

        // Inicialización de los repositorios TXT y JSON y del servicio de negocio.

        Path ruta = Path.of("datos", "alumnos.txt");
        AlumnoRepository repository = new AlumnoRepository(ruta);
        AlumnoJsonRepository jsonRepository = new AlumnoJsonRepository();
        AlumnoService service = new AlumnoService(repository, jsonRepository);
        System.out.println("Archivo de alumnos: " + ruta.toAbsolutePath().normalize());

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                generarMenu();
                if (!sc.hasNextLine()) {
                    System.out.println("No hay más entrada disponible.");
                    break;
                }

                int opcion;
                try {
                    opcion = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Ingresa una opción numérica válida.");
                    continue;
                }

                try {
                    switch (opcion) {

                    case 1: {
                        System.out.println("Iniciemos el registro del alumno: \n");
                        System.out.println("Ingrese el nombre:");
                        if (!sc.hasNextLine()) {
                            System.out.println("No hay más entrada disponible.");
                            return;
                        }
                        String nombre = sc.nextLine();

                        int edad;
                        while (true) {
                            System.out.println("Ingrese la edad:");
                            if (!sc.hasNextLine()) {
                                System.out.println("No hay más entrada disponible.");
                                return;
                            }
                            try {
                                edad = Integer.parseInt(sc.nextLine().trim());
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("La edad debe ser un número entero.");
                            }
                        }

                        System.out.println("Ingrese el ciclo:");
                        if (!sc.hasNextLine()) {
                            System.out.println("No hay más entrada disponible.");
                            return;
                        }
                        String ciclo = sc.nextLine();

                        service.registrarAlumno(nombre, edad, ciclo);
                        System.out.println("Registro exitoso..");
                        System.out.println("Nombre: " + nombre + "\n" +
                                "Edad: " + edad + "\n" +
                                        "Ciclo: " + ciclo + ".\n");
                    break;
                    }

                    case 2: {
                        System.out.println("Iniciemos Mostrar los alumnos: \n");

                        ArrayList<Alumno> alumnos = service.listarAlumnos();
                        if (alumnos.isEmpty()) {
                            System.out.println("Aún no existen alumnos registrados. \n");
                        } else {
                            System.out.println("===== ALUMNOS REGISTRADOS =====");
                            
                            for (Alumno alumno : alumnos) {
                                System.out.println(alumno);
                            }
                            System.out.println();
                        }
                    break;
                    }

                    case 3:
                        eliminarAlumno(sc, service);
                        break;

                    case 4: {
                        
                        System.out.println("Iniciemos la exportación de alumnos a JSON, ingrese la ruta del archivo JSON: (ejmp: datos/exportacion.json) \n");
                        String rutaJsonStr = sc.nextLine();
                        Path rutaJson = Path.of(rutaJsonStr);
                        service.exportarAlumnosAJson(rutaJson);
                        System.out.println("Exportación exitosa a: " + rutaJson.toAbsolutePath().normalize());
                        break;
                    }

                    case 5: {
                        generarMenuJson();
                        if (!sc.hasNextLine()) {
                            System.out.println("No hay más entrada disponible.");
                            return;
                        }
                        switch (sc.nextLine().trim()) {
                            case "1": {
                                
                                System.out.println("Iniciemos la importación de alumnos desde JSON, ingrese la ruta del archivo JSON: (ejmp: datos/importacion.json) \n");
                                String rutaJsonStr = sc.nextLine();
                                Path rutaJson = Path.of(rutaJsonStr);
                                service.importarAlumnos(rutaJson);
                                System.out.println("Importación exitosa desde: " + rutaJson.toAbsolutePath().normalize());
                                break;
                            }
                            case "2": {
                                System.out.println("Iniciemos la importación y reemplazo de alumnos desde JSON, ingrese la ruta del archivo JSON: (ejmp: datos/importacion.json) \n");
                                String rutaJsonStr = sc.nextLine();
                                Path rutaJson = Path.of(rutaJsonStr);
                                System.out.println("ATENCION: se reemplazarán todos los alumnos existentes.");
                                System.out.print("¿Deseas continuar? (S/N): ");
                                String confirmacion = sc.nextLine().trim();
                                if (confirmacion.equalsIgnoreCase("S")) {
                                    service.importarYReemplazarAlumnos(rutaJson);
                                    System.out.println("Importación y reemplazo exitoso desde: " + rutaJson.toAbsolutePath().normalize());
                                } else {
                                    System.out.println("Operación cancelada.");
                                }
                                break;
                            }
                            case "3": {
                                System.out.println("Operación cancelada.");
                                break;
                            }
                            default: {
                                System.out.println("Opción no válida. Operación cancelada.");
                                break;
                            }
                        
                        }
                        break;
                    }
                    case 6: {
                        System.out.println("Introduce el ciclo formativo:");
                        if (!sc.hasNextLine()) {
                            System.out.println("No hay más entrada disponible.");
                            return;
                        }
                        String ciclo = sc.nextLine();
                        ArrayList<Alumno> encontrados = service.buscarPorCiclo(ciclo);
                        if (encontrados.isEmpty()) {
                            System.out.println("No se encontraron alumnos de ese ciclo.");
                        } else {
                            System.out.println("Alumnos encontrados:");
                            for (Alumno alumno : encontrados) {
                                System.out.println(alumno);
                            }
                        }
                        break;
                    }
                    case 7: {
                        System.out.println("Introduce el nombre del alumno que deseas modificar:");
                        if (!sc.hasNextLine()) {
                            System.out.println("No hay más entrada disponible.");
                            return;
                        }
                        String nombre = sc.nextLine();
                        System.out.println("Introduce el nuevo nombre:");
                        if (!sc.hasNextLine()) {
                            System.out.println("No hay más entrada disponible.");
                            return;
                        }
                        String nuevoNombre = sc.nextLine();

                        int edad;
                        while (true) {
                            System.out.println("Introduce la nueva edad:");
                            if (!sc.hasNextLine()) {
                                System.out.println("No hay más entrada disponible.");
                                return;
                            }
                            try {
                                edad = Integer.parseInt(sc.nextLine().trim());
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("La edad debe ser un número entero.");
                            }
                        }

                        System.out.println("Introduce el nuevo ciclo:");
                        if (!sc.hasNextLine()) {
                            System.out.println("No hay más entrada disponible.");
                            return;
                        }
                        String ciclo = sc.nextLine();

                        if (service.modificarPorNombre(nombre, nuevoNombre, edad, ciclo)) {
                            System.out.println("Alumno modificado correctamente.");
                        } else {
                            System.out.println("No se encontró ningún alumno con ese nombre.");
                        }
                        break;
                    }
                    case 8: {
                        System.out.println("Introduce el ciclo formativo que deseas exportar:");
                        if (!sc.hasNextLine()) {
                            System.out.println("No hay más entrada disponible.");
                            return;
                        }
                        String ciclo = sc.nextLine();
                        System.out.println("Introduce la ruta del archivo JSON:");
                        if (!sc.hasNextLine()) {
                            System.out.println("No hay más entrada disponible.");
                            return;
                        }
                        Path rutaJson = Path.of(sc.nextLine());
                        if (service.exportarAlumnosPorCiclo(ciclo, rutaJson)) {
                            System.out.println("Alumnos exportados correctamente.");
                        } else {
                            System.out.println("No existen alumnos de ese ciclo; no se ha generado el archivo.");
                        }
                        break;
                    }
                    case 9: {
                        var estadisticas = service.obtenerEstadisticas();
                        if (estadisticas.isEmpty()) {
                            System.out.println("No hay alumnos registrados para mostrar estadísticas.");
                        } else {
                            AlumnoService.Estadisticas datos = estadisticas.get();
                            System.out.println("===== ESTADISTICAS =====");
                            System.out.println();
                            System.out.println("Total de alumnos: " + datos.total());
                            System.out.printf("Edad media: %.1f años%n", datos.edadMedia());
                            System.out.println();
                            System.out.println("Alumno de mayor edad:");
                            System.out.println(datos.mayor());
                            System.out.println();
                            System.out.println("Alumno de menor edad:");
                            System.out.println(datos.menor());
                        }
                        break;
                    }
                    case 10:{
                        buscarAlumno(sc, service);
                        break;
                    }

                    case 0: {
                        System.out.println("Gracias por usar el gestor de alumnos...");
                        return;
                    }

                    default: System.out.println("Ingresa una opción valida.");
                    break;
                    }
                } catch (IOException e) {
                    System.err.println("Error de entrada/salida: " + e.getMessage());
                    System.out.println("La operación no se pudo completar. Puede continuar utilizando el menú.");
                }
            }
        }
    }

    public static void generarMenu () {
        System.out.println("====== GESTION DE ALUMNOS =====");
        System.out.println("1. Registrar alumno.");
        System.out.println("2. Mostrar alumnos");
        System.out.println("3. Eliminar alumno por nombre");
        System.out.println("4. Exportar alumnos a JSON");
        System.out.println("5. Importar alumnos desde JSON");
        System.out.println("6. Buscar alumnos por ciclo formativo");
        System.out.println("7. Modificar alumno por nombre");
        System.out.println("8. Exportar alumnos por ciclo a JSON");
        System.out.println("9. Mostrar estadísticas");
        System.out.println("10. Buscar alumnos por nombre");
        System.out.println("0. Salir");
        
    }


    private static void buscarAlumno(Scanner sc, AlumnoService service) throws IOException {
        System.out.println("Indique el nombre del alumno a buscar:");
        if (!sc.hasNextLine()){
            System.out.println("No hay más entrada disponible.");
            return;
        }
        String nombre = sc.nextLine();

        ArrayList<Alumno> alumnos = service.buscarPorNombre(nombre);
        if (alumnos.isEmpty()) {
            System.out.println("No se encontró ningún alumno con ese nombre.");
        } else {
            System.out.println("===== ALUMNOS ENCONTRADOS =====");
            for (Alumno alumno : alumnos) {
                System.out.println(alumno);
            }
            System.out.println();
        }
    }

    private static void eliminarAlumno(Scanner sc, AlumnoService service) throws IOException {

        System.out.println("Indique el nombre del alumno a buscar:");
        
        String nombre = sc.nextLine();
        try {
            boolean eliminado = service.eliminarAlumno(nombre);
            if (eliminado) {
                System.out.println("El alumno ha sido eliminado correctamente.");
            } else {
                System.out.println("No se encontró ningún alumno con ese nombre.");
            }
        } catch (IOException e) {
            System.err.println("Error al eliminar el alumno: " + e.getMessage());
        }   
    }

    /**
     * Muestra el submenú utilizado por las operaciones de importación JSON.
     */
    public static void generarMenuJson () {
        System.out.println("====== IMPORTAR ALUMNOS =====");
        System.out.println("1. Añadir alumnos a los existentes.");
        System.out.println("2. Reemplazar todos los alumnos");
        System.out.println("3. Cancelar");        
    }


}