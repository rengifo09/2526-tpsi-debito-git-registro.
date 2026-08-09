public class Main {
    public static void main(String[] args) {
        Studente s1 = new Studente("Danieel Rengifo", "12345");
        Studente s2 = new Studente("Daniela Gutierrez", "67890");
        Studente s3 = new Studente("Daniel Rengifo Gutierrez", "99999");

        s1.aggiungiVoto(7);
        s1.aggiungiVoto(8);
        s1.aggiungiVoto(6);

        s2.aggiungiVoto(5);
        s2.aggiungiVoto(6);

        s1.stampaReport();
        s2.stampaReport();
        s3.stampaReport();
    }
}