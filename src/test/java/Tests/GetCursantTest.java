package Tests;

import dBModel.Cursant;
import org.hibernate.Session;
import org.testng.Assert;
import org.testng.annotations.Test;
import uTiliti.HibernateUtil;

public class GetCursantTest {

    @Test
    public void testMethod(){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Cursant cursant = session.get(Cursant.class,2);
        session.close();

        Assert.assertNotNull(cursant);
        System.out.println("Nume Cursant: "+cursant.getNume()+" Prenumele Cursantului : "+cursant.getPrenume());
    }
}
