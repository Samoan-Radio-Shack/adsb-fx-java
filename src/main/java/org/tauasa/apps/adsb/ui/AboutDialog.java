package org.tauasa.apps.adsb.ui;

import javafx.application.HostServices;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

/** Help > About: the icon, name, version, license, copyright and project link, in a modal window. */
final class AboutDialog {

    private AboutDialog() {
    }

    static void show(Window owner, HostServices hostServices) {
        Stage dialog = new Stage();
        dialog.initOwner(owner);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setResizable(false);
        dialog.setTitle("About " + AppInfo.NAME);
        if (owner instanceof Stage stage) {
            dialog.getIcons().setAll(stage.getIcons());
        }

        ImageView icon = new ImageView(new Image(
                AboutDialog.class.getResource("/org/tauasa/apps/adsb/icons/icon-256.png").toExternalForm()));
        icon.setFitWidth(96);
        icon.setFitHeight(96);
        icon.setSmooth(true);

        Hyperlink link = new Hyperlink("GitHub project");
        link.getStyleClass().add("about-link");
        link.setTooltip(new Tooltip(AppInfo.REPO_URL));
        link.setOnAction(e -> hostServices.showDocument(AppInfo.REPO_URL));

        Hyperlink copyright = new Hyperlink(AppInfo.COPYRIGHT);
        copyright.getStyleClass().add("about-link");
        copyright.setTooltip(new Tooltip(AppInfo.AUTHOR_URL));
        copyright.setOnAction(e -> hostServices.showDocument(AppInfo.AUTHOR_URL));

        Button close = new Button("Close");
        close.setDefaultButton(true);
        close.setCancelButton(true);   // Esc closes it too
        close.setOnAction(e -> dialog.close());

        VBox root = new VBox(6,
                icon,
                styled(new Label(AppInfo.NAME), "about-name"),
                styled(new Label("Version " + AppInfo.VERSION), "about-version"),
                styled(new Label(AppInfo.DESCRIPTION), "about-text"),
                styled(new Label(AppInfo.LICENSE), "about-text"),
                copyright,
                link,
                close);
        root.getStyleClass().add("about-pane");
        root.setAlignment(Pos.TOP_CENTER);
        VBox.setMargin(icon, new Insets(0, 0, 8, 0));
        VBox.setMargin(close, new Insets(14, 0, 0, 0));

        Scene scene = new Scene(root);
        scene.getStylesheets().addAll(owner.getScene().getStylesheets());
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    private static Label styled(Label label, String styleClass) {
        label.getStyleClass().add(styleClass);
        return label;
    }
}
