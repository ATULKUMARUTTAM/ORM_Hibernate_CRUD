package org.atuluttam;








import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil
{
    private static final SessionFactory sf = buildSessionFactory();

    private static SessionFactory buildSessionFactory()
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        return cfg.buildSessionFactory();
    }

    public static  SessionFactory getSf()
    {
        return sf;
    }
    public static void shutdown()
    {
        sf.close();
    }



}
