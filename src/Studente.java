import java.util.ArrayList;

public class Studente {
    private String nome;
    private String matricola;
    private ArrayList<Integer> voti;

    public Studente(String nome, String matricola) {
        this.nome = nome;
        this.matricola = matricola;
        this.voti = new ArrayList<>();
    }

    public void aggiungiVoto(int voto) {
        voti.add(voto);
    }

    public double calcolaMedia() {
        if (voti.size() == 0) {
            return 0.0;
        }

        double somma = 0;
        for (int i = 0; i < voti.size(); i++) {
            somma += voti.get(i);
        }
        return somma / voti.size();
    }

    public void stampaReport() {
        System.out.println("--- Report Studente ---");
        System.out.println("Nome: " + nome);
        System.out.println("Matricola: " + matricola);
        System.out.println("Voti presi: " + voti);
        System.out.println("Media: " + calcolaMedia());
        System.out.println("----------------------");
    }

    public String getNome() {
        return nome;
    }

    public String getMatricola() {
        return matricola;
    }
}
