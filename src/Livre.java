public class Livre {
    private String titre;
    private String auteur;
    private String genre; // ex: "Roman", "SF", "Policier"
    private int annee;
    private double note;// 0.0 à 5.0

    @Override
    public String toString(){
        return "Livre{" +
                "titre='" + titre + '\''+
                ", auteur=" + auteur + '\''+
                ", genre=" + genre + '\''+
                ", annee=" + annee +
                ", note=" + note +
                '}';

    }

    public Livre(String titre, String auteur, String genre, int annee, double note) {
        this.titre = titre;
        this.auteur = auteur;
        this.genre = genre;
        this.annee = annee;
        this.note = note;
    }

    // Getters
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public String getGenre() { return genre; }
    public int getAnnee() { return annee; }
    public double getNote() { return note; }

}
