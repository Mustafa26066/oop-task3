class User {
    private String name;

    User(String name) {
        this.name = name;
    }

    void info() {
        System.out.println("User: " + name);
    }
}

class Admin extends User {
    private int lvl;

    Admin(String name, int lvl) {
        super(name);
        this.lvl = lvl;
    }

    @Override
    void info() {
        super.info();
        System.out.println("Admin level: " + lvl);
    }
}

class Room {
    private int num;

    Room(int num) {
        this.num = num;
    }

    void show() {
        System.out.println("Room #" + num);
    }
}

class House {
    private final Room r;

    House(int num) {
        this.r = new Room(num);
    }

    void show() {
        r.show();
    }
}

class Player {
    private String name;

    Player(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

class Club {
    private Player p;

    void setPlayer(Player p) {
        this.p = p;
    }

    void show() {
        if (p != null) {
            System.out.println("Club player: " + p.getName());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("1. Inheritance:");
        Admin a = new Admin("Ali", 1);
        a.info();

        System.out.println("2. Composition:");
        House h = new House(101);
        h.show();

        System.out.println("3. Aggregation:");
        Player p = new Player("Arman");
        Club c = new Club();
        c.setPlayer(p);
        c.show();
    }
}
