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

    private StudentDAO dao;
    private final ObservableList<Student> data = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Student Project Submissions");

        // Ensure DB exists before creating DAO
        System.out.println("=== Starting Student Submissions Application ===");
        DBUtil.initializeDatabase();
        
        // Test database connection
        if (!DBUtil.testConnection()) {
            showAlert("Database Error", "Cannot connect to database. Please check:\n" +
                "1. MySQL is running\n" +
                "2. Database credentials are correct\n" +
                "3. Database exists: student_submissions_db\n\n" +
                "Current user: " + DBUtil.USER + "\n" +
                "Check console for details.");
        } else {
            System.out.println("Database connection verified!");
        }
        
        dao = new StudentDAO();

        BorderPane root = new BorderPane();

        TabPane tabs = new TabPane();
        Tab studentTab = new Tab("Student");
        Tab teacherTab = new Tab("Teacher");
        studentTab.setClosable(false);
        teacherTab.setClosable(false);

        // --- Student panel (simple and modern) ---
        TextField nameField = new TextField();
        nameField.setPromptText("Your name");
        TextField titleField = new TextField();
        titleField.setPromptText("Project title");
        Button addBtn = new Button("Submit Project");

        HBox studentForm = new HBox(8, nameField, titleField, addBtn);
        studentForm.setPadding(new Insets(12));

        TableView<Student> studentTable = createTableView();
        studentTable.setItems(data);

        VBox studentBox = new VBox(8, studentForm, studentTable);
        studentBox.setPadding(new Insets(8));
        studentTab.setContent(studentBox);

        // --- Teacher panel (manage status) ---
        TableView<Student> teacherTable = createTableView();
        teacherTable.setItems(data);

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Submitted", "Reviewed");
        statusBox.setPromptText("Select status");
        Button updateStatus = new Button("Update Status");
        Button deleteBtn = new Button("Delete Submission");
        Button refreshBtn = new Button("Refresh");

        HBox teacherControls = new HBox(8, statusBox, updateStatus, deleteBtn, refreshBtn);
        teacherControls.setPadding(new Insets(10));

        VBox teacherBox = new VBox(8, teacherControls, teacherTable);
        teacherBox.setPadding(new Insets(8));
        teacherTab.setContent(teacherBox);

        tabs.getTabs().addAll(studentTab, teacherTab);
        root.setCenter(tabs);

        // Load data
        refreshList();

        // Student actions
        addBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String title = titleField.getText().trim();
            String date = java.time.LocalDate.now().toString();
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
                showAlert("Success", "Submission saved.");
            } else {
                showAlert("Error", "Could not save submission. Check DB settings.");
            }
        });

        // Teacher actions
        updateStatus.setOnAction(e -> {
            Student selected = teacherTable.getSelectionModel().getSelectedItem();
            String status = statusBox.getValue();
            if (selected == null) { showAlert("Select", "Select a submission first."); return; }
            if (status == null || status.isEmpty()) { showAlert("Select", "Choose a status."); return; }
            boolean ok = dao.updateStatus(selected.getId(), status);
            if (ok) {
                selected.setStatus(status);
                teacherTable.refresh();
                showAlert("Updated", "Status updated.");
            } else {
                showAlert("Error", "Could not update status.");
            }
        });

        deleteBtn.setOnAction(e -> {
            Student selected = teacherTable.getSelectionModel().getSelectedItem();
            if (selected == null) { showAlert("Select", "Select a submission first."); return; }
            boolean ok = dao.delete(selected.getId());
            if (ok) { data.remove(selected); showAlert("Deleted", "Submission removed."); }
            else showAlert("Error", "Could not delete submission.");
        });

        refreshBtn.setOnAction(e -> refreshList());

        Scene scene = new Scene(root, 900, 520);
        stage.setScene(scene);
        stage.show();
    }

    private TableView<Student> createTableView() {
        TableView<Student> t = new TableView<>();
        TableColumn<Student, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(60);

        TableColumn<Student, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(180);

        TableColumn<Student, String> titleCol = new TableColumn<>("Project Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("projectTitle"));
        titleCol.setPrefWidth(300);

        TableColumn<Student, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("submissionDate"));
        dateCol.setPrefWidth(120);

        TableColumn<Student, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setPrefWidth(120);

        t.getColumns().addAll(idCol, nameCol, titleCol, dateCol, statusCol);
        return t;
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
