package cat.sapalomera.view.form;

import cat.sapalomera.model.entity.School;
import cat.sapalomera.model.enums.Popularity;
import cat.sapalomera.util.FormUtils;
import org.jline.reader.LineReaderBuilder;

import java.util.List;
import java.util.Map;

public class SchoolForm {
    private final FormUtils formUtils;

    public SchoolForm(FormUtils formUtils) {
        this.formUtils = formUtils;
    }

    public School show() {
        var name = formUtils.askStringRequired("Nombre de la escuela: ");
        var location = formUtils.askStringRequired("Localización de la escuela: ");
        var accessInstructions = formUtils.askStringRequired("Instrucciones de acceso: ");

        var rankPopularity = List.of(Popularity.HIGH, Popularity.MEDIUM, Popularity.LOW);
        var popularity = formUtils.askListOptions("Introduce la popularidad: ", rankPopularity);

        return new School(
                0,
                name,
                location,
                accessInstructions,
                popularity
        );
    }

    public School modify(School school) {
            var id = school.getId();

            var name = formUtils.askStringOrDefault("Nombre de la escuela: ", school.getName()).trim();

            var location = formUtils.askStringOrDefault("Localizacion de la escuela: ", school.getLocation()).trim();
            var accessInstructions = formUtils.askStringOrDefault("Instrucciones de acceso: ", school.getAccessInstructions()).trim();

            var rankPopularity = List.of(Popularity.HIGH, Popularity.MEDIUM, Popularity.LOW);
            var popularity = formUtils.askListOptions(String.format("Introduce la popularidad: [%s] ", school.getPopularity()), rankPopularity);

            return new School(
                    id,
                    name,
                    location,
                    accessInstructions,
                    popularity
            );

    }
}
