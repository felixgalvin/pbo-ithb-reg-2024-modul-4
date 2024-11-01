package Main;

import java.util.ArrayList;
import Model.classes.*;
import Controller.Dummy;
import View.Show;

public class Main {
    public static void main(String[] args) {
        ArrayList<User> user = Dummy.dataUser();
        Show.showMenu(user);
    }
}
