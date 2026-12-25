
# Multithreaded Word Frequency Analyzer

## Project Description
This project analyzes the frequency of words across multiple text files using Java. It compares single-threaded and multithreaded processing to understand the performance benefits of concurrency.

## Features
- Processes five public-domain books.
- Counts words without considering uppercase or lowercase.
- Ignores punctuation.
- Implements single-threaded word counting.
- Implements multithreaded word counting using ExecutorService.
- Safely merges word-frequency results.
- Measures execution time using System.nanoTime().
- Performs three timing runs and calculates average time.
- Displays the top 20 most frequent words.
- Exports results into CSV files.
- Includes JUnit 5 unit tests.

## Technologies Used
- Java
- ExecutorService
- Java Collections Framework
- JUnit 5
- Google Colab

## Project Structure

```text
Multithreaded-Word-Frequency-Analyzer/
|
|-- src/
|   |-- Main.java
|   |-- SingleThreadAnalyzer.java
|   |-- MultiThreadAnalyzer.java
|
|-- books/
|   |-- alice.txt
|   |-- sherlock_holmes.txt
|   |-- frankenstein.txt
|   |-- dracula.txt
|   |-- pride_and_prejudice.txt
|
|-- tests/
|   |-- WordFrequencyTest.java
|
|-- results/
|   |-- word_frequency.csv
|   |-- performance.csv
|
|-- README.md

Author:
V.Harini
