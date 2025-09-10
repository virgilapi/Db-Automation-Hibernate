package Tests;

import dBModel.Cursant;
import dBModel.Trainer;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.testng.Assert;
import org.testng.annotations.Test;
import uTiliti.HibernateUtil;

import java.util.List;

public class DeleteTrainer {

    @Test
    public void testMethod(){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        Trainer trainer = session.get(Trainer.class,4);
        System.out.println("Trainer: "+trainer.getIdTrainer());

        Query<Cursant> query = session.createQuery("from Cursant c where c.trainer = :trainer", Cursant.class);
        query.setParameter("trainer", trainer);
        List<Cursant> cursanti = query.getResultList();

        for (Cursant c : cursanti) {
            session.remove(c);
        }

        session.remove(trainer);
        transaction.commit();

        session.close();

        Session newSession = HibernateUtil.getSessionFactory().openSession();
        Trainer deletedTrainer = newSession.get(Trainer.class, 4);
        newSession.close();

        Assert.assertNull(deletedTrainer, "Trainerul NU a fost șters corect!");
    }
}
