package org.example.evaluacionisegundocorte.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import org.example.evaluacionisegundocorte.database.JPAUtil;
import org.example.evaluacionisegundocorte.model.equipo;
import org.example.evaluacionisegundocorte.model.tipo_equipo;

import java.util.List;

public class equipoDAO {

    private tipo_equipo obtenerTipoEquipo(EntityManager em, equipo equipo) {


        if (equipo.getTipo_equipo() == null || equipo.getTipo_equipo().getId() == null) {
            throw new RuntimeException("Debe seleccionar un tipo de equipo");
        }

        Long tipoEquipoId = equipo.getTipo_equipo().getId();
        tipo_equipo tipoEquipo = em.find(tipo_equipo.class, tipoEquipoId);
        if (tipoEquipo == null) {
            throw new RuntimeException("Error al obtener tipo de equipo");
        }
        return tipoEquipo;
    }

    
    public void guardar(equipo equipo) {
        EntityManager em = getEntityManager().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            //Iniciar la transaccion en PostgreSQL
            tx.begin();

            tipo_equipo tipoEquipo = obtenerTipoEquipo(em, equipo);
            equipo.setTipo_equipo(tipoEquipo);
            //Decirle a Hibernate que prepare la persistencia del objeto equipo
            em.persist(equipo);
            //Confirmar los cambios en la base de datos
            tx.commit();
        }catch(Exception e){
            if(tx.isActive()){
                tx.rollback();
            }
            throw e;
        }finally{
            em.close();
        }
    }

    private EntityManagerFactory getEntityManager() {
        return JPAUtil.getEntityManagerFactory();
    }


    public List<equipo> listar(){
        EntityManager em = JPAUtil.getEntityManager().createEntityManager();
        try{
            return em.createQuery(
                    "SELECT l FROM equipo l LEFT JOIN FETCH l.tipo_equipo ORDER BY l.id", equipo.class).getResultList();
        }finally {
            em.close();
        }
    }

    public boolean modificar(equipo equipo){
        EntityManager em = getEntityManager().createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try{
            tx.begin();
            equipo equipoBD = em.find(equipo.class, equipo.getId());
            if(equipoBD == null){
                tx.rollback();
                return false;
            }

            tipo_equipo tipoEquipo = obtenerTipoEquipo(em, equipo);
            equipoBD.setCodigo(equipo.getCodigo());
            equipoBD.setNombre(equipo.getNombre());
            equipoBD.setMarca(equipo.getMarca());
            equipoBD.setEstado(equipo.getEstado());
            equipoBD.setCantidad(equipo.getCantidad());
            equipoBD.setTipo_equipo(tipoEquipo);
            tx.commit();
            return true;
        } catch (RuntimeException e){
            if(tx.isActive()){
                tx.rollback();
            }
            throw e;
        } finally{
            em.close();
        }
    }

    public boolean eliminar(Long id){
        EntityManager em = JPAUtil.getEntityManager().createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try{
            tx.begin();
            equipo equipoBD = em.find(equipo.class, id);
            if(equipoBD == null){
                tx.rollback();
                return false;
            }
            em.remove(equipoBD);
            tx.commit();
            return true;
        } catch (RuntimeException e){
            if(tx.isActive()){
                tx.rollback();
            }
            throw e;
        } finally{
            em.close();
        }
    }
}



