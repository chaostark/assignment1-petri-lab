public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        Microbe bob = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe d = bob.divide();
        check("parent keeps half energy", bob.getEnergy() == 45);
        check("daughter name is Bob-g2", d.getName().equals("Bob-g2"));
        check("daughter generation is 2", d.getGeneration() == 2);

        Microbe full = new Microbe("Full", "E.coli", 95, 1.0);
        full.eat(Integer.MAX_VALUE);
        check("energy is capped at 100", full.getEnergy() == 100);
        check("energy 80 can divide", new Microbe("Manat", "Bacteria", 80, 1.0).canDivide());
        check("energy 79 cannot divide", !new Microbe("Manat", "Bacteria", 79, 1.0).canDivide());

        Microbe bad = new Microbe("", "E.coli", 500, -3);
        check("blank name becomes microbe", bad.getName().equals("microbe"));

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
