# Java Contact App

A simple console-based contact management application.  
Built as a **Case-Based Assignment** for the _Fundamentals of Programming_ course (Matkul Pemrograman Dasar), Faculty of Computer Science, Universitas Brawijaya.

## Features

- Add new contact
- View all contacts
- Search contact by name
- Update contact
- Delete all contact

## Project Structure

- `Contact.java` → Contact model
- `ContactDatabase.java` → In-memory CRUD operations
- `ContactApp.java` → Main program & console UI

## Requirements

- JDK
- Any Java IDE or terminal

## How to Run

```bash
git clone https://github.com/justpiple/java-contact-app.git
cd java-contact-app
javac -d bin *.java
java -cp bin ContactApp
```
