package uce.edu.ec.Repository;

import java.util.List;

import uce.edu.ec.Repository.Modelo.Estudiante;

public interface IEstudiante1Repo {
    public Estudiante selecionarPorCedula(String cedula);

    public List<Estudiante> seleccionarTodos();

    public void insertar(Estudiante estudiante);
}
