/*
  Build: javac Bottle.java
  Run: java -ea Bottle
*/

public class Bottle {
    double capacity;
    double filled;

    public Bottle(double cap) {
        capacity = cap;
        filled = cap;
    }

    public double updateAmount(double take) {
        filled -= take;
        if(filled < 0.25 * capacity)
            filled = capacity;
        return filled;
    }

    public static void main(String[] args) {
        double amt;

        Bottle water = new Bottle(1000.0);
        amt = water.updateAmount(400.0);
        assert amt == 600.0;
        amt = water.updateAmount(100.0);
        assert amt == 500.0;
        amt = water.updateAmount(300.0);
        assert amt == 1000.0;

        Bottle shampoo = new Bottle(40.0);
        amt = shampoo.updateAmount(30.0);
        assert amt == 10.0;
        amt = shampoo.updateAmount(1.0);
        assert amt == 40.0;
    }
}
