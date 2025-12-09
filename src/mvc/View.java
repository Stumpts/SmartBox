package mvc;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class View extends JPanel implements Subscriber {
    public Model model = null;
    public View (Model m) {
        this.model = m;
        model.subscribe(this);
    }

    public void setModel(Model m) {
        model.unsubscribe(this);
        this.model = m;
        m.subscribe(this);
        repaint();
    }

    // TODO When a new model is created, either by choosing New or Open from the File menu, the view needs to remove itself as a subscriber from the old model and add itself as a property subscriber to the new model.

}
