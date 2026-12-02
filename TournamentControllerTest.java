import java.util.Random;
import java.util.Scanner;
import student.TestCase;

/**
 * Tests the TournamentController by feeding it scripted input through a Scanner,
 * then checking the model's state afterward.
 *
 * @author Fernando Zuniga Leon
 * @version 2026.11.18
 */
public class TournamentControllerTest extends TestCase {

    private Tournament model;

    /**
     * Creates a tournament with a fixed seed before each test.
     */
    public void setUp() {
        model = new Tournament(new Random(42));
    }

    /**
     * Builds a controller whose view reads from the given text.
     *
     * @param input the lines the user would type
     * @return the controller
     */
    private TournamentController controllerFor(String input) {
        ConsoleView view = new ConsoleView(model, new Scanner(input));
        model.addListener(view);
        return new TournamentController(model, view);
    }

    /**
     * Tests a normal run: add players, start, play two matches, quit.
     */
    public void testNormalRun() {
        controllerFor("1\nHawkeye\n1\nThor\n1\nIron Man\n2\n3\n3\n6\n").run();

        assertEquals(3, model.getRosterSize());
        assertTrue(model.isStarted());
        assertEquals(2, model.getMatchCount());
        assertEquals(2, model.getQueueOrder().size());
    }

    /**
     * Tests that non-numeric and out-of-range menu choices are ignored.
     */
    public void testBadMenuChoices() {
        controllerFor("abc\n\n9\n-1\n6\n").run();

        assertEquals(0, model.getRosterSize());
        assertFalse(model.isStarted());
    }

    /**
     * Tests that blank, too-long, and duplicate names re-prompt until a valid name is given.
     */
    public void testBadNamesReprompt() {
        String longName = "";
        for (int i = 0; i < 51; i++) {
            longName += "A";
        }
        controllerFor("1\nThor\n1\n   \n" + longName + "\nthor\nLoki\n6\n").run();

        assertEquals(2, model.getRosterSize());
        assertEquals("Thor", model.getQueueOrder().get(0));
        assertEquals("Loki", model.getQueueOrder().get(1));
    }

    /**
     * Tests that starting with one player and playing before starting are both rejected.
     */
    public void testStartAndPlayErrors() {
        controllerFor("3\n1\nThor\n2\n3\n6\n").run();

        assertFalse(model.isStarted());
        assertEquals(0, model.getMatchCount());
    }

    /**
     * Tests that starting twice does not change the champion.
     */
    public void testStartTwice() {
        controllerFor("1\nThor\n1\nLoki\n2\n2\n6\n").run();

        assertTrue(model.isStarted());
        assertEquals("Thor", model.getChampion());
    }

    /**
     * Tests that running out of input at the menu quits cleanly.
     */
    public void testEndOfInputAtMenu() {
        TournamentController controller = controllerFor("1\nThor\n");
        controller.run();

        assertEquals(1, model.getRosterSize());
    }

    /**
     * Tests that running out of input while entering a name quits cleanly.
     */
    public void testEndOfInputAtNamePrompt() {
        controllerFor("1\n").run();

        assertEquals(0, model.getRosterSize());
    }

    /**
     * Tests that the leaderboard option is reachable and changes no state.
     */
    public void testLeaderboardOption() {
        controllerFor("1\nThor\n1\nLoki\n2\n3\n5\n6\n").run();

        assertEquals(2, model.getRosterSize());
        assertEquals(1, model.getMatchCount());
        assertEquals(1, model.getQueueOrder().size());
        assertEquals(2, model.getLeaderboard().size());
    }

    /**
     * Tests the leaderboard option before anyone has joined.
     */
    public void testLeaderboardOptionEmpty() {
        controllerFor("5\n6\n").run();

        assertEquals(0, model.getRosterSize());
        assertFalse(model.isStarted());
    }

    /**
     * Tests that 6 is now quit and 7 is out of range.
     */
    public void testQuitIsSix() {
        controllerFor("7\n6\n1\nThor\n").run();

        assertEquals(0, model.getRosterSize());
    }

    /**
     * Tests that adding a player works when handleChoice is called outside the main loop.
     */
    public void testAddPlayerOutsideLoop() {
        TournamentController controller = controllerFor("Thor\n");
        controller.handleChoice("1");

        assertEquals(1, model.getRosterSize());
    }

    /**
     * Tests that handleChoice works on its own, outside the main loop.
     */
    public void testHandleChoiceDirectly() {
        TournamentController controller = controllerFor("");
        controller.handleChoice("4");
        controller.handleChoice("not a number");

        assertFalse(model.isStarted());
    }
}