# Assignment 2: Playlist

## 1. Overview
This project implements the core of a music application in Java using encapsulation and object relationships.
An `Artist` object is immutable and stores validated artist metadata.
A `Song` belongs to one `Artist` (association) and tracks its play and like counters.
A `Playlist` stores songs in a fixed-size array (aggregation), allowing the same `Song` object to be shared across multiple playlists.

![Class Diagram](docs/classes.png)

## 2. How to Compile and Run
Compile from the project root:
```bash
javac -d out src/*.java
```

Run the demonstration:
```bash
java -cp out Main
```

### Main Output
![Main Output](docs/screenshots/main.png)

## 3. Reflection
- **Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
  `Artist` is immutable: all of its fields are `private final` and it has no setters, so returning the reference directly cannot break its state. In contrast, `Song[]` in `Playlist` is a mutable array — returning `songs` directly would allow external code to overwrite elements (e.g., `getSongs()[0] = null`) and break the playlist's invariants. Returning a new array of length `count` protects the internal array.
- **Why is the link between `Playlist` and `Song` an aggregation?**
  A `Song` exists independently of any `Playlist`: it can be created before a playlist, shared by multiple playlists at once, and continues to exist even after being removed from a playlist.
- **One bug I met and how I fixed it:**
  In the `Artist` constructor, I accidentally inverted the `if`/`else` branches for `debutYear < 1900 || debutYear > 2026`, so invalid years like `1800` were saved instead of `0`. I caught this when printing the invalid artist in `Main` (`since 1800`) and swapped the branches so invalid years become `0`.

## 4. AI Use
Used AI assistant (Gemini) to understand Java OOP concepts, spot bugs in the output, and improve the formatting and grammar of the README. AI code completion in the IDE was turned off.
