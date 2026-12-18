# Reverse Room – Java Swing Prototype

## Project overview
Reverse Room is a desktop prototype for planning and previewing room interiors. It is built with Java Swing and Apache NetBeans GUI Builder.

## Frames
1. `LoginFrame` – login screen and navigation to Home.
2. `HomeFrame` – main navigation to Room Designer and My Designs.
3. `MyDesignsFrame` – sample saved designs and navigation back Home.
4. `RoomDesignerFrame` – furniture selection, preview text, clear/remove, and save actions.

## Open in NetBeans
1. Extract the ZIP archive.
2. In NetBeans choose **File → Open Project**.
3. Select the extracted project folder (the folder containing `build.xml` and `nbproject`).
4. Choose **Run → Run Project** or press **F6**.
5. The configured main class is `loginframe.java.LoginFrameJava`.

## Notes
- The project is a prototype. Login is a basic non-database demonstration; saved designs are sample/demo interactions and are not persisted to a database.
- The `.form` files are included for NetBeans GUI Builder editing.
- Add the course-required screenshots from earlier phases to the report, and replace the GitHub URL placeholder in the report with the actual repository URL after pushing this project.

## GitHub
Create a new repository on GitHub, then from this project folder run:

```bash
git init
git add .
git commit -m "Add Reverse Room Java Swing prototype"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/ReverseRoom.git
git push -u origin main
```

Replace `YOUR-USERNAME` and the repository name with the actual values shown by GitHub.
