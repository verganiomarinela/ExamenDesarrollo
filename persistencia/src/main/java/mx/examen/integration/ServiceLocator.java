/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mx.examen.integration;

import jakarta.persistence.EntityManager;
import mx.examen.dao.*;
import mx.examen.persistence.HibernateUtil;


/**
 *
 * @author total
 */
public class ServiceLocator {

    private static UnidadAprendizajeDAO unidadAprendizajeDAO;

    private static EntityManager getEntityManager() {
        return HibernateUtil.getEntityManager();
    }

    public static UnidadAprendizajeDAO getInstanceUnidadAprendizajeDAO() {
        if (unidadAprendizajeDAO == null) {
            unidadAprendizajeDAO = new UnidadAprendizajeDAO(HibernateUtil.getEntityManager());

        }
        return unidadAprendizajeDAO;
    }
}
