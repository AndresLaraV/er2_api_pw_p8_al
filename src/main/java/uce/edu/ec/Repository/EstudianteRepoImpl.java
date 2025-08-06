package uce.edu.ec.Repository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import uce.edu.ec.Repository.Modelo.Estudiante;

@Transactional
@ApplicationScoped
public class EstudianteRepoImpl implements IEstudiante1Repo {

    @PersistenceContext
    public EntityManager entityManager;

    @Override
    public Estudiante selecionarPorCedula(String cedula) {
        TypedQuery<Estudiante> query = this.entityManager
                .createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :cedula", Estudiante.class);
        query.setParameter("cedula", cedula);
        
        List<Estudiante> resultados = query.getResultList();
        return resultados.isEmpty() ? null : resultados.get(0);
    }

    @Override
    public List<Estudiante> seleccionarTodos() {
        TypedQuery<Estudiante> myQuery = this.entityManager.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
        return myQuery.getResultList();
    }

    @Override
    public void insertar(Estudiante estudiante) {
        this.entityManager.persist(estudiante);

    }

}
