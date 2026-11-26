# QuickChat

A desktop messaging simulator written in Java. It registers and logs in a user with validated credentials, then lets them create, send, store and manage messages through a menu of pop-up dialogs. Sent and stored messages are saved to JSON files.

Built as a first-year programming project at IIE MSA.

## Features

**Registration and login**
- Username must contain an underscore and be no more than 5 characters long
- Password must be at least 8 characters and include an upper-case letter, a lower-case letter, a number and a special character
- Phone number must start with the South African international code (`+27`) and be no longer than 13 characters
- Login compares the entered details against the registered ones and repeats until they match

**Messaging**
- Send several messages to one recipient in a session
- Messages are limited to 250 characters
- Each message gets a random 10-digit message ID and a message hash built from the ID prefix, the message number, and the first and last words of the text
- For each message choose to **Send**, **Store** or **Disregard** it
- Sent messages are saved to `message.json` and stored messages to `messages stored.json`

**Reports (menu option 2)**
- Show the sender and recipient of every sent message
- Show the longest sent message
- Search for a message by message ID
- Search messages by recipient
- Delete a message using its hash
- Display a full report of all sent messages

## Built with

- Java (JDK 23, as configured in the NetBeans project)
- Swing `JOptionPane` dialogs for the interface
- [json-simple 1.1.1](https://mvnrepository.com/artifact/com.googlecode.json-simple/json-simple/1.1.1) for writing JSON
- Apache NetBeans (Ant project)

## Project structure

```
ChatApp/
├── src/chatapp/
│   ├── ChatApp.java   # entry point: registration, login, then the message menu
│   ├── Login.java     # input validation, registration and login
│   └── Message.java   # message creation, hashing, storage, reports and JSON output
├── build.xml
└── nbproject/         # NetBeans project configuration
```

## How to run

You need a JDK installed and the `json-simple-1.1.1.jar` file, which is not included in this repository.

**In NetBeans**
1. Open the `ChatApp` folder as a project.
2. Right-click **Libraries** > **Add JAR/Folder** and select `json-simple-1.1.1.jar`. The project's saved jar path points to the original author's computer, so you need to re-add it.
3. Run the project (main class: `chatapp.ChatApp`).

**From the command line (Windows)**
```
javac -cp json-simple-1.1.1.jar -d out src/chatapp/*.java
java -cp "out;json-simple-1.1.1.jar" chatapp.ChatApp
```
On macOS or Linux, use `:` instead of `;` in the classpath.

## Using the app

1. Enter a username, password and phone number that meet the rules above.
2. Log in with the same username and password, then enter your first and last name.
3. In the QuickChat menu, choose `1` to send messages, `2` for reports, or `3` to quit.
4. Running the app creates `message.json` and `messages stored.json` in the folder you run it from. They are listed in `.gitignore` so test data is not uploaded.

## Possible improvements

- Save registered users to a file or database so accounts persist between runs
- Validate numeric input and handle empty or cancelled dialogs
- Hash stored passwords instead of comparing plain text
- Replace the fixed-size arrays with collections so there is no 200-message limit
- Move the dialog interface to a proper Swing or JavaFX window

## Author

Thabiso Ntlatleng
[LinkedIn](https://www.linkedin.com/in/thabisontlatleng-85ba7229a) | [GitHub](https://github.com/Thabiso0123)
