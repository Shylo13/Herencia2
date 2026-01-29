public class Main {
    public static void main(String[] args) {

        Pared p1 = new Pared("Norte");
        Pared p2 = new Pared("Sur");
        Pared p3 = new Pared("Este");
        Pared p4 = new Pared("Oeste");

        Techo techo = new Techo(250, 123456);
        Cama cama = new Cama("Moderna", 2, 50, 1, 1);
        Lampara lampara = new Lampara("Industrial", true, 8);

        Habitacion habitacion = new Habitacion(
                "Dormitorio",
                p1, p2, p3, p4,
                techo,
                cama,
                lampara
        );

        habitacion.hacerLaCama();
        habitacion.getLampara().encender();
    }
}
