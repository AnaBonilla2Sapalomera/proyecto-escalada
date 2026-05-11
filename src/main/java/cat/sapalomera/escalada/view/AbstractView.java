package cat.sapalomera.escalada.view;

import cat.sapalomera.escalada.util.FormUtils;
import org.jline.prompt.PrompterFactory;
import org.jline.terminal.Terminal;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public abstract class AbstractView {
    protected final Terminal terminal;
    protected final FormUtils formUtils;

    protected AbstractView(Terminal terminal) {
        this.terminal = terminal;
        this.formUtils = new FormUtils(terminal);
    }

    protected String showMenu(String message, List<MenuItem> items) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        var listPrompt = builder.createListPrompt()
                .name("option").message(message);

        for (var item : items) {
            listPrompt.newItem(item.id()).text(item.text()).add();
        }

        listPrompt.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            return result.get("option").getDisplayResult();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected <T> Optional<T> selectEntityFromList(
            List<T> items,
            String message,
            String emptyMessage,
            Function<T, String> displayFunction,
            Function<T, Long> idFunction) {
        if (items.isEmpty()) {
            formUtils.showMessage(emptyMessage);
            return Optional.empty();
        }

        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        var listPrompt = builder.createListPrompt()
                .name("selection").message(message);

        for (var item : items) {
            var id = String.valueOf(idFunction.apply(item));
            var text = displayFunction.apply(item);

            listPrompt.newItem(id).text(text).add();
        }

        listPrompt.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            var id = Long.parseLong(result.get("selection").getDisplayResult());
            return items.stream().filter(item -> idFunction.apply(item).equals(id)).findFirst();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void showFormCancelledMessage() {
        formUtils.showMessage("Formulario cancelado.");
    }

    protected boolean askDeleteConfirmation(String message) {
        return formUtils.askYesNo(message);
    }

    public record MenuItem(String id, String text) {
    }
}
