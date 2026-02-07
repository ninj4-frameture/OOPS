class Counter {
    // static variable
    static int number = 20;

    // try to increase the number by 1
    void increment() {
        number = number + 5;
    }

    public static void main(String[] args) {
        // create 3 objects
        Counter obj1 = new Counter();
        Counter obj2 = new Counter();
        Counter obj3 = new Counter();
        // execute my method 3 times
        obj1.increment();
        obj2.increment();
        obj3.increment();
        // run all the objects
        System.out.println(obj1.number);
        System.out.println(obj2.number);
        System.out.println(obj3.number);
    }
}