# Petri Lab: Grow Your First Colony

OOP (Java) · Assignment 1 · Alnur Amangeldi

## 1. What the program does

This programm has Microbe and PetriDish. Microbe class is for making objects with constuctor and these objects have functions that work in certain coditions.
PetriDish is a class for making array for our created microbes. It is also used for tracking time with tick().
Main is where the program runs, using previous classes. It creates dish and microbes inside it.

## 2. How to compile and run

To compile and run i use Intellij IDEA. Need to click green RUN button on the right top corner. But it is important to make src/ ditrectory as Source Roots. Otherwise it will not run.

## 3. Screenshots

![Main output 1](docs/screenshots/main1.png)
![Main output 2](docs/screenshots/main2.png)
![Main output 3](docs/screenshots/main3.png)
![Main output 4](docs/screenshots/main4.png)

### All tests passing

![PetriTests output](docs/screenshots/tests.png)

## 4. Questions

### Why is there no setter for species, energy and generation?

Because we used final for species and it means it cant be changed after compilation. Also, microbe will keep being microbe, it cant evolve so its species cannot change. Energy cannot be changed directly, it changed thru external factors like eat, divide, live. Generation changed by incrementation, so you cannot set it yourself. Every generation adds 1, it cannot skip.


## 5. AI use

I used AI for making PetriTests and editing README file.

## Project structure

```
assignment1-petri-lab/
├── src/            Microbe.java, PetriDish.java, Main.java, PetriTests.java
├── docs/           screenshots/main1,2,3,4,tests
├── README.md
└── .gitignore
```