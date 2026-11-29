UML Guide — Software Modeling Website
An educational, browser-based website that introduces the Unified Modeling Language (UML) and explains six major UML diagram types used in software engineering.
Project Overview
UML Guide is a lightweight static website designed as a learning resource for Software Engineering students. It provides explanations, notation, relationships, examples, and visual illustrations for common UML diagrams.
Technologies Used
HTML5 — website structure and learning content
CSS3 — layout, styling, and responsive presentation
JavaScript — navigation and scrolling interactions
SVG — UML illustrations and notation examples
No backend, database, or package installation is required.
UML Topics Covered
Diagram	Topics
Use Case Diagram	Actors, use cases, system boundaries, include, extend, and generalization
Class Diagram	Classes, attributes, methods, associations, multiplicity, aggregation, composition, and inheritance
Sequence Diagram	Lifelines, activation bars, messages, return messages, alt, opt, loop, par, and ref
State Diagram	States, transitions, triggers, guards, actions, and timeouts
Activity Diagram	Actions, decisions, control flows, fork/join, concurrency, and swimlanes
Package Diagram	Packages, dependencies, layered architecture, and modeling practices
Main Features
Home page with an overview of UML and the available learning topics.
Separate learning pages for six UML diagram types.
Explanations of important UML concepts, symbols, and relationships.
Visual UML examples created with inline SVG.
Navigation between topic pages.
Smooth scrolling and active section navigation where applicable.
Responsive layout for desktop and smaller screens.
Lightweight implementation using standard web technologies.
Project Structure
```text
uml-website/
├── index.html
├── css/
│   └── style.css
├── js/
│   └── main.js
├── pages/
│   ├── use-case.html
│   ├── class-diagram.html
│   ├── sequence.html
│   ├── state.html
│   ├── activity.html
│   └── package.html
├── assets/
└── README.md
```
How to Run the Website
Option 1: Open in a Browser
Download or clone this repository.
Extract the project files if downloaded as a ZIP.
Open the project folder.
Double-click `index.html` to open the website in your browser.
Option 2: Use Visual Studio Code
Open the project folder in Visual Studio Code.
Install the Live Server extension (optional).
Right-click `index.html`.
Select Open with Live Server.
Live Server is optional and is not a project dependency.
Run from a Local Clone
```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
cd YOUR-REPOSITORY
```
Then open `index.html` in your browser.
Deployment with GitHub Pages
This is a static website and can be hosted using GitHub Pages:
Push the website files to a GitHub repository.
Open the repository on GitHub.
Go to Settings → Pages.
Under Build and deployment, select Deploy from a branch.
Select the `main` branch and the `/ (root)` folder.
Click Save.
Wait for GitHub Pages to publish the website. The published URL will appear in the Pages settings.
Course Information
Subject: Software Engineering
Project: UML Guide — Software Modeling Website
Purpose: Educational project and learning resource
Reference
Lethbridge, T. C., & Laganière, R. (2005). Object-Oriented Software Engineering: Practical Software Development using UML and Java.
---
This project is intended for educational use.
