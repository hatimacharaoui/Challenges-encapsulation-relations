package Challenge1;

import java.util.Date;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {

        Calendar cal = Calendar.getInstance();
        cal.set(2027, Calendar.DECEMBER, 5);
        Date dateExp = cal.getTime();

        Passeport pss1 = new Passeport("maroccain",123, dateExp);
        Personne p1 = new Personne("hatim",null,32);
        p1.assignerPasseport(pss1);
        p1.afficherInfo();



        }
    }
