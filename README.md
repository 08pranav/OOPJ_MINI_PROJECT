# Student Project Submission

Simple Java desktop app that tracks student project submissions.

What is included
- `pom.xml` — project build file (Maven)
- `src/main/java/app/` — source code (`MainApp`, `StudentDAO`, `Student`, `DBUtil`)
- `student_submissions.sql` — SQL script to create DB and sample data (optional)

Quick start
1. Install Java 17+ and MySQL server.
2. (Optional) Run `student_submissions.sql` in MySQL Workbench to create the DB and table.
3. Set database credentials as environment variables:

```bash
export DB_USER=root
export DB_PASSWORD=your_local_password
```

4. Run the app with Maven:

```bash
cd Java_mini_project
mvn javafx:run
```

```bash
mvn javafx:run
```

How the app works (short)
- Students can submit a project via the Student tab.
- Teachers can view submissions, change the status (Submitted / Reviewed), delete entries, and refresh the list.

Security note
- Do not commit real database passwords to public repositories. This project reads DB credentials from environment variables.

Viewing the database and tables in MySQL Workbench
1. Open MySQL Workbench.
2. On the home screen, under "MySQL Connections", double-click the connection you use for your server (or create one if you don't have it).
3. In the left sidebar (the "Navigator"), expand the connection and expand the `Schemas` section.
4. Look for the schema named `student_submissions_db`. Click it to expand its objects.
5. Under `Tables` you will see `submissions`. Right-click it and choose "Select Rows - Limit 1000" to view the rows.

If you don't see your schema, ensure you ran `student_submissions.sql` and that `DBUtil` has the correct server credentials. You can also run this query in Workbench to list databases:

```sql
SHOW DATABASES;
```

And to see tables in the database:

```sql
USE student_submissions_db;
SHOW TABLES;
SELECT * FROM submissions LIMIT 100;
```

If you want to push this project to GitHub, add a remote and push (replace with your repo URL):

```bash
git remote add origin git@github.com:YOUR_USERNAME/YOUR_REPO.git
git branch -M main
git push -u origin main
```
