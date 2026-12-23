# Assignment 2. Playlist

## 1. What the Program Does
This Java program is the core of a small music app. An `Artist` never changes after it is created, and a `Song` belongs to one artist and counts its own plays and likes. A `Playlist` keeps songs in a fixed order inside an array, and the same song object can be in several playlists at once. Missing or impossible values are stored as unknown, so bad input never crashes the program.

![Class diagram](docs/classes.png)

## 2. How to Compile and Run
Java 17 or newer is needed. From the repository root directory:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main Output
![Main output](docs/screenshots/main_output.png)

### LabTests Output
![LabTests output](docs/screenshots/tests_output.png)

## 3. Reflection Questions
- **Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
  Artist is immutable (all fields are final and there are no setters), so sharing the same Artist reference cannot corrupt its state. By contrast, getSongs() exposes the playlist's internal array structure; returning a fresh copy of length count prevents callers from nulling out or reordering Playlist.songs externally.
- **Why is the link between Playlist and Song an aggregation?**
  A Song has its own lifecycle (plays, likes, artist) and can exist independently or inside multiple playlists at the same time. Removing a song from Morning or deleting a playlist does not destroy the Song object itself.
- **One bug I met and how I fixed it:**
  While wiring up array removal and copy checks, I made sure remove(index) shifts trailing elements left, decrements count, and sets the freed last slot to null so no stale reference or gap remains, and verified in LabTests that mutating getSongs() does not affect the playlist.

## 4. AI Use
None 
