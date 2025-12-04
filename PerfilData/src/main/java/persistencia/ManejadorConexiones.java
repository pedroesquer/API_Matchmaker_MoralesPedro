/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 *
 * @author pedro
 */
public class ManejadorConexiones {
        public static EntityManager getEntityManager(){
         EntityManagerFactory emFactory = Persistence.createEntityManagerFactory("perfilesJPAPU");
         EntityManager entityManager = emFactory.createEntityManager();
         return entityManager;
    }
}
