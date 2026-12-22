# Assignment-2-Playlist\

## 1. Project Description

This project is a simple music playlist management system written in Java. It contains three main classes: `Artist`, `Song`, and `Playlist`. The program allows users to create artists and songs, add songs to playlists, play songs, like songs, remove songs, and change their order. 

### Class Diagram

<img width="816" height="922" alt="classes diagram" src="https://github.com/user-attachments/assets/690702f7-500f-48c3-86fc-d1ce34251844" />


## 2. How to Compile and Run

### Requirements
- Java 17 or newer
- Terminal or command prompt

### Compile the project

Open the terminal in the project folder and run:

`javac -d out src/*.java`

### Run the main program

`java -cp out Main`

### Run the tests

`java -cp out LabTests`

The `Main` class demonstrates the functionality of the program. The `LabTests` class checks different normal, boundary, and invalid cases.

### Screenshots

**Main program output**

<img width="2880" height="1920" alt="Снимок экрана 2026-12-22 151547" src="https://github.com/user-attachments/assets/490f4d7a-e7f2-48b6-86b9-ba9c52fcf219" />


**LabTests output**

<img width="2880" height="1920" alt="Снимок экрана 2026-12-22 151609" src="https://github.com/user-attachments/assets/0bfde99c-05c1-47ab-b639-2db732a4a008" />


## 3. Object-Oriented Programming

### Why can `getArtist()` return the original object, but `getSongs()` must return a new array?

The `getArtist()` method can return the original Artist object because its fields are final and cannot be changed after the object is created. This means the caller cannot modify the artist's information through the returned reference.

The `getSongs()` method returns a new array because returning the original internal array would allow other code to change the playlist's contents directly. Creating a copy protects the internal array and follows the principle of encapsulation.

### Why is the link between Playlist and Song aggregation?

The relationship between Playlist and Song is aggregation because a Song can exist independently of a Playlist. A song can also belong to multiple playlists at the same time. If a song is removed from a playlist, the Song object still exists.

### One bug I met and how I fixed it

One problem I met was making sure that `getSongs()` returned a copy of the array instead of the original internal array. Returning the original array would allow external code to change the playlist directly. I fixed this by creating a new array and copying the song references into it.

## 4. Use of AI Tools

I used ChatGPT to help me understand Java concepts, to review my code, explain errors, and help prepare the UML class diagram. I wrote and tested the Java code myself.
