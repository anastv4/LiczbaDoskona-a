public class Kalkulator {
    public static boolean czyDoskonala(int liczba){
        if(liczba == 1){
            return false;
        }
        int suma = 1;
        int pierwiastek = (int)Math.sqrt(liczba);
        for (int i = 2; i < pierwiastek; i++) {
            if(liczba % i == 0 ){
                suma = suma + 1;
            }
        }
        if(suma == liczba){
            return true;
        }else{
            return false;
        }

    }
}
