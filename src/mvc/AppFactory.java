package mvc;

public interface AppFactory {
    default Model makeModel() {
        Model model = new Model();
        return model;
    }

    default View makeView (Model m){
        View view = new View(m);
        return view;
    }

    default String getTitle() {
        return "Title String";
    }

    default String[] getHelp() {
        return new String[] {"String Array"};
    }

    default String about() {
        return "About String";
    }

    default String[] getEditCommands() {
        return new String[] {"String Edit Array"};
    }

    //SimStation
    default Command makeEditCommand(Model m, String s, Object source) { return new Command(m); }

    //Smartbox
    //default Command makeEditCommand(Model m, String s) { return new Command(m); }



}
