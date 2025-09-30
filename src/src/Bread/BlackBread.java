package Bread;

import Jam.Jam;

public class BlackBread extends Bread{
    public BlackBread(Jam jam) {
        super(jam, "BlackBread");
    }
    @Override
    public void serve() {
        System.out.println(breadType + " toast with " +
                jam.getType().toLowerCase());
    }
}
