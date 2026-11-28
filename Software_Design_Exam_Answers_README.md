# Software Engineering Design --- Exam Answers

**Total Marks:** 40\
**Section A:** 10 × 1 = 10 marks\
**Section B:** 6 × 5 = 30 marks\
**Source:** Course slide deck `4-SoftEng-Design.ppt`

------------------------------------------------------------------------

# Section A --- Short Questions (10 Marks)

**Answer all questions. Each question carries 1 mark.**

### 1. What is software design? \[1\]

Software design is the process of transforming software requirements
into a blueprint that describes the structure and behavior of a software
system.

### 2. Define coupling. \[1\]

Coupling is the degree of interdependence between different components
or modules of a software system.

### 3. Define cohesion. \[1\]

Cohesion is the degree to which the elements within a component are
related and work together to perform a single responsibility.

### 4. What is software architecture? \[1\]

Software architecture is the high-level structure of a software system,
including its components, their relationships, and the properties of
those components.

### 5. What is a layered architectural style? \[1\]

A layered architectural style organizes software components into layers,
where each layer provides services to the layer above it and uses
services from the layer below it.

### 6. What is a design pattern? \[1\]

A design pattern is a reusable, proven solution to a commonly occurring
problem in software design.

### 7. Name the three categories of GoF design patterns. \[1\]

1.  Creational
2.  Structural
3.  Behavioral

### 8. What does CBO stand for? \[1\]

CBO stands for **Coupling Between Object Classes**.

### 9. What does LCOM stand for? \[1\]

LCOM stands for **Lack of Cohesion of Methods**.

### 10. What does WMC stand for? \[1\]

WMC stands for **Weighted Methods per Class**.

------------------------------------------------------------------------

# Section B --- Descriptive Questions (30 Marks)

**Answer all questions. Each question carries 5 marks.**

## Q11. Explain software design. Distinguish between architectural design and detailed design. \[5\]

**Software design** is the process of transforming software requirements
into a blueprint for developing the software system. It describes how
the system will be organized and how its components will perform their
tasks.

The design process has two main steps:

### 1. Architectural Design

-   Also known as high-level design or top-level design.
-   Describes how the software system is organized into major components
    or subsystems.
-   Defines the responsibilities of components and their relationships.
-   Focuses on the overall structure of the system.

### 2. Detailed Design

-   Describes the desired behavior and internal details of individual
    components.
-   Defines classes, methods, algorithms, data structures, and
    interfaces.
-   Focuses on how each component performs its responsibilities.

### Difference between Architectural and Detailed Design

  -----------------------------------------------------------------------
  Architectural Design                Detailed Design
  ----------------------------------- -----------------------------------
  Focuses on the overall system       Focuses on the internal details of
  structure.                          components.

  Identifies major components and     Defines classes, methods,
  their relationships.                algorithms and data structures.

  Also called high-level design.      Explains how components behave and
                                      work.
  -----------------------------------------------------------------------

**Output:** The design process produces a set of models and artifacts
that record major design decisions and the reasons behind them. These
guide implementation and improve long-term maintainability.

## Q12. Explain coupling and cohesion. Why are low coupling and high cohesion desirable in software design? \[5\]

**Coupling** measures the degree of interdependence among components in
a software system. High coupling means components depend heavily on one
another.

**Cohesion** measures the strength of association among the elements
within a component. High cohesion means the elements of a component work
together to perform a clear responsibility.

### Why is low coupling desirable?

1.  Components become more independent.
2.  A change in one component has less effect on other components.
3.  Testing, debugging and maintenance become easier.
4.  Components can be modified or reused more easily.

### Why is high cohesion desirable?

1.  Each component has a clear and specific responsibility.
2.  The code becomes easier to understand.
3.  Testing and maintenance become simpler.
4.  Reusability improves because each component performs a focused task.

**Conclusion:** Good software design aims for **low coupling between
components and high cohesion within components**.

## Q13. Describe the layered, event-based, and blackboard/repository architectural styles. \[5\]

### 1. Layered Architecture

In this style, software components are organized into different layers.
Each layer performs a specific responsibility and provides services to
the layer above it. A layer generally depends on the layer directly
below it.

**Example:** A typical application may have a presentation layer,
business logic layer and data access layer.

**Key idea:** Organize the system into layers with clear
responsibilities.

### 2. Event-Based Architecture

In this style, components communicate through events rather than
directly calling one another.

-   **Event Producers:** Generate and publish events.
-   **Event Consumers:** Register for and receive events.
-   **Event Distribution:** Delivers events from producers to interested
    consumers.

A producer does not need to know the internal details of the consumers.

**Example:** In an online shopping system, placing an order may generate
an event. The payment, notification and inventory components can respond
to that event.

**Key idea:** Components communicate by producing and consuming events.

### 3. Blackboard/Repository Architecture

In this style, independent components communicate through a shared
central data store called a repository or blackboard.

-   Components read information from the shared repository.
-   Components can update or add information to it.
-   The repository provides a common place for storing and sharing data.

**Example:** In a system used for data analysis, different analysis
components can read and update information in a common repository.

**Key idea:** Independent components share information through a central
repository.

## Q14. Explain the three categories of GoF design patterns with suitable examples. \[5\]

The Gang of Four (GoF) design patterns are classified into three
categories according to their purpose.

### 1. Creational Patterns

Creational patterns deal with the process of creating objects. They
provide flexible ways to create objects while reducing dependence on
specific classes.

**Examples:** - **Singleton:** Ensures that a class has only one
instance and provides a global access point to it. - **Builder:**
Separates the construction of a complex object from its representation.

### 2. Structural Patterns

Structural patterns deal with how classes and objects are combined to
form larger structures. They help organize relationships between objects
and classes.

**Examples:** - **Adapter:** Converts one interface into another
interface expected by the client. - **Facade:** Provides a simplified
interface to a complex subsystem. - **Composite:** Allows individual
objects and groups of objects to be treated uniformly.

### 3. Behavioral Patterns

Behavioral patterns deal with communication, responsibilities and
interactions between objects.

**Examples:** - **Observer:** Defines a one-to-many relationship so that
when one object changes state, its dependents are notified. -
**Strategy:** Defines a family of interchangeable algorithms. -
**Command:** Encapsulates a request as an object.

**Conclusion:** Creational patterns focus on object creation, Structural
patterns focus on object composition, and Behavioral patterns focus on
object communication and interaction.

## Q15. Explain the purpose of CBO, LCOM, and WMC metrics in software design. \[5\]

Software metrics help evaluate the quality and complexity of
object-oriented software design. CBO, LCOM and WMC are part of the
Chidamber and Kemerer (CK) metrics suite.

### 1. CBO --- Coupling Between Object Classes

CBO measures the number of other classes used by a particular class. In
the course slides, inheritance is typically not counted.

**Formula:**

\[ CBO(A)=`\text{Number of classes used by A}`{=tex} \]

**Purpose:** It measures coupling between classes. A high CBO indicates
greater interdependence and may make maintenance and modification more
difficult.

### 2. LCOM --- Lack of Cohesion of Methods

LCOM measures how much the methods of a class fail to share common
attributes.

In the original CK version:

-   \(P\) = Set of method pairs that do not use common attributes.
-   \(Q\) = Set of method pairs that use common attributes.

**Formula:**

\[ LCOM=
```{=tex}
\begin{cases}
|P|-|Q|, & \text{if } |P|>|Q|\\
0, & \text{if } |P|\leq |Q|
\end{cases}
```
\]

**Purpose:** It measures the lack of cohesion within a class. A higher
positive value indicates lower cohesion. A value of zero indicates that
the metric detects no lack of cohesion.

### 3. WMC --- Weighted Methods per Class

WMC measures the total complexity of all methods in a class.

**Formula:**

\[ WMC(A)=`\sum`{=tex}\_{i=1}\^{N}C_i \]

Where:

-   \(N\) = Number of methods in the class.
-   (C_i) = Complexity of method (i).

The complexity of each method can be measured using Lines of Code (LOC)
or McCabe's cyclomatic complexity.

Using McCabe's measure:

\[ C_i=`\text{Number of decision conditions}`{=tex}+1 \]

For example, `if`, `for` and `while` each contribute one decision
condition.

**Purpose:** WMC measures class complexity. A high WMC indicates a more
complex class that may require greater effort to understand, test and
maintain.

**Conclusion:** CBO measures coupling, LCOM measures lack of cohesion,
and WMC measures the complexity of methods in a class.

## Q16. Explain RFC, DIT, and NOC metrics and describe their roles in assessing class complexity and reuse. \[5\]

### 1. RFC --- Response For a Class

RFC measures the number of methods that can potentially be executed in
response to a message sent to an object of a class.

**Formula (as used in the course slides):**

\[ RFC(A)=M+R \]

Where:

-   \(M\) = Number of methods in the class.
-   \(R\) = Number of distinct methods called by the class methods.

A method is counted once even if it is called multiple times. The slides
generally count methods within the same project and exclude standard API
calls.

**Role:** A higher RFC indicates a larger potential response set and
greater testing and understanding complexity.

### 2. DIT --- Depth of Inheritance Tree

DIT measures the depth of a class in the inheritance hierarchy. It
represents the number of inheritance levels from the root class to that
class.

**Formula:**

\[ DIT(A)=`\text{Depth of class A in the inheritance tree}`{=tex} \]

**Role:** - A greater DIT may indicate more inherited methods and
opportunities for reuse. - However, deeper inheritance can make class
behavior harder to understand and maintain because behavior is
distributed across multiple levels.

### 3. NOC --- Number of Children

NOC measures the number of immediate subclasses that inherit directly
from a particular class.

**Formula:**

\[ NOC(A)=`\text{Number of immediate subclasses of A}`{=tex} \]

**Role:** - A higher NOC may indicate greater reuse of the parent class
because more subclasses inherit from it. - However, changes to the
parent class may affect many subclasses, increasing the impact of
modifications.

### Example

Consider this inheritance structure:

``` text
          Student
          /     \
  GradStudent  UndergradStudent
```

-   DIT(Student) = 0
-   DIT(GradStudent) = 1
-   NOC(Student) = 2
-   NOC(GradStudent) = 0

**Conclusion:** RFC measures response complexity, DIT measures
inheritance depth, and NOC measures the number of immediate subclasses.
Together, they help assess class complexity and potential reuse.

------------------------------------------------------------------------

# Quick Revision Sheet

  Metric / Term   Full Form                         What It Measures
  --------------- --------------------------------- ---------------------------------
  CBO             Coupling Between Object Classes   Coupling between classes
  LCOM            Lack of Cohesion of Methods       Lack of cohesion within a class
  WMC             Weighted Methods per Class        Total method complexity
  RFC             Response For a Class              Potential method response set
  DIT             Depth of Inheritance Tree         Depth of a class in inheritance
  NOC             Number of Children                Number of immediate subclasses

## Important Formulas

**CBO**

\[ CBO(A)=`\text{Number of classes used by A}`{=tex} \]

**LCOM (original CK metric)**

\[ LCOM=`\max`{=tex}(\|P\|-\|Q\|,0) \]

**WMC**

\[ WMC(A)=`\sum `{=tex}C_i \]

**McCabe complexity**

\[ C_i=`\text{Decision conditions}`{=tex}+1 \]

**RFC**

\[ RFC(A)=M+R \]

**DIT**

\[ DIT(A)=`\text{Depth of A in the inheritance tree}`{=tex} \]

**NOC**

\[ NOC(A)=`\text{Number of immediate subclasses of A}`{=tex} \]

## Last-Minute Exam Tips

1.  Section A contains 10 one-mark questions. Memorize the full forms
    and definitions.
2.  For Q11, remember: Architectural Design = overall structure;
    Detailed Design = internal behavior and details.
3.  For Q12, remember: Low Coupling + High Cohesion.
4.  For Q13, remember the central idea of each architecture:
    -   Layered = Layers.
    -   Event-Based = Producers and Consumers.
    -   Blackboard/Repository = Shared central data store.
5.  For Q14, remember:
    -   Creational = Object creation.
    -   Structural = Object composition.
    -   Behavioral = Object interaction.
6.  For Q15 and Q16, memorize the full forms, formulas and what each
    metric measures.

**Prepared from the course slide deck:** `4-SoftEng-Design.ppt`.
