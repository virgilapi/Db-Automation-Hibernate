package Tests;

import dBModel.Sucursala;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.testng.Assert;
import org.testng.annotations.Test;
import uTiliti.HibernateUtil;

public class GetSucursalaTest {


    @Test
    public void testMethod() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Sucursala s = session.get(Sucursala.class,1);
        session.close();

        Assert.assertNotNull(s);
        System.out.println("Sucursala: " + s.getNume() + ", oras: " + s.getOras());
    }

    @Test
    public void testInsertSucursala() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Sucursala s = new Sucursala();
        s.setNume("AutoDrive Test");
        s.setOras("Brasov");
        session.persist(s);

        tx.commit();
        session.close();

        Assert.assertTrue(s.getIdSucursala() > 0);
    }
}
