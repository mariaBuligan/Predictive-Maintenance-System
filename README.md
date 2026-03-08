# Predictive-Maintenance-System

A Java OOP practice project simulating a predictive maintenance system for industrial equipment. This is a theoretical implementation demonstrating object-oriented programming concepts through a maintenance monitoring scenario.

## Project Purpose

This project is designed as an educational exercise in Java OOP, showcasing:
- **Class design and relationships** between entities (Person, Equipment, Data, Alerts)
- **Inheritance** (Model extends Date)
- **Encapsulation** with private fields and public methods
- **Enumerations** for type safety
- **Collections** (ArrayList, Queue) for data management
- **File I/O** for reading sensor data
- **Conditional logic** for predictive algorithms
- **Unit testing** with JUnit

The application simulates how a maintenance system would work in theory, without actual sensor integration or real-world deployment.

## Diagrams

### Class Diagram
![Class Diagram](img/ClassDiagram.png)

### State Diagram
![Actor Diagram](img/Actor_Diagram.png)

## Class Structure

### Core Classes

**Persoana** - Owner entity
- Attributes: name, phone number, list of equipment
- Demonstrates one-to-many relationship (one person owns multiple equipment)

**Aparat** - Equipment entity
- Attributes: manufacturing year, type, owner reference, alert queue
- Uses Queue data structure for alert management
- Demonstrates bidirectional relationship with Persoana

**Date** - Base class for sensor data
- Attributes: date, data type, equipment reference, measurements (ArrayList)
- Demonstrates composition and use of collections

**Model** - Predictive analysis class
- Extends Date (inheritance)
- Implements three prediction methods based on data type
- Demonstrates polymorphic behavior through switch statements

**Alerta** - Alert entity
- Simple class linking equipment to warning messages
- Demonstrates basic encapsulation

**Interfata** - Main CLI application
- Handles user interaction and file reading
- Demonstrates static methods and Scanner usage

### Enumerations

- **TipAparat**: Equipment types (Tractor, Macara, Stivuitor, Buldozer, Betoniera)
- **TipDate**: Sensor data types (Temperatura, Uzura, Vibratii)
- **TipModel**: ML model types (NN, RandomForest, SVM)


## Simulated Functionality

The system simulates three types of predictive analysis:

- **Temperature**: Checks if readings are within 307-309°C range
- **Vibration**: Calculates average and compares against equipment-specific thresholds
- **Wear**: Analyzes maintenance intervals based on equipment age

When thresholds are exceeded, alerts are generated and queued for the equipment owner.

## Running the Application

The CLI interface (Interfata.java) provides:
- `p` - Register new equipment owner
- `a` - Add equipment and load sensor data from file
- `i` - Display equipment and alerts
- `0` - Exit

Data files (`aparat1` - `aparat9`) contain simulated sensor readings in format:
```
[date]
[TipDate enum value]
[TipModel enum value]
[numeric readings...]
```