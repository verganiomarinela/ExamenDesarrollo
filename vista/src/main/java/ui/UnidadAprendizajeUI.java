package ui;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import mx.examen.entity.UnidadAprendizaje;
import mx.examen.integration.ServiceFacadeLocator;

import java.io.Serializable;
import java.util.List;

@Named("unidadUI")
@ViewScoped
public class UnidadAprendizajeUI implements Serializable {
    private List<UnidadAprendizaje> unidades;

    public List<UnidadAprendizaje> getUnidades() {
        if (unidades == null) {
            unidades = ServiceFacadeLocator.getInstanceFacadeUnidadAprendizaje().obtenerUnidades();
        }
        return unidades;
    }
}
