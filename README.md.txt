# Data Structures Project: Sorting and Searching on a Large Dataset

**Student:** Michelle Benjamin  
**Course:** Data Structures Lab (DS-203)  
**Instructor:** Mr. Muhammad Sabeeh  
**Roll No:** 25011598-026(A) (Data Science - Semester 3)

## Dataset
- **Name:** Spotify Tracks Genre
- **Source:** Kaggle
- **Rows:** 114,000
- **Columns:** 20
- **Column Used:** `popularity` (integer, 0–100)
- **File:** `train.csv` (place in the root folder before running)

## Sorting Algorithms Implemented
1. Bubble Sort
2. Selection Sort
3. Insertion Sort
4. Merge Sort
5. Quick Sort
6. Heap Sort

Each sort reads `train.csv`, extracts `track_name` and `popularity`, sorts by popularity, records execution time, and saves to its own `*_sorted.csv` file.

## Searching Algorithms
- Binary Search (on `quick_sorted.csv`, target = 100)
- BST Search (built from `quick_sorted.csv`, target = 100)

## Results

| Rank | Algorithm | Time (ms) | Complexity |
|------|-----------|-----------|------------|
| 1 | Heap Sort | 15 | O(n log n) |
| 2 | Merge Sort | 29 | O(n log n) |
| 3 | Quick Sort | 220 | O(n log n) |
| 4 | Insertion Sort | 2,495 | O(n²) |
| 5 | Selection Sort | 5,297 | O(n²) |
| 6 | Bubble Sort | 14,679 | O(n²) |

**Search Results (target = 100):**
- Binary Search: Found at index 113,998 — 12,200 ns
- BST Search: Found — 16,700 ns

## How to Run
This project uses two external Java libraries:
- `opencsv-5.12.0.jar`
- `commons-lang3-3.14.0.jar`

Place these `.jar` files in the root folder along with `train.csv`.

Compile and run any sort (example: Heap Sort):
```powershell
javac -cp "opencsv-5.12.0.jar;commons-lang3-3.14.0.jar;." HeapSort.java
java -cp "opencsv-5.12.0.jar;commons-lang3-3.14.0.jar;." HeapSort