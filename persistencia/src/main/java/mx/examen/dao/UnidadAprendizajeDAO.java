package mx.examen.dao;

import jakarta.persistence.EntityManager;
import mx.examen.entity.UnidadAprendizaje;
import mx.examen.persistence.AbstractDAO;
import java.util.List;

public class UnidadAprendizajeDAO extends AbstractDAO<UnidadAprendizaje> {
    private final EntityManager em;

    public UnidadAprendizajeDAO(EntityManager em) {
        super(UnidadAprendizaje.class);
        this.em = em;
    }
    public List<UnidadAprendizaje> obtenerTodos(){
        return em.createQuery("SELECT u FROM UnidadAprendizaje u", UnidadAprendizaje.class)
                .getResultList();
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }
}
