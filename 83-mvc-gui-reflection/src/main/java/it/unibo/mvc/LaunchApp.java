package it.unibo.mvc;

import java.lang.reflect.InvocationTargetException;

import it.unibo.mvc.api.DrawNumberController;
import it.unibo.mvc.api.DrawNumberView;
import it.unibo.mvc.controller.DrawNumberControllerImpl;
import it.unibo.mvc.model.DrawNumberImpl;

/**
 * Application entry-point.
 */
public final class LaunchApp {
    private static final int VIEW_REPLICAS = 3;

    private LaunchApp() {
    }

    /**
     * Runs the application.
     *
     * @throws ClassNotFoundException    if the fetches class does not exist
     * @throws NoSuchMethodExceptionj    if the 0-ary constructor do not exist
     * @throws InvocationTargetException if the constructor throws exceptions
     * @throws InstantiationException    if the constructor throws exceptions
     * @throws IllegalAccessException    in case of reflection issues
     * @throws IllegalArgumentException  in case of reflection issues
     */
    public static void main() {
        final var model = new DrawNumberImpl();
        final DrawNumberController app = new DrawNumberControllerImpl(model);
        for (int i = 0; i < VIEW_REPLICAS; i++) {
            try {
                app.addView(
                        Class.forName("it.unibo.mvc.view.DrawNumberStandardOutputView").asSubclass(DrawNumberView.class)
                                .getConstructor().newInstance());
                app.addView(Class.forName("it.unibo.mvc.view.DrawNumberSwingView").asSubclass(DrawNumberView.class)
                        .getConstructor().newInstance());
            } catch (ClassNotFoundException | NoSuchMethodException | InvocationTargetException | InstantiationException
                    | IllegalAccessException | IllegalArgumentException e) {
                IO.println("ciao");
            }
        }
    }
}
