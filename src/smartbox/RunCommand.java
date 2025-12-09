package smartbox;

import mvc.Command;
import mvc.Model;

import javax.swing.*;

public class RunCommand extends Command {
    public RunCommand(Model m) {
        super(m);
    }

    public void execute() throws Exception {
        String input = JOptionPane.showInputDialog(null, "Component Name?");
        Container cont = (Container) model;
        cont.launch(input);
    }


}
