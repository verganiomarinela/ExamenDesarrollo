package mx.examen.facade;

import mx.examen.delegate.DelegateUnidadAprendizaje;
import mx.examen.entity.UnidadAprendizaje;

import java.util.List;

public class FacadeUnidadAprendizaje {
    private final DelegateUnidadAprendizaje delegateUnidad;

    public FacadeUnidadAprendizaje() {
        this.delegateUnidad = new DelegateUnidadAprendizaje();
    }

    public List<UnidadAprendizaje> obtenerUnidades() {
        return delegateUnidad.obtenerUnidades();
    }
}
