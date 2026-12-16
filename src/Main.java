public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish", 12);

        dish.add(new Microbe("Alnur", "Bacteria", 30, 1));
        dish.add(new Microbe("Kuanysh", "Bacteria", 40, 2));
        dish.add(new Microbe("Altair", "Archaea", 50, 3));
        dish.add(new Microbe("Aset", "Fungi", 60, 4));
        dish.add(new Microbe("Manat", "Viruses", 70, 5));

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid: " + invalid);

        dish.printReport();

        for (int t = 0; t < 9; t++) {
            if(t < 5) {
                dish.feedAll(20);
            }
            dish.tick();
            dish.removeDead();
            dish.printReport();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Averge energy: " + dish.averageEnergy());
    }
}