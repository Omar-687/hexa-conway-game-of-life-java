# 🔷 Hexa-Conway Game of Life (Java)

An innovative Java implementation of **Conway's Game of Life** on a **hexagonal grid** instead of the classic square grid. This alternative approach offers a fresh perspective on the classic cellular automaton, enriched with interactive features and intuitive visualization.

Conway's Game of Life simulates the evolution of cells based on the states of their neighbors. This project adapts the rules to a hexagonal layout, creating unique patterns and behaviors not seen in the traditional square-grid version.

---

## 📌 Features

- ▶️ **Start, Pause, and Step Through Simulation**  
  Easily control the simulation flow: start the animation, pause it anytime, or advance the game one generation at a time for detailed analysis.

- ✏️ **Interactive Grid Editing**  
  Modify the grid manually when paused or before starting by clicking hexagonal cells to bring them to life or extinguish them.

- 💾 **Save and Load Game States**  
  Persist your current game state into a text file and reload it later to continue your experiments or share interesting patterns.

- 🛠️ **Adjustable Grid Height**  
  Customize the vertical size of the hexagonal grid to tailor the complexity and scale of your simulation.

- 🌈 **Cell Age Visualization**  
  Track cell longevity with a dynamic grayscale color scheme—older living cells appear lighter, giving you visual cues about the population’s history.

---

## 🧰 Technologies Used

- **Languages:** Java, CSS  
- **IDE:** [IntelliJ IDEA](https://www.jetbrains.com/idea/)  

---

## 📂 Project Structure and Documentation

The complete source code, detailed user manual, and demonstration materials are located in the `ProjektOA` folder for your convenience.

---

## 🧩 Object-Oriented Programming Principles Applied

This project demonstrates solid object-oriented design principles:

1. **Encapsulation**  
   The `Calculation` class exposes carefully designed methods that allow users to access internal data without directly interacting with private fields. Similarly, `Hexagon`, `MyColor`, and `ConwayGameState` classes use getters and setters to control access to private variables, ensuring data integrity and modularity.

2. **Inheritance**  
   The `ConwayGame` class extends JavaFX’s `Application` class, inheriting methods that manage the lifecycle of the graphical application’s start-up, execution, and termination.

3. **Polymorphism**  
   Both `Hexagon` and `MyColor` implement the `Serializable` interface, allowing instances of these classes to be treated polymorphically where serialization behavior is expected.

4. **Abstraction**  
   Complex operations within the `Hexagon` class are encapsulated in the `init` method, which accepts multiple parameters but delegates internal complexity to helper methods. This hides implementation details and provides a simple interface for object initialization.

---