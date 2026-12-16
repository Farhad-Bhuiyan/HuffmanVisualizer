# Huffman Coding Visualizer

![Java](https://img.shields.io/badge/Java-23-ED8B00?logo=openjdk&logoColor=white)
![Java Swing](https://img.shields.io/badge/GUI-Java%20Swing-4285F4)
![Maven](https://img.shields.io/badge/Build-Apache%20Maven-C71A36?logo=apachemaven&logoColor=white)
![Algorithm](https://img.shields.io/badge/Algorithm-Huffman%20Coding-2E8B57)

An interactive desktop application for exploring Huffman coding, a greedy algorithm used in lossless data compression. Built with Java Swing, the application transforms user-provided text into a Huffman tree, generates variable-length binary codes, and demonstrates encoding and decoding through a graphical interface.

## Overview

Huffman coding assigns shorter binary codes to more frequent characters and longer codes to less frequent characters, producing a prefix-free representation of the input alphabet. This project makes the underlying data structures and algorithm easier to understand through character frequency analysis, graphical tree construction, and interactive decoding.

The application is designed as an educational tool for students, developers, and anyone interested in data structures, algorithms, and compression techniques.

## Features

- **Character frequency analysis:** Automatically counts character occurrences and displays them in a frequency table.
- **Huffman tree construction:** Builds a binary tree using a min-priority queue and the greedy approach.
- **Graphical tree visualization:** Displays internal nodes, leaf nodes, character frequencies, and parent-child connections.
- **Automatic code generation:** Generates prefix-free binary codes by recursively traversing the tree.
- **Text encoding:** Converts the input text into its Huffman-encoded binary representation.
- **Interactive decoding:** Traverses the tree one bit at a time and displays the progressively decoded text.
- **Node highlighting:** Highlights the node reached during each decoding step.
- **Desktop interface:** Provides color-coded nodes, styled controls, scrollable panels, and a resizable split-pane layout.

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java (JDK 23) | Core application and algorithm implementation |
| Java Swing | Graphical user interface |
| Java AWT and Graphics2D | Custom tree rendering |
| Java Collections Framework | Hash maps and priority queues |
| Apache Maven | Build and project management |
| Apache NetBeans | Development environment |

## Project Structure

The following shows the relevant files using the standard Maven directory layout corresponding to the NetBeans project view.

```text
HuffmanVisualizer/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── com/
                └── mycompany/
                    └── huffmanvisualizer/
                        └── HuffmanVisualizer.java
```

`HuffmanVisualizer.java` contains the Swing interface, Huffman coding logic, binary tree node model, and custom tree visualization panel. `pom.xml` contains the Maven project configuration.

## How It Works

1. **Frequency calculation:** A `HashMap` stores the number of occurrences of each character.
2. **Tree construction:** Each distinct character becomes a leaf node in a `PriorityQueue`, ordered by frequency. The two nodes with the smallest frequencies are repeatedly removed and combined until a single root remains.
3. **Code generation:** A recursive traversal assigns `0` to each left branch and `1` to each right branch. The path from the root to a leaf becomes that character's code.
4. **Encoding:** Each character in the input text is replaced with its corresponding binary code.
5. **Decoding:** Each bit selects a branch in the tree. When a leaf is reached, its character is appended to the decoded output and traversal restarts at the root.

```mermaid
flowchart TD
    A[Input text] --> B[Calculate character frequencies]
    B --> C[Create min-priority queue]
    C --> D[Merge lowest-frequency nodes]
    D --> E{One node remaining?}
    E -->|No| D
    E -->|Yes| F[Huffman tree]
    F --> G[Generate binary codes]
    G --> H[Encode text]
    F --> I[Traverse tree bit by bit]
    H --> I
    I --> J[Decoded text]
```

## Installation and Running the Application

Follow these instructions to run the application locally after downloading it from GitHub.

### 1. Prerequisites

| Software | Requirement | Download |
| --- | --- | --- |
| Java Development Kit (JDK) | JDK 23, matching the development environment | [OpenJDK 23](https://jdk.java.net/archive/) |
| Git | Required for cloning; optional if downloading a ZIP | [Git](https://git-scm.com/downloads) |
| Apache Maven | Required for the Maven command-line method | [Maven](https://maven.apache.org/download.cgi) |
| Apache NetBeans | Optional IDE for the graphical development workflow | [NetBeans](https://netbeans.apache.org/) |

A graphical desktop environment is required because the application uses Java Swing. No additional third-party Java libraries are imported by the application.

Verify your Java installation in a terminal or command prompt:

```bash
java -version
javac -version
```

If using Maven, also verify its installation and the Java version it uses:

```bash
mvn -version
```

### 2. Clone or Download the Repository

On the GitHub repository page, select **Code > HTTPS** and copy the repository URL. Replace `YOUR_REPOSITORY_URL` in the following command with that URL:

```bash
git clone YOUR_REPOSITORY_URL
```

Open the cloned directory in your terminal. For example, if the repository is named `Huffman-Coding-Visualizer`:

```bash
cd Huffman-Coding-Visualizer
```

Alternatively, select **Code > Download ZIP** on GitHub, extract the archive, and open the extracted project folder.

The project root should contain `pom.xml` and the `src` directory. Choose any one of the following methods to launch the application.

### Method A — Run with Apache NetBeans

1. Launch Apache NetBeans.
2. Select **File > Open Project**.
3. Browse to the cloned or extracted project directory containing `pom.xml`.
4. Select **Open Project** and ensure the project uses JDK 23.
5. Right-click the project and select **Run** (or press `F6` when it is the main project).
6. If prompted for a main class, select `com.mycompany.huffmanvisualizer.HuffmanVisualizer`.

The Huffman Coding Visualizer window should open.

### Method B — Run with Maven (Command Line)

From the project root, run:

```bash
mvn clean compile
java -cp target/classes com.mycompany.huffmanvisualizer.HuffmanVisualizer
```

To build the Maven package, optionally run:

```bash
mvn clean package
```

These commands assume the standard Maven directory layout and a compatible `pom.xml`. A directly executable JAR is not assumed because its manifest configuration has not been verified.

### Method C — Run with Java Only (No Maven or IDE)

The source uses Java standard-library classes, so it can also be compiled directly with the JDK. Run these commands from the project root:

```bash
mkdir out
javac -encoding UTF-8 -d out src/main/java/com/mycompany/huffmanvisualizer/HuffmanVisualizer.java
java -cp out com.mycompany.huffmanvisualizer.HuffmanVisualizer
```

If the `out` directory already exists, skip the `mkdir out` command. The commands work in common Windows, macOS, and Linux terminals when the JDK is configured correctly and the repository follows the standard Maven source layout.

### Troubleshooting

| Issue | Suggested solution |
| --- | --- |
| `java` or `javac` is not recognized | Install the JDK and add its `bin` directory to your PATH. |
| `mvn` is not recognized | Install Maven and configure PATH, or use Method C. |
| Unsupported class version or invalid target release | Check that Java and Maven are using the required JDK version. |
| Main class not found | Run the compilation command successfully first, then launch using the fully qualified class name shown above. |
| No application window appears | Run the program in a graphical desktop environment rather than a headless server. |

## Usage

| Step | Control | Action |
| --- | --- | --- |
| 1 | Enter Text | Enter the text to be encoded. |
| 2 | Build Tree | Generate the frequency table, Huffman tree, and binary codes. |
| 3 | Encode | Display the encoded binary string in the output area. |
| 4 | Encoded Input | Copy the encoded binary string from the output area and paste it here. |
| 5 | Start Decode | Initialize decoding using the current Huffman tree. |
| 6 | Next Step | Process the next bit, highlight the visited node, and update the decoded text when a leaf is reached. |

Rebuild the Huffman tree whenever the source text changes. Decoding must use the same tree that was used to encode the text.

## Example

**Input:** `BANANA`

| Character | Frequency | Example Huffman code |
| --- | ---: | --- |
| A | 3 | `0` |
| N | 2 | `11` |
| B | 1 | `10` |

**Illustrative Huffman tree:**

```text
           (6)
          /   \
        0/     \1
       A(3)    (3)
              /   \
            0/     \1
           B(1)   N(2)
```

**Encoded output:**

```text
10 0 11 0 11 0
```

Without spaces, the encoded input is `100110110`.

**Decoded output:** `BANANA`

The example uses 9 encoded bits compared with 48 bits in an 8-bit-per-character representation of the input. This comparison excludes the overhead required to store the tree or codebook. The exact binary codes may differ between runs or implementations when node frequencies are equal; multiple Huffman trees can be valid.

## Algorithm Complexity

Let `n` denote the number of input characters, `k` the number of distinct characters, `C` the total length of the generated character codes, and `b` the encoded bit count.

| Operation | Time complexity |
| --- | --- |
| Frequency calculation | O(n) expected |
| Huffman tree construction | O(k log k) |
| Code generation (tree traversal and path strings) | O(C) for k >= 2; O(1) for a single symbol |
| Encoding | O(n + b) expected |
| Decoding (algorithmic tree traversal) | O(b) |

The tree and frequency map require O(k) space. The codebook requires O(C) space, and the encoded representation requires O(b) space. In the current GUI, repeatedly concatenating and displaying the full decoded prefix can add overhead beyond the theoretical decoding traversal complexity.

## Implementation Details

| Component | Responsibility |
| --- | --- |
| `HuffmanVisualizer` | Main application window and event handling |
| `Node` | Stores character, frequency, and child references; implements `Comparable<Node>` |
| `processText()` | Calculates frequencies, builds the tree, and updates the interface |
| `generateCodes()` | Recursively generates binary codes |
| `encodeText()` | Encodes the source text using the generated codebook |
| `startDecoding()` | Initializes decoding state |
| `decodeStep()` | Processes a single bit and updates the visualization |
| `TreePanel` | Renders the Huffman tree and highlights the current decoding node |

## Current Limitations and Future Enhancements

This project is an educational visualizer rather than a production-ready file compression utility. Potential improvements include:

- Validate binary input and detect incomplete or invalid decoding paths.
- Handle decoding correctly for inputs containing only one distinct character.
- Invalidate outdated codes automatically when the source text changes.
- Automatically populate the encoded input field after encoding.
- Add edge labels, adaptive tree spacing, zoom controls, and improved rendering for larger trees.
- Add compression statistics and automatic decoding playback.
- Support exporting encoded data together with its tree or codebook in a portable compressed format.
- Add automated tests for encoding, decoding, and edge cases.

## Learning Objectives

This project demonstrates greedy algorithms, binary trees, priority queues, hash maps, recursion, object-oriented programming, event-driven programming, and custom graphical rendering in Java.

## Contributing

Suggestions, bug reports, and improvements are welcome. Open an issue to discuss a proposed change or submit a pull request with a clear description of the improvement and how it was tested.

---

Built with Java and Swing to make Huffman coding easier to explore and understand.
