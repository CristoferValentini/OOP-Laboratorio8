package it.unibo.mvc.view;

import it.unibo.mvc.api.DrawNumberController;
import it.unibo.mvc.api.DrawNumberView;
import it.unibo.mvc.api.DrawResult;

/**
 * DrawNumberStandardOutputView.
 */
public final class DrawNumberStandardOutputView implements DrawNumberView {

    /**
     * {@inheritDoc}
     */
    @Override
    public void setController(final DrawNumberController observer) {
        // stdout implementation requires an empty setController() method.
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void start() {
        // stdout implementation requires an empty start() method.
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void result(final DrawResult res) {
        IO.println(res);
    }
}
