package it.unibo.deathnote;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.unibo.deathnote.api.DeathNote;
import it.unibo.deathnote.impl.DeathNoteImpl;

class TestDeathNoteImpl {
    private static final String NAME_1 = "Lucia";
    private static final String NAME_2 = "Cristofer";
    private static final String CAUSE_OF_DEATH_1 = "heart attack";
    private static final String CAUSE_OF_DEATH_2 = "karting accident";
    private static final long SLEEP_1 = 100;
    private static final String DEATH_DETAILS_1 = "ran for too long";
    private static final String DEATH_DETAILS_2 = "the impact was fatal";
    private static final long SLEEP_2 = 6100;
    private DeathNote deathNote;

    @BeforeEach
    void setUp() {
        this.deathNote = new DeathNoteImpl();
    }

    @Test
    void testGettingNonExistingRules() {
        final var firstException = assertThrows(IllegalArgumentException.class, () -> {
            this.deathNote.getRule(0);
        }, "Rule number 0 does not exist in the DeathNote rules.");
        assertNotNull(firstException.getMessage());
        assertFalse(firstException.getMessage().isBlank());
        final var secondException = assertThrows(IllegalArgumentException.class, () -> {
            this.deathNote.getRule(-1);
        }, "Negative number rules do not exist in the DeathNote rules.");
        assertNotNull(secondException.getMessage());
        assertFalse(secondException.getMessage().isBlank());
        final var thirdException = assertThrows(IllegalArgumentException.class, () -> {
            this.deathNote.getRule(DeathNote.RULES.size() + 1);
        }, "Any rule above rule number " + DeathNote.RULES.size() + " does not exist in the DeathNoteRules");
        assertNotNull(thirdException.getMessage());
        assertFalse(thirdException.getMessage().isBlank());
    }

    @Test
    void testNoRuleIsEmptyOrNull() {
        for (int i = 1; i <= DeathNote.RULES.size(); i++) {
            final var rule = this.deathNote.getRule(i);
            assertNotNull(rule, "Rule number " + i + " is null.");
            assertFalse(rule.isBlank());
        }
    }

    @Test
    void testHumanNameWrittenWillEventuallyDie() {
        assertFalse(this.deathNote.isNameWritten(NAME_1));
        this.deathNote.writeName(NAME_1);
        assertTrue(this.deathNote.isNameWritten(NAME_1));
        assertFalse(this.deathNote.isNameWritten(NAME_2));
        assertFalse(this.deathNote.isNameWritten(""));
    }

    @Test
    void testCauseOfDeath() throws InterruptedException {
        assertThrows(IllegalStateException.class, () -> {
            this.deathNote.writeDeathCause(CAUSE_OF_DEATH_2);
        }, "Trying to write a cause of death before writing a name.");
        assertFalse(this.deathNote.isNameWritten(NAME_1));
        this.deathNote.writeName(NAME_1);
        assertTrue(this.deathNote.isNameWritten(NAME_1));
        assertEquals(CAUSE_OF_DEATH_1, this.deathNote.getDeathCause(NAME_1));
        assertFalse(this.deathNote.isNameWritten(NAME_2));
        this.deathNote.writeName(NAME_2);
        assertTrue(this.deathNote.isNameWritten(NAME_2));
        assertTrue(this.deathNote.writeDeathCause(CAUSE_OF_DEATH_2));
        assertEquals(CAUSE_OF_DEATH_2, this.deathNote.getDeathCause(NAME_2));
        Thread.sleep(SLEEP_1);
        assertFalse(this.deathNote.writeDeathCause(CAUSE_OF_DEATH_1));
        assertNotEquals(CAUSE_OF_DEATH_1, this.deathNote.getDeathCause(NAME_2));
    }

    @Test
    void testDeathDetails() throws InterruptedException {
        assertThrows(IllegalStateException.class, () -> {
            this.deathNote.writeDetails(DEATH_DETAILS_1);
        }, "Trying to write death details before writing a name.");
        assertFalse(this.deathNote.isNameWritten(NAME_1));
        this.deathNote.writeName(NAME_1);
        assertTrue(this.deathNote.getDeathDetails(NAME_1).isEmpty());
        this.deathNote.writeDeathCause(CAUSE_OF_DEATH_1);
        assertTrue(this.deathNote.writeDetails(DEATH_DETAILS_1));
        assertEquals(DEATH_DETAILS_1, this.deathNote.getDeathDetails(NAME_1));
        assertFalse(this.deathNote.isNameWritten(NAME_2));
        this.deathNote.writeName(NAME_2);
        Thread.sleep(SLEEP_2);
        assertFalse(this.deathNote.writeDetails(DEATH_DETAILS_2));
        assertNotEquals(DEATH_DETAILS_2, this.deathNote.getDeathDetails(NAME_2));
    }
}
