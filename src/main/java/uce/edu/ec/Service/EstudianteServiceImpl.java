package uce.edu.ec.Service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.Repository.IEstudiante1Repo;
import uce.edu.ec.Repository.Modelo.Estudiante;

@ApplicationScoped
public class EstudianteServiceImpl implements IEstudianteService {
    @Inject
    private IEstudiante1Repo estudianteRepo;
    @Override
    public Estudiante buscarPorCedula(String cedula) {
        return this.estudianteRepo.selecionarPorCedula(cedula);
    }

    @Override
    public List<Estudiante> buscarTodos() {
        return this.estudianteRepo.seleccionarTodos();
    }

    @Override
    public void guardar(Estudiante estudiante) {
        this.estudianteRepo.insertar(estudiante);
    }
}
