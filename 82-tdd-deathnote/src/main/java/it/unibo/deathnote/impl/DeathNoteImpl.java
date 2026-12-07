package it.unibo.deathnote.impl;

import it.unibo.deathnote.api.DeathNote;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Implementation of DeathNote interface.
 */
public class DeathNoteImpl implements DeathNote {
    private static final long TIME_1 = 40;
    private static final long TIME_2 = 6040;

    private final Map<String, Death> deathNote;
    private String lastNameWritten;
    private long time;

    /**
     * Constructor.
     */
    public DeathNoteImpl() {
        this.deathNote = new HashMap<>();
        this.lastNameWritten = null;
        this.time = 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getRule(final int ruleNumber) {
        if (ruleNumber < 1 || ruleNumber > RULES.size()) {
            throw new IllegalArgumentException("This rule does not exist!");
        }
        return RULES.get(ruleNumber - 1);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void writeName(final String name) {
        if (!isNameWritten(Objects.requireNonNull(name))) {
            this.deathNote.put(name, new Death());
            this.lastNameWritten = name;
            this.time = System.currentTimeMillis();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean writeDeathCause(final String cause) {
        if (this.deathNote.isEmpty() || Objects.isNull(cause)) {
            throw new IllegalStateException("There is no name written in this DeathNote or the cause is null!");
        }
        if (System.currentTimeMillis() - this.time <= TIME_1) {

            this.deathNote.get(this.lastNameWritten).setCause(cause);
            this.time = System.currentTimeMillis();
            return true;
        }
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean writeDetails(final String details) {
        if (this.deathNote.isEmpty() || Objects.isNull(details)) {
            throw new IllegalStateException("There is no name written in this DeathNote or the details are null!");
        }
        if (System.currentTimeMillis() - this.time <= TIME_2) {
            this.deathNote.get(this.lastNameWritten).setDetails(details);
            return true;
        }
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDeathCause(final String name) {
        if (!this.deathNote.containsKey(name)) {
            throw new IllegalArgumentException("The provider name is not written in this DeathNote!");
        }
        return this.deathNote.get(name).getCause();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDeathDetails(final String name) {
        if (!this.deathNote.containsKey(name)) {
            throw new IllegalArgumentException("The provider name is not written in this DeathNote!");
        }
        return this.deathNote.get(name).getDetails();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isNameWritten(final String name) {
        return this.deathNote.containsKey(name);
    }

    private static class Death {
        private static final String CAUSE = "heart attack";
        private static final String DETAILS = "";

        private String cause;
        private String details;

        Death() {
            this.cause = CAUSE;
            this.details = DETAILS;
        }

        private void setCause(final String cause) {
            this.cause = cause;
        }

        private String getCause() {
            return this.cause;
        }

        private void setDetails(final String details) {
            this.details = details;
        }

        private String getDetails() {
            return this.details;
        }
    }
}
