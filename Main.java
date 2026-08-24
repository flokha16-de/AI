public class Main {

    public static void main(String[] args) {
        VoidSystem system = new VoidSystem();
        system.boot();
    }
}

// =====================
// CORE SYSTEM
// =====================
class VoidSystem {

    public void boot() {
        System.out.println("=== NEON VOID SYSTEM ===");
        System.out.println("Booting core modules...");
        VoidTheme.apply();
        VoidMenu.show();
    }
}

// =====================
// THEME
// =====================
class VoidTheme {
    public static void apply() {
        System.out.println("Theme: Neon Void Mode aktiviert.");
        System.out.println("Visuals: Cyber-Linien, dunkle Flächen, Neon-Impulse.");
    }
}

// =====================
// MENU
// =====================
class VoidMenu {
    public static void show() {
        System.out.println("\n== VOID MAIN MENU ==");
        System.out.println("1) Welt laden");
        System.out.println("2) Entity spawnen");
        System.out.println("3) Event ausführen");

        VoidWorld.load();
        VoidEntity.spawn("SpecterUnit");
        VoidEvent.run("PulseStorm");
    }
}

// =====================
// WORLD SYSTEM
// =====================
class VoidWorld {
    public static void load() {
        System.out.println("\n[WORLD] NeonVoid-01 geladen.");
        System.out.println(" - Strukturen: 88");
        System.out.println(" - Energiekerne: 12");
        System.out.println(" - Atmosphärenstatus: Stabil");
    }
}

// =====================
// ENTITY SYSTEM
// =====================
class VoidEntity {
    public static void spawn(String name) {
        System.out.println("\n[ENTITY] " + name + " materialisiert.");
        System.out.println(" - HP: 150");
        System.out.println(" - Speed: 9");
        System.out.println(" - AI: Aktiv");
    }
}

// =====================
// EVENT SYSTEM
// =====================
class VoidEvent {
    public static void run(String eventName) {
        System.out.println("\n[EVENT] " + eventName + " ausgelöst.");
        System.out.println(" - Effekt: Neon-Schockwelle");
        System.out.println(" - Dauer: 4 Sekunden");
        System.out.println(" - Intensität: Hoch");
    }
}