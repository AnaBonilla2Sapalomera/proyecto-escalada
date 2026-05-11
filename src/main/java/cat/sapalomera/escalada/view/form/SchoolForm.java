package cat.sapalomera.escalada.view.form;

import cat.sapalomera.escalada.model.entity.School;
import cat.sapalomera.escalada.model.enums.Popularity;
import cat.sapalomera.escalada.util.FormUtils;

import java.util.List;

public class SchoolForm {
    private final FormUtils formUtils;

    public SchoolForm(FormUtils formUtils) {
        this.formUtils = formUtils;
    }

    public School create() {
        var name = formUtils.askStringRequired("Nombre de la escuela: ");
        var location = formUtils.askStringRequired("Localización de la escuela: ");
        var accessInstructions = formUtils.askStringRequired("Instrucciones de acceso: ");

        var rankPopularity = List.of(Popularity.HIGH, Popularity.MEDIUM, Popularity.LOW);
        var popularity = formUtils.askListOptions("Introduce la popularidad: ", rankPopularity);

        return new School(0, name, location, accessInstructions, popularity);
    }

    // permite editar el nombre, instrucciones de acceso y popularidad
    public School modify(School school) {
        var name = formUtils.askStringOrDefault("Nombre de la escuela: ", school.getName()).trim();

        var accessInstructions = formUtils
                .askStringOrDefault("Instrucciones de acceso: ", school.getAccessInstructions()).trim();

        var rankPopularity = List.of(Popularity.HIGH, Popularity.MEDIUM, Popularity.LOW);
        var popularity = formUtils.askListOptions(
                String.format("Introduce la popularidad: [%s] ", school.getPopularity()), rankPopularity);

        return new School(school.getId(), name, school.getLocation(), accessInstructions, popularity);
    }
}
