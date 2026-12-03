import java.util.Random;

import jexer.TApplication;

/**
 * Entry point for the Jexer text-user-interface version of King of the Ring.
 * A sibling to Main, which launches the console version. Both wire the same
 * model to a different view.
 *
 * Keep this out of the branch you submit for the course -- it depends on the
 * Jexer jar, which Web-CAT will not have.
 *
 * @author Tanvi Bhat & Megan Ochoa
 * @version 2026.11.12
 */
public class JexerMain {

    /**
     * Builds the model, attaches the Jexer view, and starts the event loop.
     *
     * @param args unused
     * @throws Exception if the terminal cannot be initialized
     */
    public static void main(String[] args) throws Exception {
        Tournament model = new Tournament(new Random());

        TApplication app = new TApplication(TApplication.BackendType.SWING);

        JexerView view = new JexerView(app, model);
        model.addListener(view);

        app.run();
    }
}
