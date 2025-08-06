package uce.edu.ec.Controller;

import java.util.List;
import java.util.stream.Collectors;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.ec.Repository.Modelo.Estudiante;
import uce.edu.ec.Service.IEstudianteService;
import uce.edu.ec.Service.To.EstudianteTo;
import uce.edu.ec.Service.Mapper.EstudianteMapper;

@Path("/estudiantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteController {

    @Inject
    private IEstudianteService estudianteService;

    @GET
    public Response obtenerTodosLosEstudiantes() {
        try {
            List<Estudiante> estudiantes = estudianteService.buscarTodos();
            List<EstudianteTo> estudiantesTo = estudiantes.stream()
                    .map(EstudianteMapper::toTo)
                    .collect(Collectors.toList());
            return Response.ok(estudiantesTo).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al obtener los estudiantes: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/{cedula}")
    public Response obtenerEstudiantePorCedula(@PathParam("cedula") String cedula) {
        try {
            if (cedula == null || cedula.trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("La cédula es requerida")
                        .build();
            }

            Estudiante estudiante = estudianteService.buscarPorCedula(cedula);

            if (estudiante == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Estudiante no encontrado con cédula: " + cedula)
                        .build();
            }

            EstudianteTo estudianteTo = EstudianteMapper.toTo(estudiante);
            return Response.ok(estudianteTo).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al buscar el estudiante: " + e.getMessage())
                    .build();
        }
    }

    @POST
    public Response crearEstudiante(EstudianteTo estudianteTo) {
        try {
            // Validar datos de entrada
            Response validationResponse = validarEstudiante(estudianteTo);
            if (validationResponse != null) {
                return validationResponse;
            }

            // Verificar si ya existe un estudiante con la misma cédula
            Estudiante estudianteExistente = estudianteService.buscarPorCedula(estudianteTo.getCedula());
            if (estudianteExistente != null) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("Ya existe un estudiante con la cédula: " + estudianteTo.getCedula())
                        .build();
            }

            // Convertir DTO a entidad y guardar
            Estudiante nuevoEstudiante = EstudianteMapper.toEntity(estudianteTo);
            estudianteService.guardar(nuevoEstudiante);

            // Retornar el estudiante creado
            EstudianteTo estudianteCreado = EstudianteMapper.toTo(nuevoEstudiante);
            return Response.status(Response.Status.CREATED)
                    .entity(estudianteCreado)
                    .build();

        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al crear el estudiante: " + e.getMessage())
                    .build();
        }
    }

    /**
     * Método privado para validar los datos del estudiante
     */
    private Response validarEstudiante(EstudianteTo estudianteTo) {
        if (estudianteTo == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Los datos del estudiante son requeridos")
                    .build();
        }

        if (estudianteTo.getCedula() == null || estudianteTo.getCedula().trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("La cédula es requerida")
                    .build();
        }

        if (estudianteTo.getNombre() == null || estudianteTo.getNombre().trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("El nombre es requerido")
                    .build();
        }

        if (estudianteTo.getApellido() == null || estudianteTo.getApellido().trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("El apellido es requerido")
                    .build();
        }

        return null; // Sin errores de validación
    }
}
