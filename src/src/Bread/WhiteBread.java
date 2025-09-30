package Bread;

import Jam.Jam;

public class WhiteBread extends Bread {
    public WhiteBread(Jam jam) {
        super(jam, "WhiteBread");
    }
    @Override
    public void serve() {
        System.out.println(breadType + " toast with " +
                jam.getType().toLowerCase());
    }
}
