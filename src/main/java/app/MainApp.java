package app;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.List;

public class MainApp extends Application {

    private final StudentDAO dao = new StudentDAO();
    private final ObservableList<Student> data = FXCollections.observableArrayList();
    private TableView<Student> table;

    @Override
    public void start(Stage stage) {
        stage.setTitle("Student Project Submissions");

        BorderPane root = new BorderPane();

        // Top: simple input form
        TextField nameField = new TextField();
        nameField.setPromptText("Student name");
        TextField titleField = new TextField();
        titleField.setPromptText("Project title");
        DatePicker datePicker = new DatePicker(LocalDate.now());
        Button addBtn = new Button("Add Submission");

        HBox form = new HBox(8, nameField, titleField, datePicker, addBtn);
        form.setPadding(new Insets(10));

        // Table
        table = new TableView<>();
        TableColumn<Student, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(50);

        TableColumn<Student, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(150);

        TableColumn<Student, String> titleCol = new TableColumn<>("Project Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("projectTitle"));
        titleCol.setPrefWidth(200);

        TableColumn<Student, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("submissionDate"));
        dateCol.setPrefWidth(120);

        TableColumn<Student, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setPrefWidth(120);

        table.getColumns().addAll(idCol, nameCol, titleCol, dateCol, statusCol);
        table.setItems(data);

        // Bottom: action buttons
        Button markReviewed = new Button("Mark Reviewed");
        Button deleteBtn = new Button("Delete");
        HBox actions = new HBox(8, markReviewed, deleteBtn);
        actions.setPadding(new Insets(10));

        VBox center = new VBox(6, table, actions);

        root.setTop(form);
        root.setCenter(center);

        // Load initial data
        refreshList();

        addBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String title = titleField.getText().trim();
            String date = datePicker.getValue() != null ? datePicker.getValue().toString() : LocalDate.now().toString();
            if (name.isEmpty() || title.isEmpty()) {
                showAlert("Validation", "Name and project title are required.");
                return;
            }
            Student s = new Student(name, title, date, "Submitted");
            boolean ok = dao.add(s);
            if (ok) {
                data.add(s);
                nameField.clear();
                titleField.clear();
            } else {
                showAlert("Error", "Could not save submission. Check DB settings.");
            }
        });

        markReviewed.setOnAction(e -> {
            Student selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert("Select", "Select a submission first.");
                return;
            }
            boolean ok = dao.updateStatus(selected.getId(), "Reviewed");
            if (ok) {
                selected.setStatus("Reviewed");
                table.refresh();
            } else {
                showAlert("Error", "Could not update status.");
            }
        });

        deleteBtn.setOnAction(e -> {
            Student selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert("Select", "Select a submission first.");
                return;
            }
            boolean ok = dao.delete(selected.getId());
            if (ok) {
                data.remove(selected);
            } else {
                showAlert("Error", "Could not delete submission.");
            }
        });

        Scene scene = new Scene(root, 800, 500);
        stage.setScene(scene);
        stage.show();
    }

    private void refreshList() {
        data.clear();
        List<Student> all = dao.getAll();
        data.addAll(all);
    }

    private void showAlert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.setTitle(title);
        a.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
