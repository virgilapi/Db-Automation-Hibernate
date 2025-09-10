package Tests;

import dBModel.Masina;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import uTiliti.HibernateUtil;

public class SetMarcaMasina {

    String noulModel = "Tiguan";

    @Test
    public void tesMethod(){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Masina masina = session.get(Masina.class,2);
        Assert.assertNotNull(masina);

        System.out.println("Masina: "+masina.getMarca()+" Modelul:"+masina.getModel());
        masina.setModel(noulModel);
        System.out.println("Masina: "+masina.getMarca()+" Modelul:"+masina.getModel());

        session.close();

    }
}
