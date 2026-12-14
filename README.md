\# PDF Script Editor



A Java-based application for creating and designing PDF documents through a custom scripting language. The project combines a graphical script editor with automated PDF generation using Apache PDFBox.



\## Features



\- \*\*Graphical Script Editor:\*\* Create, load and save scripts using a Java Swing interface.

\- \*\*Automated PDF Generation:\*\* Execute scripts to generate PDF documents.

\- \*\*Text Formatting:\*\* Configure font family, size, style and color.

\- \*\*Tables:\*\* Create and customize tables with configurable dimensions, colors and cell positions.

\- \*\*Interactive Form Fields:\*\* Add text fields, checkboxes and dropdown fields to PDF documents.

\- \*\*Image Integration:\*\* Insert images at specified positions and sizes.

\- \*\*Page Management:\*\* Create additional PDF pages.

\- \*\*Text Positioning:\*\* Place and align text using coordinates and table cell references.

\- \*\*PDF Preview:\*\* Automatically open generated PDF documents using the system's default PDF viewer.



\## Technologies



\- Java

\- Apache PDFBox 3.x

\- Java Swing

\- Maven



\## Project Structure



The application is organized into several components:



\- `Main`: Application entry point.

\- `ScriptEditor`: Graphical user interface for editing and executing scripts.

\- `ScriptParser`: Tokenizes and processes the custom scripting language.

\- `PDFContext`: Manages the PDF document, pages, content streams and formatting state.

\- `Command`: Interface for executable script commands.

\- `CmdPrint`, `CmdFont`, `CmdTable`, `CmdControl`, `CmdImage`, `CmdSymbol`, `CmdNextPage`, `CmdOutput`: Implement individual PDF generation commands.

\- `TableDefinition`: Manages table dimensions and cell positioning.



\## Supported Script Commands



| Command | Description |

|---|---|

| `output` | Defines the output PDF file |

| `print` | Prints formatted text |

| `font` | Configures font properties |

| `table` | Creates tables |

| `control` | Adds interactive form fields |

| `image` / `import` | Inserts images |

| `symbol` | Draws bullets or dashes |

| `nextpage` | Creates a new PDF page |



\## Requirements



\- Java JDK 17 or newer (depending on the configured project version)

\- Maven

\- Apache PDFBox 3.x



\## Getting Started



1\. Clone the repository.

2\. Open the project in an IDE such as Eclipse or IntelliJ IDEA.

3\. Import the project as an existing Maven project.

4\. Allow Maven to resolve the dependencies.

5\. Run the `Main` class to launch the graphical editor.



\## Usage



1\. Start the application.

2\. Write or load a script in the editor.

3\. Use the available commands to define the PDF content and layout.

4\. Execute the script using \*\*Run \& Display\*\*.

5\. The generated PDF document is automatically opened in the configured PDF viewer or the system default viewer.



\## Project Goal



The goal of this project was to develop a flexible, script-based solution for automated PDF document generation while gaining practical experience in Java, object-oriented programming, parsing and external libraries.

