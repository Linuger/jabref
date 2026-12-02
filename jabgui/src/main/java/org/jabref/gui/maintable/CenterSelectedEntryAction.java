package org.jabref.gui.maintable;

import java.util.Optional;
import java.util.function.Supplier;

import org.jabref.gui.LibraryTab;
import org.jabref.gui.StateManager;
import org.jabref.gui.actions.ActionHelper;
import org.jabref.gui.actions.SimpleCommand;

public class CenterSelectedEntryAction extends SimpleCommand {
    private final Supplier<LibraryTab> tabSupplier;

    public CenterSelectedEntryAction(Supplier<LibraryTab> tabSupplier, StateManager stateManager) {
        this.tabSupplier = tabSupplier;
        this.executable.bind(ActionHelper.needsEntriesSelected(stateManager));
    }

    @Override
    public void execute() {
        Optional.ofNullable(tabSupplier.get()).ifPresent(tab -> tab.getMainTable().centerSelectedEntry());
    }
}
