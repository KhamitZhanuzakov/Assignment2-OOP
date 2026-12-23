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
  The screenshots did not show in my README. I had written only the path, `(docs/screenshots/main_output.png)`, so GitHub displayed it as plain text. I changed it to `![Main output](docs/screenshots/main_output.png)` and the images appeared.

  I also tested one bug in the Java code on purpose. I removed the `(double)` cast in `likeRate()` and ran `LabTests`. The test "likeRate is a double" failed, because integer division gave 0 instead of 0.5. I put the cast back and the test passed.

## 4. AI Use
None 
