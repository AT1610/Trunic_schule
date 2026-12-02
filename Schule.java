public class Schule
{
    private String  name;
    private int     schueler;
    private boolean ganztags;
    
    public Schule()
    {
        setName("UNKN");
        setGanztags(false);
        setSchueler(1);
    }
    
    public Schule(String name)
    {
        setName(name);
    }
    
    public Schule(String name, int schueler)
    {
        setName(name);
        setSchueler(schueler);
        setGanztags(false);
    }
    
    public Schule(String name, int schueler, boolean ganztags)
    {
        setName(name);
        setGanztags(ganztags);
        setSchueler(schueler);
    }
    
        public void setName(String name)
    {
        this.name = name;
    }
    
        public void setGanztags(boolean ganztags)
    {
        this.ganztags = ganztags;
    }
    
    public String getName()
    {
        return name;
    }
    
    public int getSchueler()
    {
        return schueler;
    }
    
    public boolean getGanztags()
    {
        return ganztags;
    }
    
    public String getStadt()
    {
        int pos;
        
        pos = name.indexOf(" ");
        if (name.contains(" ") == true)
        {
            pos = name.indexOf(' ');
            return name.substring(0, pos);
        }
        else
        {
            System.out.println("Kein Leerzeichen vorhanden!");
            return null;
        }

    }
    
    public String getSchulname()
    {
        int pos;
        
        pos = name.indexOf(" ");
        
        if (name.contains(" ") == true)
        {
            pos = name.indexOf(' ');
            return name.substring(pos+1);
        }
        else
        {
            System.out.println("Kein Leerzeichen vorhanden!");
            return null;
        }
        
    }
    
    /*
     Schüleranzahl zwischen 1 und 5000
     */
    public void setSchueler(int schueler)
    {
        if ((schueler >= 1) && (schueler < 5000))
        {
            this.schueler = schueler;
        }
        else
        {
            System.out.println("Fehlermeldung: Schüleranzahl muss den Wert zwischen 1 und 5000 haben!");
            this.schueler = 1;
        }
    }
    
    /*
       Print Methode
       Schule: name - schueler Schüler - ganztags
       Schule: Gymnasium - 800 Schüler - Ganztagsschule
       Schule: Volksschule - 250 Schüler - Halbtagsschule
     */
    public void printSchule()
    { 
        if (ganztags == true)
        {
            System.out.println("Schule: " + name + " - " + schueler + " Schüler - " + "Ganztagsschule");
        }
        else
        {
            System.out.println("Schule: " + name + " - " + schueler + " Schüler - " + "Halbtagsschule");
        }
    }
    
}