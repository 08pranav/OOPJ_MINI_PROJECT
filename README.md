# Student Project Submission - Simple JavaFX + MySQL App

This is a small student project submission tracker implemented using basic Java concepts, JavaFX for the UI, and MySQL for persistence. It is intentionally simple so a beginner who completed a 12-week Java course can understand it.

Files:
- `pom.xml` - Maven project file with JavaFX and MySQL connector dependencies
- `src/main/java/app/` - Java sources (`MainApp`, `Student`, `StudentDAO`, `DBUtil`)
- `student_submissions.sql` - SQL script for MySQL Workbench (create database, table, sample rows)

Quick setup
1. Install Java 17+ and Maven.
2. Install MySQL server and MySQL Workbench.
3. Open `student_submissions.sql` in Workbench and run it to create the database and table.
4. Edit `src/main/java/app/DBUtil.java` and update `USER` and `PASSWORD` constants to match your MySQL credentials.
5. From project folder run:

```bash
mvn javafx:run
```

Notes
- The UI is kept intentionally simple: enter student name, project title, pick a date, then click "Add Submission".
- Select a row in the table and click "Mark Reviewed" to update the status, or "Delete" to remove it.
- If you get JDBC connection errors, verify the DB was created and `DBUtil` credentials match your MySQL server.

If you want to push this to GitHub:
```bash
cd Java_mini_project
git init
git add .
git commit -m "Initial: student submissions JavaFX + MySQL"
# create a repo on GitHub and then:
git remote add origin git@github.com:YOUR_USERNAME/YOUR_REPO.git
git branch -M main
git push -u origin main
```
