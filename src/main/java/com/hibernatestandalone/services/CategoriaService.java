
package com.hibernatestandalone.services;

import com.hibernatestandalone.entity.Categoria;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
/**
 *
 * @author Hector Federico Cerdá
 */
public class CategoriaService extends AbstractService{
    
    public Categoria create(Categoria categoria){
        Session session = this.getSession();
        Transaction transaction = null;
        
        try{
            transaction = session.beginTransaction();
            session.persist(categoria);
            transaction.commit();
            return categoria;
        }catch(Exception e){
            if(transaction != null)
                transaction.rollback();
            throw e;
        }
        

    }
    
    public List<Categoria> getAll(){
        Session session = this.getSession();
        Transaction transaction = null;
        String hql = "FROM categoria";
        List<Categoria> lista =
                session.createQuery(hql, Categoria.class).getResultList();
        transaction.commit();
        return lista;
    }
    
    public Categoria findById(long id) {
        Session session = this.getSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Categoria categoria = session.find(Categoria.class, id);

            transaction.commit();

            return categoria;

        } catch (Exception e) {
            if (transaction != null)
                transaction.rollback();

            throw e;
        }
    }
    
    public void update(Categoria categoria){
        Session session = this.getSession();
        Transaction transaction = null;
        
        try{
            transaction = session.beginTransaction();
            session.merge(categoria);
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
            Categoria categoria = session.find(Categoria.class, id);
            if(categoria != null)
                session.remove(id);
            transaction.commit();
            
        }catch(Exception e){
            if(transaction != null)
                transaction.rollback();
            throw e;
        }
    }
}
