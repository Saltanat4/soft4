package Bread;
import Jam.Jam;
public abstract class Bread {
    protected Jam jam;
    protected String breadType;
    protected Bread(Jam jam, String breadType) {
        this.jam = jam;
        this.breadType = breadType;
    }
    public abstract void serve();
}
