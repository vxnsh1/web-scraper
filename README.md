# Java Web Scraper

Simple Java scraper that extracts product data from a website.

## Requirements

Java 11 or higher and Jsoup library (can be added via Maven/Gradle or manually).

## How to Run

Clone the repository and navigate into it:

```bash
git clone <your-repo-url>
cd <repo-folder>
```

## Compile the Project:

```bash
javac -cp jsoup-1.16.1.jar com/pratice/*.java
```

## Run the scraper:

```bash
java -cp .:jsoup-1.16.1.jar com.pratice.Main
```

Check the console for the scraped output. If using an IDE like IntelliJ or Eclipse, you can directly run Main.java. Make sure jsoup-1.16.1.jar is added to your project dependencies.
