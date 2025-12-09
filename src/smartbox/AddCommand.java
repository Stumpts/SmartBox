package smartbox;

import mvc.Command;
import mvc.Model;

import javax.swing.*;

public class AddCommand extends Command {
    public AddCommand(Model m) {
        super(m);
    }

    public void execute() throws Exception {
        String input = JOptionPane.showInputDialog(null, "Component Name?");
        Container cont = (Container) model;
        cont.addComponent(input);
    }
}
