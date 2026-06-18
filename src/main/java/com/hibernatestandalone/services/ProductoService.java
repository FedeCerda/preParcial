
package com.hibernatestandalone.services;

import com.hibernatestandalone.entity.Producto;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author Hector Federico Cerdá
 */
public class ProductoService extends AbstractService{
    
    public Producto create(Producto producto){
        Session session = this.getSession();
        Transaction transaction = null;
        
        try{
            transaction = session.beginTransaction();
            session.persist(producto);
            transaction.commit();
            return producto;
        }catch(Exception e){
            if(transaction != null)
                transaction.rollback();
            
            throw e;
        }
    }
    
    public List<Producto> getAll(){
        Session session = this.getSession();
        Transaction transaction = session.beginTransaction();
        String hql = "FROM Producto";
        List<Producto> lista =
                session.createQuery(hql, Producto.class).getResultList();
        transaction.commit();
        
        return lista;
    }
    
    public Producto findById(long id) {

        Session session = this.getSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            Producto producto =
                    session.find(Producto.class, id);

            transaction.commit();

            return producto;

        } catch(Exception e) {

            if(transaction != null)
                transaction.rollback();

            throw e;
        }
    }
    
    public void update(Producto producto){
        Session session = this.getSession();
        Transaction transaction = null;
        
        try{
            transaction = session.beginTransaction();
            session.merge(producto);
            transaction.commit();
        }catch(Exception e){
            if(transaction != null)
                transaction.rollback();
            throw e;
        }
    }
    
    public void delete(long id){
        Session session = this.getSession();
        Transaction transaction = null;
        
        try{
            transaction = session.beginTransaction();
            Producto producto = session.find(Producto.class, id);
            if(producto != null)
                session.remove(producto);
            transaction.commit();
            
        }catch(Exception e){
            if(transaction != null)
                transaction.rollback();
            
            throw e;
        }
    }
}
