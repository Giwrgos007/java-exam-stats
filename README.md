# Exam Stats
Στατιστικά αποτελεσμάτων εξετάσεων από CSV (Java 17: records, streams, έλεγχος εισόδου).
Τα δεδομένα στο results.csv είναι φανταστικά.

    javac -encoding UTF-8 -d out src/ExamStats.java
    java -cp out ExamStats results.csv

## Παράδειγμα εξόδου
```
Αγγλικά: 2 υποψήφιοι, μέσος όρος 80.0
Γαλλικά: 1 υποψήφιος, μέσος όρος 61.0
Γερμανικά: 1 υποψήφιος, μέσος όρος 55.0
Ποσοστό επιτυχίας: 75.0%
```
