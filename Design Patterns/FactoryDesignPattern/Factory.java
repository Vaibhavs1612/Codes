// package Design Patterns.FactoryDesignPattern;
interface Burger {
    void prepare();
}

class VegBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Veg Burger");
    }
}

class ChickenBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Chicken Burger");
    }
}

class BeefBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Beef Burger");
    }
}

class CheeseVegBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Cheese Veg Burger");
    }
}

class CheeseChickenBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Cheese Chicken Burger");
    }
}

class CheeseBeefBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Cheese Beef Burger");
    }
}

interface BurgerFactory {
    Burger createBurger(String type);

}

class CheeseBurgerFactory implements BurgerFactory {
    public Burger createBurger(String type) {
        switch (type.toLowerCase()) {
            case "veg":
                return new CheeseVegBurger();
            case "chicken":
                return new CheeseChickenBurger();
            case "beef":
                return new CheeseBeefBurger();
            default:
                throw new IllegalArgumentException("Unknown burger type: " + type);
        }
    }
}

class NormalBurgerFactory implements BurgerFactory {
    public Burger createBurger(String type) {
        switch (type.toLowerCase()) {
            case "veg":
                return new VegBurger();
            case "chicken":
                return new ChickenBurger();
            case "beef":
                return new BeefBurger();
            default:
                throw new IllegalArgumentException("Unknown burger type: " + type);
        }
    }
}

public class Factory {
    public static void main(String[] args) {
        BurgerFactory cheeseFactory = new CheeseBurgerFactory();
        Burger cheeseBurger = cheeseFactory.createBurger("chicken");
        cheeseBurger.prepare();

        BurgerFactory normalFactory = new NormalBurgerFactory();
        Burger normalBurger = normalFactory.createBurger("veg");
        normalBurger.prepare();

    }
}
