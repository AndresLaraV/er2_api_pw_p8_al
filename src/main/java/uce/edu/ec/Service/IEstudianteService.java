package uce.edu.ec.Service;

import java.util.List;

import uce.edu.ec.Repository.Modelo.Estudiante;

public interface IEstudianteService {
    public Estudiante buscarPorCedula(String cedula);

    public List<Estudiante> buscarTodos();

    public void guardar(Estudiante estudiante);
}
