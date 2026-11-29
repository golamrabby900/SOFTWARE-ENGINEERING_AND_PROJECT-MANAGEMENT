# Software Modeling – UML Guide

A complete educational website on **Unified Modeling Language (UML)** for Software Engineering courses.

## 📚 Topics Covered

| Diagram Type       | Topics |
|--------------------|--------|
| **Use Case Diagrams** | Actors, System Boundary, Include/Extend, Generalization, Use Case Specs |
| **Class Diagrams**    | Classes, Associations, Multiplicity, Aggregation, Composition, Inheritance, Interfaces |
| **Sequence Diagrams** | Lifelines, Activation Bars, Combined Fragments (alt/opt/loop), Iteration |
| **State Diagrams**    | States, Transitions, Triggers, Guards, Actions, Entry/Exit/Do, Timeouts |
| **Activity Diagrams** | Actions, Decisions, Fork/Join, Swimlanes, Concurrency |
| **Package Diagrams**  | Package Notation, Dependencies, Layered Architecture |

## 🗂️ Project Structure

```
uml-website/
├── index.html              # Home page with hero, topic grid, quick reference
├── css/
│   └── style.css           # Global stylesheet (Facebook FDS design system)
├── js/
│   └── main.js             # Scroll-spy, smooth scroll, active nav
├── pages/
│   ├── use-case.html       # Use Case Diagrams page
│   ├── class-diagram.html  # Class Diagrams page
│   ├── sequence.html       # Sequence Diagrams page
│   ├── state.html          # State Diagrams page
│   ├── activity.html       # Activity Diagrams page
│   └── package.html        # Package Diagrams page
└── README.md
```

## 🚀 How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/YOUR_USERNAME/uml-website.git
   cd uml-website
   ```

2. Open `index.html` in any browser — no server required.

   Or use Live Server (VS Code extension) for auto-reload:
   ```
   Right-click index.html → Open with Live Server
   ```

## 🎨 Design

- Inspired by **Facebook's FDS (Facebook Design System)** color tokens
- Blue accent: `#1877F2`
- Clean card-based layout with sticky navbar
- Fully responsive (mobile-friendly)
- All UML diagrams drawn as inline **SVG** (no external images needed)

## 📖 Content Source

Based on:
> Lethbridge and Laganière, *Object-Oriented Software Engineering: Practical Software Development using UML and Java*, 2005

---

**Course:** Software Engineering | **For Educational Use Only**
