package org.example.evaluacionisegundocorte.dao;

import jakarta.persistence.EntityManager;
import org.example.evaluacionisegundocorte.database.JPAUtil;
import org.example.evaluacionisegundocorte.model.tipo_equipo;

import java.util.List;

public class tipo_equipoDAO {
    public List<tipo_equipo> ListarTiposEquipo() {
        EntityManager em = JPAUtil.getEntityManager().createEntityManager();
        try {
            return em.createQuery("SELECT t FROM tipo_equipo t", tipo_equipo.class).getResultList();
        } finally {
            em.close();
        }

    }
}
