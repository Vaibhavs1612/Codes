interface WalkableRobot {
    void walk();
}

class normalWalk implements WalkableRobot {
    public void walk() {
        System.out.println("Walking normally.");
    }
}

class fastWalk implements WalkableRobot {
    public void walk() {
        System.out.println("Walking fast.");
    }
}

interface FlyableRobot {
    void fly();
}

class normalFly implements FlyableRobot {
    public void fly() {
        System.out.println("Flying normally.");
    }
}

class fastFly implements FlyableRobot {
    public void fly() {
        System.out.println("Flying fast.");
    }
}

interface SwimableRobot {
    void swim();
}

class normalSwim implements SwimableRobot {
    public void swim() {
        System.out.println("Swimming normally.");
    }
}

class fastSwim implements SwimableRobot {
    public void swim() {
        System.out.println("Swimming fast.");
    }
}

abstract class Robot {
    protected WalkableRobot walkBehavior;
    protected FlyableRobot flyBehavior;
    protected SwimableRobot swimBehavior;

    public Robot(WalkableRobot walkBehavior, FlyableRobot flyBehavior, SwimableRobot swimBehavior) {
        this.walkBehavior = walkBehavior;
        this.flyBehavior = flyBehavior;
        this.swimBehavior = swimBehavior;
    }

    public void performWalk() {
        walkBehavior.walk();
    }

    public void performFly() {
        flyBehavior.fly();
    }

    public void performSwim() {
        swimBehavior.swim();
    }

    public void setWalkBehavior(WalkableRobot wb) {
        walkBehavior = wb;
    }

    public void setFlyBehavior(FlyableRobot fb) {
        flyBehavior = fb;
    }

    public void setSwimBehavior(SwimableRobot sb) {
        swimBehavior = sb;
    }
}

class AmphibiousRobot extends Robot {
    public AmphibiousRobot() {
        super(new fastWalk(), new normalFly(), new normalSwim());
    }
}

class AerialRobot extends Robot {
    public AerialRobot() {
        super(new normalWalk(), new fastFly(), new normalSwim());
    }
}

public class StrategyDesign {
    public static void main(String[] args) {
        Robot amphibiousRobot = new AmphibiousRobot();
        amphibiousRobot.performWalk();
        amphibiousRobot.performFly();
        amphibiousRobot.performSwim();

        System.out.println("Upgrading amphibious robot's walking speed...");
        amphibiousRobot.setWalkBehavior(new fastWalk());
        amphibiousRobot.performWalk();

        Robot aerialRobot = new AerialRobot();
        aerialRobot.performWalk();
        aerialRobot.performFly();
        aerialRobot.performSwim();
    }
}
