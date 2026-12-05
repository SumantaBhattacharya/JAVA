class Singleton {
    private static Singleton instance;

    private Singleton() { // 1. Private constructor
    }

    public static Singleton getInstance() { // 2. Global access point
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}