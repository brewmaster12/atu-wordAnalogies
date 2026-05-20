# Word Analogies with Vector Arithmetic & Virtual Threads

> H.Dip. in Science (Software Development) — Software Design & Data Structures (2026)  
> ATU, Galway City Campus | **Grade: 80% (35% of module grade)**

---

## Overview

This project involves designing and developing a Java API and CLI application that creates text analogies by applying **vector arithmetic to word embeddings**.

Word embeddings are numerical representations of words — each word is encoded as a vector of numbers, enabling semantic similarity to be computed using distance metrics like cosine similarity. Beyond synonyms, vector arithmetic can reveal relational meaning:

```
irish - whiskey + vodka = danish (0.685), swedish (0.680), hungarian (0.679) ...
king - man + woman = queen
```

---

## Features

- **CLI Menu** allowing the user to specify:
  - Path to a word embeddings file
  - Words and operations to apply (e.g. `apples * oranges`)
  - Output file path for results
- **Vector arithmetic** — add, subtract, multiply, divide word vectors
- **Similarity search** using one or more comparison algorithms
- **Top-N results** written to file
- **Virtual threads** for concurrent processing
- Big-O complexity comments on every method

---

## Running the Application

NB: This application uses preview features for Java 25 and must be compiled and run with Java
25 with preview features enabled.

```bash
javac --enable-preview --release 25 -d bin src\ie\atu\sw\*.java
java --enable-preview -cp bin ie.atu.sw.Runner

```

---

## Vector Similarity Metrics

| Metric | Description |
|---|---|
| **Dot Product** | Sum of element-wise products — scalar result |
| **Euclidean Distance** | Square root of summed squared differences |
| **Cosine Similarity** | Dot product divided by product of vector magnitudes; range [0, 1] |

---

## Design

- Package: `ie.atu.sw`
- Follows high cohesion / loose coupling principles
- UML class diagram provided (`design.png`)
- Fully JavaDoc'd source
```
