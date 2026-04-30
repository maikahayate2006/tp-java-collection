import java.util.*;

public class Main {
    public static void main(String[] args) {
       /* List<Livre> bibliotheque = new ArrayList<>();

        Livre l1 = new Livre("Livre1", "", "roman", 2020, 10);
        Livre l2 = new Livre("Livre2", "", "roman", 2020, 10);
        Livre l3 = new Livre("Livre3", "", "roman", 2020, 10);
        Livre l4 = new Livre("Livre4", "", "roman", 2020, 10);

        bibliotheque.add(l1);
        bibliotheque.add(0, l2);
        bibliotheque.addAll(List.of(l3, l4));

        for (Livre l : bibliotheque) {
            System.out.println(l);
        }
        Livre Premier = bibliotheque.get(0);
        System.out.println(Premier);
        int taille = bibliotheque.size();
        boolean vide = bibliotheque.isEmpty();
        System.out.println(taille);
        System.out.println(vide);
        Livre l5 = new Livre("Livre5", "Asimov", "SF", 1951, 4.2);
        bibliotheque.set(0, l5);
        //System.out.println(bibliotheque.get(0);
        for (Livre l : bibliotheque) {
            System.out.println(l);

        }
        //suppression
        System.out.println("liste des livres supprimes");
        bibliotheque.remove(0);
        for (Livre l : bibliotheque) {
            System.out.println(l);


        }

        System.out.println("---contains");
        boolean contient = bibliotheque.contains(l1);
        int idx = bibliotheque.indexOf(l1);
        System.out.println("contient");
        System.out.println("idx");

*/
//        LinkedList<Livre> file = new LinkedList<>();
//        Livre l1 = new Livre("Livre1", "", "roman", 2020, 10);
//        Livre l2 = new Livre("Livre2", "", "roman", 2020, 10);
//        Livre l3 = new Livre("Livre3", "", "roman", 2020, 10);
//        Livre l4 = new Livre("Livre4", "", "roman", 2020, 10);
//        file.add(l1);
//        file.add(l2);
//        // Opérations Queue (FIFO)
//        file.offer(l3);
//        for (Livre l : file) {
//            System.out.println(l);
//
//
//        }
//        file.addFirst(l4);
//        file.addLast(l3);
//        file.removeFirst();
//        file.removeLast();
//        System.out.println("addlast and addfirst");
//        for (Livre l : file) {
//            System.out.println(l);
//
//
//        Set<Livre> livresUniques = new HashSet<>();
       Livre l1 = new Livre("1984", "Orwell", "SF", 2020, 1949);
       Livre l2 = new Livre("Dune", "Herbert", "SF", 2020, 1965);
       Livre l3 = new Livre("Livre3", "", "roman", 2020, 10);
//        Livre l1bis = new Livre("1984", "Orwell", "SF", 2020, 1949);
//
//        livresUniques.add(l1);
//        livresUniques.add(l2);
//        livresUniques.add(l1bis);
//        System.out.println(livresUniques.size());
//        for (Livre l : livresUniques) {
//            System.out.println(l);
//
//        }
//        Set<Livre> autresLivres = new HashSet<>(Set.of(l2, l3));
//        System.out.println("autrelivres" );
//        for (Livre l : autresLivres ){
//            System.out.println(l);
//
//        }
//        Set<Livre> diff = new HashSet<>(livresUniques);
//        diff.removeAll(autresLivres);
//        System.out.println("Supprime tout");
//        System.out.println("diff.size()");

        Map<String, Livre> index = new HashMap<>();
        index.put(l1.getTitre(), l1);
        index.put(l2.getTitre(), l2);
        index.put(l3.getTitre(), l3);
        for (Map.Entry<String, Livre> entry : index.entrySet()) {
            System.out.println (entry.getKey()+ " → " + entry.getValue());


        }
        boolean existe = index.containsKey("1984");
        index.remove("Dune");
        for (Map.Entry<String, Livre> entry : index.entrySet()) {
            System.out.println (entry.getKey()+ " → " + entry.getValue());




        }
}







