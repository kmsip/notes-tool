# --- THE NOTES TOOL ---

---

## 1. ABOUT THE NOTES TOOL

###  Short overview

The Notes Tool is a simple, light-weight, interactive, command-line program that allows the user to view, add and select Collections (text files), and then view, add or delete notes from a selected Collection.

The Notes Tool is intended for taking short notes and making simple lists. It is not recommended for use as an editor for long texts.

### Key features

- Add a new collection (text file), or select from a list of existing collections on startup
- View existing notes, add new notes, delete existing notes from a collection
- All existing collections and notes are numbered, for easy access and clarity
- Added collections and notes persist between quitting and restarting the tool
- Simple functionality, clear User Interface
- Runs on Windows, MacOS and Linux

## 2. INSTALLATION GUIDE

### Step 1. Install Git

Git is the tool that lets you download code from Gitea.

#### **Git Installation Guide for Windows**
1. Go to https://git-scm.com

2. Click Download for Windows

3. Run the installer

During installation:

4. Click Next on most screens

5. When asked about the editor → choose Notepad

6. When asked about PATH → choose “Git from the command line”

7. Finish installation

How to verify Git:

Open Command Prompt and type:

    git --version

If you see a version number, Git is installed.

#### **Git Installation Guide for macOS**

Open Terminal and type:

    git --version

If Git isn’t installed, macOS will prompt you to install it automatically. Click Install.

#### **Git Installation guide for Linux (Ubuntu / Debian):**
    sudo apt update
    sudo apt install git

Verify:

    git --version

### Step 2. Install Java (JDK)

Java programs must be compiled before running.
For that, you need the Java Development Kit (JDK).

#### Download Java

1. Go to https://adoptium.net

2. Download:

- JDK
- LTS version (safe choice)

3. Run the installer

4. Accept defaults

#### Verify Java Installation

Open Terminal / Command Prompt:
 
    java --version
    javac --version

You should see version numbers for both.
If not, Java is not correctly installed.

### **How to run the Notes Tool**

#### Step 3. Open the Terminal
- Windows:	Start → Command Prompt
- macOS:	Spotlight → Terminal
- Linux:	Open Terminal

This is where you’ll type commands.

#### Step 4. Choose Where to Put the Code

Navigate to a folder where you want the project.

Example (if you want the folder to go to Desktop):

Windows:
   
    cd Desktop

macOS / Linux:
  
    cd ~/Desktop

#### Step 5. Clone the Git Repository

You need this repository’s URL, which is:

https://gitea.kood.tech/kaisamariesipelgas/notes

Clone it in the terminal:
   
    git clone https://gitea.kood.tech/kaisamariesipelgas/notes


Git will download the code into a new folder.

Go into the project folder:
   
    cd repository-name

#### Step 6. Look at the Files

List files to see what’s inside.

    ls        # macOS/Linux
    dir       # Windows

You should see something like:

    Main.java

(and other .java files)

#### Step 7. Compile the Java Program

Compilation turns .java files into runnable .class files.

Compile the files:
   
    javac notes/*.java

If nothing prints → **success**, move on to the next step

Errors mean there’s a problem in the code or missing files.

#### Step 8. Run the Program

Run the compiled class without .java:

    java notes.Main

**The program should now run!**

## 3. HOW TO USE THE NOTES TOOL

### Commands

The Notes Tool handles the following commands:

**On startup:**
- **Select a number or type a new collection name** - you can select from existing collection by typing in a collection number, or add a new collection by typing in the name of the new collection you wish to add.

**Operations:**
- **1. Show notes** to show existing notes in the selected collection;
- **2. Add a note** to add a new note to the selected collection;
- **3. Delete a note** to delete a selected note from the collection
(When **deleting a note** you can type in the number of the note you want to delete and press Enter to delete it, or type in "0" and press Enter to cancel note deletion.)
- **4. Exit** to exit the Notes Tool.

**To select each operation, type the number of the operation in the command line and then press Enter.**

**Display usage:**
- Write **"-h"** or **"--help"** in the command line to display short instructions on how to use the tool.

**Exiting the tool:**
- Write **"exit"** or **"4"** in the command line at any time to exit the Notes Tool.

## 4. CONTRIBUTORS

**The Notes Tool is created by:**

Kaisa Marie Sipelgas, Kerli Erras, Allan Saariste

With help from ChatGPT-5.2

2025