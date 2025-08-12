package com.ContactBooking;

import com.ContactBooking.Controller.ContactController;
import javafx.application.Application;
import javafx.stage.Stage;
import com.ContactBooking.View.ContactView;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args); // This starts the JavaFX application lifecycle
    }

    @Override
    public void start(Stage stage) {
        ContactController controller = new ContactController();
        ContactView view = new ContactView(controller);

        // The ContactView class should be responsible for setting up the scene
        view.start(stage);

        stage.show(); // Very important to display the window
    }
}
