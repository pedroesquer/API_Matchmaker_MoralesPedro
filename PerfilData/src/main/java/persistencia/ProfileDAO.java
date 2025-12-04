/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import dominio.Profile;
import excepciones.PersistenciaException;
import java.util.List;
import javax.persistence.EntityManager;

/**
 *
 * @author pedro
 */
public class ProfileDAO implements IProfileDAO {

    @Override
    public void agregarPerfil(Profile perfil) throws PersistenciaException {
        EntityManager entityManager = ManejadorConexiones.getEntityManager();

        try {
            entityManager.getTransaction().begin();

            entityManager.persist(perfil);
            entityManager.getTransaction().commit();

        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            throw new PersistenciaException("Error al registrar el producto: " + e.getMessage(), e);
        } finally {
            entityManager.close();
        }
    }

    @Override
    public List<Profile> buscarPorFiltros(String genero, String pais, Integer edad) throws PersistenciaException {
        EntityManager em = ManejadorConexiones.getEntityManager();

        try {
            StringBuilder jpql = new StringBuilder("SELECT p FROM Profile p WHERE 1=1");

            if (genero != null && !genero.isEmpty()) {
                jpql.append(" AND p.genero = :genero");
            }
            if (pais != null && !pais.isEmpty()) {
                jpql.append(" AND p.pais = :pais");
            }
            if (edad != null) {
                jpql.append(" AND p.edad = :edad");
            }

            var query = em.createQuery(jpql.toString(), Profile.class);

            if (genero != null && !genero.isEmpty()) {
                query.setParameter("genero", genero);
            }
            if (pais != null && !pais.isEmpty()) {
                query.setParameter("pais", pais);
            }
            if (edad != null) {
                query.setParameter("edad", edad);
            }

            return query.getResultList();

        } catch (Exception e) {
            throw new PersistenciaException("Error al buscar perfiles: " + e.getMessage(), e);

        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

}
