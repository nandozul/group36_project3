import java.util.List;
import java.util.ArrayList;

import jexer.TAction;
import jexer.TApplication;
import jexer.TLabel;
import jexer.TList;
import jexer.TMessageBox;
import jexer.TWindow;
import jexer.TInputBox;

/**
 * A Jexer text-user-interface view for the tournament. A sibling to
 * ConsoleView: both implement TournamentListener, and the model does not know
 * which one is attached.
 *
 * Unlike ConsoleView, this view is not driven by TournamentController. Jexer
 * owns the event loop, so button handlers call the model directly and catch
 * the same exceptions the controller would have caught.
 *
 * @author Tanvi Bhat & Megan Ochoa
 * @version 2026.11.12
 */
public class JexerView extends TWindow implements TournamentListener {

    private static final int Value_Width = 28;
    private static final int Summary_Matches = 5;
    private final Tournament model;

    // Widgets whose contents change as the tournament runs. Held as fields so
    // the listener callbacks can refresh them.
    private TLabel championLabel;
    private TLabel matchCountLabel;
    private TList queueList;
    private TList historyList;

    /**
     * Builds the window and its widgets.
     *
     * @param app   the Jexer application this window belongs to
     * @param model the tournament to display
     */
    public JexerView(TApplication app, Tournament model) {
        super(app, "King of the Ring", 0, 0, 78, 22);
        this.model = model;

        buildStatusPanel();
        buildQueuePanel();
        buildHistoryPanel();
        buildButtons();

        refresh();
    }

    // ---------- layout ----------

    /**
     * Creates the champion and match-count labels across the top.
     */
    private void buildStatusPanel() {
        // TODO
        addLabel("Champion:", 1, 1); 
        championLabel = addLabel(pad(""), 12, 1);
        
        
        addLabel("Matches played:", 44, 1);
        matchCountLabel = addLabel(pad(""), 60, 1);
        // addLabel(...) for a "Champion:" caption, then assign championLabel
        // to a second addLabel(...) holding the value, so you can retarget its
        // text later with championLabel.setLabel(String).
        //
        // Same pattern for matchCountLabel.
        //
        // Jexer coordinates are character cells, not pixels, and are relative
        // to the window's interior. Row 1 is just under the title bar.
    }

    /**
     * Creates the waiting-queue list on the left.
     */
    private void buildQueuePanel() {
        // TODO
        addLabel("Next up", 1, 3);
        queueList = addList(new ArrayList<String>(), 1, 4, 36, 10);
        // queueList = addList(new ArrayList<String>(), x, y, width, height);
        // Front of the line is index 0, matching model.getQueueOrder().
    }

    /**
     * Creates the match-history list on the right.
     */
    private void buildHistoryPanel() {
        // TODO
        addLabel("Match history", 39, 3);
        historyList = addList(new ArrayList<String>(), 39, 4, 36, 10);
        // historyList = addList(...) alongside queueList.
    }

    /**
     * Creates the action buttons along the bottom.
     */
    private void buildButtons() {
        // TODO -- four buttons. The TAction pattern is:
        addButton("&Add", 1, 16, new TAction() {
            public void DO() {
                onAddPlayer();
            }
        });
        
        addButton("&Start", 10, 16, new TAction() {
            public void DO() {
                onStart();
            }
        });
        
        addButton("&Fight", 20, 16, new TAction() {
            public void DO() {
                onPlayMatch();
            }
        });
        
        addButton("&Leaderboard", 30, 16, new TAction() {
            public void DO() {
                onLeaderboard();
            }
        });
        
        addButton("&Quit", 48, 16, new TAction() {
            public void DO() {
                onQuit();
            }
        });
    }
        //
        // addButton("&Add", x, y, new TAction() {
        //     public void DO() {
        //         onAddPlayer();
        //     }
        // });
        //
        // The ampersand marks the keyboard shortcut letter. Wire them to
        // onAddPlayer, onStart, onPlayMatch, and onQuit below.

    // ---------- actions (what the controller used to do) ----------

    /**
     * Prompts for a name and adds a player.
     */
    private void onAddPlayer() {
        // TODO
        TInputBox box = inputBox("Add Challenger", "Name:");
        String name = box.getText();
        try {
            model.addPlayer(name);
        }
        catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }
        
        // 1. Get a name. inputBox("Add Challenger", "Name:") returns a
        //    TInputBox; read its getText().
        // 2. Call model.addPlayer(name) inside a try block.
        // 3. Catch IllegalArgumentException and call showError(e.getMessage()).
        //    The model throws for blank, too-long, and duplicate names -- the
        //    same three cases ConsoleView re-prompts on.
        //
        // You do not need to refresh here: addPlayer notifies listeners, and
        // onPlayerAdded below does the refresh.
    

    /**
     * Starts the tournament.
     */
    private void onStart() {
        try {
            model.startTournament();
        }
        catch (IllegalStateException e) {
            showError(e.getMessage());
        }
        // TODO -- model.startTournament() in a try block.
        // Catch IllegalStateException (fewer than 2 players, already started)
        // and showError.
    }

    /**
     * Plays one match.
     */
    private void onPlayMatch() {
        try {
            model.playMatch();
        }
        catch (IllegalStateException e) {
            showError(e.getMessage());
        }
        // TODO -- model.playMatch() in a try block.
        // Catch IllegalStateException (not started) and showError.
    }
    
    /**
     * Shows the leaderboard in a message box. Read-only: it never changes the model.
     */
    private void onLeaderboard() {
        messageBox("Leaderboard", buildLeaderboard(), TMessageBox.Type.OK);
    }
    
    private String buildLeaderboard() {
        List<PlayerRecord> board = model.getLeaderboard();
        if (board.isEmpty()) {
            return "(no players yet)";
        }
        String champ = model.getChampion();
        StringBuilder sb = new StringBuilder();
        int rank = 1;
        for (PlayerRecord r : board) {
            String mark = r.getName().equals(champ) ? " *" : "";
            sb.append(rank).append(". ").append(r.getName()).append(mark)
                .append("  W:").append(r.getWins())
                .append("  L:").append(r.getLosses())
                .append("  Streak:").append(r.getCurrentStreak()).append('\n');
            rank++;
        }
        if (champ != null) {
            sb.append("* current champion");
        }
        return sb.toString();
    }

    /**
     * Closes the window.
     */
    private void onQuit() {
        messageBox("Final summary", buildSummary(), TMessageBox.Type.OK);
        close(); // TODO -- close();
    }
    
    private String buildSummary() {
        if (!model.isStarted()) {
            return "The tournament never started.";
        }
        StringBuilder sb = new StringBuilder();
        String title = model.getChampionTitle();
        sb.append("Final champion: ").append(model.getChampion()).append('\n');
        if (title != null) {
            sb.append("Title: ").append(title).append('\n');
        }
        sb.append("Matches played: ").append(model.getMatchCount()).append('\n');

        List<MatchResult> history = model.getHistory();
        int from = Math.max(0, history.size() - Summary_Matches);
        for (int i = from; i < history.size(); i++) {
            MatchResult r = history.get(i);
            sb.append(r.getMatchNumber()).append(". ").append(r.getWinnerName())
                .append(" beat ").append(r.getLoserName()).append('\n');
        }
        return sb.toString();
    }

    // ---------- TournamentListener ----------

    @Override
    public void onPlayerAdded(String name) {
        refresh();
    }

    @Override
    public void onTournamentStarted(String championName) {
        refresh();
    }

    @Override
    public void onMatchPlayed(MatchResult result) {
        refresh();
    }

    // ---------- display ----------

    /**
     * Repaints every widget from the model's current state. Read-only: this
     * method must never change model state.
     */
    private void refresh() {
        // TODO
        String champion = model.getChampion();
        championLabel.setLabel(pad(champion == null ? "(not started)" : champion));
        matchCountLabel.setLabel(pad(Integer.toString(model.getMatchCount())));
        
        queueList.setList(new ArrayList<String>(model.getQueueOrder()));
        List<String> lines = new ArrayList<String>();
        for (MatchResult r : model.getHistory()) {
            lines.add(r.getMatchNumber() + ". " + r.getWinnerName() + " beat " + r.getLoserName());
        }
        historyList.setList(lines);
        // championLabel  -- model.getChampion(), or "(not started)" when null.
        // matchCountLabel -- model.getMatchCount().
        // queueList      -- model.getQueueOrder(), via setList(...).
        // historyList    -- model.getHistory(), each MatchResult through
        //                   toString(), newest last.
        //
        // getQueueOrder() and getHistory() both return unmodifiable lists, so
        // copy into a new ArrayList before handing them to setList.
    }
    
    private String pad(String text) {
        return String.format("%-" + Value_Width + "s", text);
    }

    /**
     * Shows an error in a modal box.
     *
     * @param message the message to display
     */
    private void showError(String message) {
        messageBox("Error", message, TMessageBox.Type.OK);
    }
}
