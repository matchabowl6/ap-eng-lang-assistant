This is an archive of a simple rule-based chatbot that I created when I was in high school. It provides useful information to a high school student who plans to or is currently taking CollegeBoard's AP English Language course.

## Build instructions

1. If you haven't done so already, install a Kotlin compiler. You can grab an official release of the compiler from [Kotlin's GitHub repository](https://github.com/JetBrains/kotlin).

2. Compile `main.kt`

```
kotlinc main.kt -include-runtime -d ap-eng-lang-assistant.jar
```

The resulting binary is `ap-eng-lang-assistant.jar`

## How to run

After generating `ap-eng-lang-assistant.jar`, use the Java Runtime Environment to execute the program:

```
java -jar ap-eng-lang-assistant.jar
```
