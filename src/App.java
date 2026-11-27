import main.model.Model;
import main.ui.UserInterface;

public class App {
    public static void main(String[] args) {
        Model model = new Model();
        UserInterface userInterface = new UserInterface(model);

        userInterface.start();
    }
}
