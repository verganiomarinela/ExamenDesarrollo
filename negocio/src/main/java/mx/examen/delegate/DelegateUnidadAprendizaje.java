package mx.examen.delegate;

import mx.examen.entity.UnidadAprendizaje;
import mx.examen.integration.ServiceLocator;

import java.util.List;

public class DelegateUnidadAprendizaje {
    public List<UnidadAprendizaje> obtenerUnidades(){
        return ServiceLocator.getInstanceUnidadAprendizajeDAO().obtenerTodos();
    }
}
