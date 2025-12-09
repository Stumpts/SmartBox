package smartbox;
import java.awt.GridLayout;
import java.beans.PropertyChangeEvent;

import javax.swing.*;
import mvc.*;

public class ContainerPanel extends AppPanel {
    java.awt.List components;

    private JButton add;
    private JButton rem;
    private JButton run;

    public ContainerPanel(ContainerFactory factory) {
        super(factory);
        // set up controls
        controlPanel.setLayout(new GridLayout(3, 3));
        JPanel p = new JPanel();

        add = new JButton("Add");
        add.addActionListener(this);
        p = new JPanel();
        p.add(add);
        controlPanel.add(p);

        rem = new JButton("Rem");
        rem.addActionListener(this);
        p = new JPanel();
        p.add(rem);
        controlPanel.add(p);

        run = new JButton("Run");
        run.addActionListener(this);
        p = new JPanel();
        p.add(run);
        controlPanel.add(p);
    }

    // this override needed to re-initialize component fields table:
    public void setModel(Model m) {
        super.setModel(m);
        ((Container) m).initContainer(); // restore fields of components
    }

    public static void main(String[] args) {
        AppPanel panel = new ContainerPanel(new ContainerFactory());
        panel.display();
    }
}