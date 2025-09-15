package mx.examen.integration;

import mx.examen.facade.FacadeUnidadAprendizaje;

public class ServiceFacadeLocator {

    private static FacadeUnidadAprendizaje facadeUnidad;

    public static FacadeUnidadAprendizaje getInstanceFacadeUnidadAprendizaje() {
        if (facadeUnidad == null) {
            facadeUnidad = new FacadeUnidadAprendizaje();
        }
        return facadeUnidad;
    }
}
