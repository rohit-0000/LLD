
/*
Strategy Design Pattern: 
    Define a family of Algorithm, put them into seperate class so that they can be changed at run time.
conclusion:
-> Encapsulate what varies and keep it seperate from what remains same.
-> solution to inheritance is not more inheritance
-> composition should be favored over inheritance.
-> Code to interface not to concretion.
-> Do not Repeat Yourself (DRY)

*/

// --- Strategy Interface for Walk ---
interface WalkableRobot {
    void walk();
}

// --- Concrete Strategies for walk ---
class NormalWalk implements WalkableRobot {
    public void walk() {
        System.out.println("Walking normally...");
    }
}

class NoWalk implements WalkableRobot {
    public void walk() {
        System.out.println("Cannot walk.");
    }
}

// --- Strategy Interface for Talk ---
interface TalkableRobot {
    void talk();
}

// --- Concrete Strategies for Talk ---
class NormalTalk implements TalkableRobot {
    public void talk() {
        System.out.println("Talking normally...");
    }
}

class NoTalk implements TalkableRobot {
    public void talk() {
        System.out.println("Cannot talk.");
    }
}

// --- Strategy Interface for Fly ---
interface FlyableRobot {
    void fly();
}

class NormalFly implements FlyableRobot {
    public void fly() {
        System.out.println("Flying normally...");
    }
}

class NoFly implements FlyableRobot {
    public void fly() {
        System.out.println("Cannot fly.");
    }
}

// for projection
interface Projection{
    public void projection();
}
class Companion implements Projection{
    // @Override
    public void projection(){
        System.out.println("Displaying friendly companion features...");
    }
}
class Worker implements Projection{
    // @Override
    public void projection(){
        System.out.println("Displaying friendly worker features...");
    }
}
// --- Robot Base Class ---
class Robot {
    protected WalkableRobot walkBehavior;
    protected TalkableRobot talkBehavior;
    protected FlyableRobot flyBehavior;
    protected Projection projection;


    public Robot(WalkableRobot walkableRobot, TalkableRobot talkableRobot, FlyableRobot flyableRobot,Projection projection) {
        this.walkBehavior = walkableRobot;
        this.talkBehavior = talkableRobot;
        this.flyBehavior = flyableRobot;
        this.projection = projection;
    }

    public void walk() {
        walkBehavior.walk();
    }

    public void talk() {
        talkBehavior.talk();
    }

    public void fly() {
        flyBehavior.fly();
    }

    public void projection(){
        projection.projection();
    }; 
}

// --- Main Function ---
public class MoreOptimised {
    public static void main(String[] args) {
        Robot robot1 = new Robot(new NormalWalk(), new NormalTalk(), new NoFly(),new Companion());
        robot1.walk();
        robot1.talk();
        robot1.fly();
        robot1.projection();

        System.out.println("--------------------");

        Robot robot2 = new Robot(new NoWalk(), new NoTalk(), new NormalFly(),new Worker());
        robot2.walk();
        robot2.talk();
        robot2.fly();
        robot2.projection();
    }
}