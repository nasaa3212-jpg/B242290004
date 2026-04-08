import java.util.ArrayList;
import java.util.List;

abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}

class Lion extends Animal {
    public Lion(String name) { super(name); }
}

class Crane extends Animal {
    public Crane(String name) { super(name); }
}

class ZooManager<T extends Animal> {

    public void transferAnimals(List<? extends T> source,
                                List<? super T> destination) {
        for (T animal : source) {
            destination.add(animal);
        }
    }
}

public class Zoo {

    public static void main(String[] args) {

        List<Animal> source = new ArrayList<>();
        source.add(new Lion("Arslan"));
        source.add(new Crane("Togoruu"));

        List<Animal> destination = new ArrayList<>();

        ZooManager<Animal> zoo = new ZooManager<>();
        zoo.transferAnimals(source, destination);

        System.out.println(String.join(", ", destination.stream()
                .map(Animal::getName)
                .toArray(String[]::new)));
    }
}