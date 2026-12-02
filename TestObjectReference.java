public class TestObjectReference
{
    public void testen()
    {
        Schule a, b, c, d, e;

        c = new Schule("Gymnasium Nord", 420, false);
        d = new Schule("Schule am Park", 360, false);
        b = c;
        b.setSchueler(440);
        e = new Schule("Campus West", 720, true);
        a = d;

        c = e;
        c.setSchueler(740);
        d.setGanztags(true);
        a.setName("Schule am See");

        e = b;
        e.setName("Gymnasium Mitte");
        e.setGanztags(true);
        b = new Schule("Campus Ost", 180, false);
        b.setSchueler(200);

        d = c;
        d.setName("Schule am Ring");
        a.setSchueler(380);
        c.setGanztags(false);

        e = a;
        e.setSchueler(400);
        a = new Schule("Lernhaus Sued", 560, true);
        a.setName("Campus Donau");

        System.out.println(a);
        a.printSchule();
        System.out.println(b);
        b.printSchule();
        System.out.println(c);
        c.printSchule();
        System.out.println(d);
        d.printSchule();
        System.out.println(e);
        e.printSchule();
    }
}