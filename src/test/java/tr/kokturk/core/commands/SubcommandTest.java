package tr.kokturk.core.commands;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class SubcommandTest {

    @Test
    void noArgumentShowsHelp() {
        assertEquals(Optional.of(Subcommand.HELP), Subcommand.parse(new String[0]));
    }

    @Test
    void acceptsTurkishAndUpperCase() {
        assertEquals(Optional.of(Subcommand.HELP), Subcommand.parse(new String[] {"yardım"}));
        assertEquals(Optional.of(Subcommand.HELP), Subcommand.parse(new String[] {"YARDIM"}));
    }

    @Test
    void unknownIsEmpty() {
        assertTrue(Subcommand.parse(new String[] {"yok"}).isEmpty());
    }

    @Test
    void hidesAdminCommandsFromPlayers() {
        assertEquals(List.of(), Subcommand.suggestions("ye", false));
        assertEquals(List.of("yenile"), Subcommand.suggestions("ye", true));
    }
}
