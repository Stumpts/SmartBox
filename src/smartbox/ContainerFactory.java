package smartbox;

import mvc.AppFactory;
import mvc.Command;
import mvc.Model;
import mvc.View;

public class ContainerFactory implements AppFactory {
    public Model makeModel() { return new Container(); }

    public View makeView(Model m) {
        return new ContainerView((Container)m);
    }

    public String getTitle() {
        return "SmartBox";
    }

    public String[] getHelp() {
        return new String[] {"Run Some Components"};
    }

    public String about() {
        return "SmartBox version 1.0, Nicholas Pang";
    }

    public String[] getEditCommands() {
        return new String[] {"Add" , "Rem" , "Run"};
    }

    public Command makeEditCommand(Model m, String s, Object source) {
        if (s == "Add") {
            return new AddCommand(m);
        }
        if (s == "Rem") {
            return new RemCommand(m);
        }
        if (s == "Run") {
            return new RunCommand(m);
        }
        return null;
    }

}
