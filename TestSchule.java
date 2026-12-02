

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestSchule
{
    @Test
    public void test_getStadt_Ok()
    { 
        Schule wien;
        Schule graz;
        Schule linz;
        
        wien = new Schule("Wien Gymnasium");
        graz = new Schule("Graz Akademie");
        linz = new Schule("Linz Technikschule");
        assertEquals("Wien", wien.getStadt());
        assertEquals("Graz", graz.getStadt());
        assertEquals("Linz", linz.getStadt());
    }
    
    @Test
    public void test_getSchulname_Ok()
    {
        Schule wien;
        Schule graz;
        Schule linz;
        
        wien = new Schule("Wien Gymnasium");
        graz = new Schule("Graz Akademie");
        linz = new Schule("Linz Technikschule");
        assertEquals("Gymnasium", wien.getSchulname());
        assertEquals("Akademie", graz.getSchulname());
        assertEquals("Technikschule", linz.getSchulname());
    }
    
    
    @Test
    public void test_getStadt_Falsch()
    {
        Schule wien;
        Schule graz;
        Schule linz;
        
        wien = new Schule("WienGymnasium");
        graz = new Schule("GrazAkademie");
        linz = new Schule("LinzTechnikschule");
        assertEquals(null, wien.getStadt());
        assertEquals(null, graz.getStadt());
        assertEquals(null, linz.getStadt());
    }
    
    @Test
    public void test_getSchulname_Falsch()
    {
        Schule wien;
        Schule graz;
        Schule linz;
        
        wien = new Schule("WienGymnasium");
        graz = new Schule("GrazAkademie");
        linz = new Schule("LinzTechnikschule");
        assertEquals(null, wien.getSchulname());
        assertEquals(null, graz.getSchulname());
        assertEquals(null, linz.getSchulname());
    }
}


  
