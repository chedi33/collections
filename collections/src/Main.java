public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(1, "Ali", "Ahmed", "Informatique", 3);
        Employe e2 = new Employe(2, "Sami", "Ali", "RH", 2);
        Employe e3 = new Employe(3, "Ali", "Khaled", "Informatique", 1);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println("---- Liste initiale ----");
        societe.displayEmploye();

        System.out.println("Recherche par nom 'Ali' : " + societe.rechercherEmploye("Ali"));
        System.out.println("Recherche par objet e2 : " + societe.rechercherEmploye(e2));

        System.out.println("---- Tri par id ----");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("---- Tri par nom département puis grade ----");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();
    }
}