# Java File Integrity Checker

A command-line tool, written in Java, that detects whether a file has been changed.

## How it works
A SHA-256 hash is a fingerprint of a file's contents. Change even one character and the hash is completely different. The tool compares fingerprints to spot changes.

1. **Save baseline:** computes the file's hash and stores it in `baseline.txt`
2. **Check file:** computes the hash again and compares it with the saved one
   - Same hash: `UNCHANGED`
   - Different hash: `MODIFIED`

## How to run
1. Install Java (JDK 17 or newer)
2. Compile: `javac IntegrityChecker.java`
3. Run: `java IntegrityChecker`
4. Enter the path of a file, then choose `1` (save baseline) or `2` (check file)

## Example
```
Enter a FilePath: C:\Users\me\Desktop\test.txt
File has 11 bytes
SHA-256: add9e6affb94...
1. Save baseline  2. Check file: 2
UNCHANGED
```

## What I learned
Reading files with `Files.readAllBytes`, hashing with `MessageDigest`, converting bytes to hex, writing and reading text files, and handling `IOException`.

## Limitations
`baseline.txt` is a normal file, so anyone who can edit files could edit the baseline too. Real tools protect it.

## Note
For educational use only.
