import Bread.*;
import Jam.*;
public class Client {
    public void BreadWithJam() {
        Jam strawberryjam=new StrawberryJam();
        Bread BreadwithStrawberryJam=new WhiteBread(strawberryjam);
        BreadwithStrawberryJam.serve();
    }
}
