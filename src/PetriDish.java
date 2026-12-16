public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }
        if (capacity >= 1 && capacity <= 100) {
            this.slots = new Microbe[capacity];
        } else {
            this.slots = new Microbe[10];
        }
    }

    public String getLabel() {
        return label;
    }
    public int getCount() {
        return count;
    }
    public int getTickNumber() {
        return tickNumber;
    }
    public int getCapacity() {
        return slots.length;
    }

    public boolean add(Microbe m) {
        if(m == null || count >= slots.length) {
            return false;
        } else {
            slots[count] = m;
            count++;
            return true;
        }
    }
    public Microbe get(int index) {
        if(index >= 0 && index < count) {
            return slots[index];
        } else {
            return null;
        }
    }
    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }
    public int tick() {
        tickNumber++;
        int before = count;
        for (int i = 0; i <= before - 1; i++) {
            slots[i].live();
        }
        int added = 0;
        for (int i = 0; i <= before - 1; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null) {
                if (add(daughter)) {
                    added++;
                }
            }
        }
        return added;
    }
    public int countAlive() {
        int living = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                living++;
            }
        }
        return living;
    }
    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (best == null || slots[i].getEnergy() > best.getEnergy()) {
                    best = slots[i];
                }
            }
        }
        return best;
    }
    public double averageEnergy() {
        int sum = 0;
        int nums = 0;
        for (int i = 0; i < count; i++) {
            if(slots[i].isAlive()) {
                sum = sum + slots[i].getEnergy();
                nums++;
            }
        }
        if (nums == 0) {
            return 0.0;
        }
        return (double) sum / nums;
    }
    public int removeDead() {
        int j = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[j] = slots[i];
                j++;
            }
        }
        int removed = count - j;
        for (int k = j; k < count; k++) {
            slots[k] = null;
        }
        count = j;
        return removed;
    }
    public void printReport() {
        System.out.println("----------------------------------------");
        System.out.println(label + " | tick " + tickNumber + " | " + countAlive() + " alive / " + count + " in dish (capacity " + slots.length + ")");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + slots[i]);
        }
    }
    public String toString() {
        return label + ": " + count + "/" + slots.length + " microbes, " + countAlive() + " alive, avg energy " + String.format("%.1f", averageEnergy());
    }
}