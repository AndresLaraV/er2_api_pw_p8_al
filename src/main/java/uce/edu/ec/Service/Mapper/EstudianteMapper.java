package uce.edu.ec.Service.Mapper;

import uce.edu.ec.Repository.Modelo.Estudiante;
import uce.edu.ec.Service.To.EstudianteTo;

public class EstudianteMapper {
    public static EstudianteTo toTo(Estudiante Estudiante) {

        if (Estudiante == null) {
            return null;
        }

        EstudianteTo eTo = new EstudianteTo();
        eTo.setId(Estudiante.getId());
        eTo.setNombre(Estudiante.getNombre());
        eTo.setApellido(Estudiante.getApellido()); // Mapeado
        eTo.setCedula(Estudiante.getCedula()); // Mapeado
        eTo.setFechaNacimiento(Estudiante.getFechaNacimiento()); // Mapeado
        eTo.setGenero(Estudiante.getGenero()); // Mapeado
        return eTo;

    }

    public static Estudiante toEntity(EstudianteTo eTo) {
        if (eTo == null) {
            return null;
        }

        Estudiante e = new Estudiante();
        e.setId(eTo.getId());
        e.setNombre(eTo.getNombre());
        e.setApellido(eTo.getApellido()); // Mapeado
        e.setCedula(eTo.getCedula()); // Mapeado
        e.setFechaNacimiento(eTo.getFechaNacimiento()); // Mapeado
        e.setGenero(eTo.getGenero()); // Mapeado
        return e;
    }
}
