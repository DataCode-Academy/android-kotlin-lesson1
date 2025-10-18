# Android Kotlin Lesson 1: State & Events

A beginner-friendly Android app demonstrating fundamental Jetpack Compose concepts including state management, event handling, and Material 3 components.

## 📸 Screenshots

<p align="center">
  <img src="screenshot/Screenshot_20251018_202249_AndroidKotlinLesson1.jpg" width="300" alt="Counter App Main Screen"/>
  <img src="screenshot/Screenshot_20251018_202256_AndroidKotlinLesson1.jpg" width="300" alt="Counter App with Snackbar"/>
</p>

## 📱 What This App Does

This is a simple counter application that:
- Displays a counter value in a card
- Allows incrementing and decrementing the counter
- Shows a snackbar notification for each action
- Includes a reset button to return counter to zero

## 🎯 Learning Objectives

By studying this project, you will learn:

### 1. **State Management**
- How to use `remember` to preserve state across recompositions
- How to use `mutableStateOf` to create observable state
- Understanding state delegation with `by` keyword

### 2. **Event Handling**
- Handling button click events with `onClick`
- Launching coroutines to handle asynchronous operations
- Managing snackbar state and displaying notifications

### 3. **Material 3 Components**
- `Scaffold`: App structure with built-in snackbar support
- `Card`: Elevated containers with customizable colors
- `Button` & `OutlinedButton`: Primary and secondary actions
- `SnackbarHost`: Displaying temporary messages
- `Text`: Typography with Material 3 styles

### 4. **Modifiers**
- Layout modifiers: `fillMaxSize()`, `padding()`, `size()`, `width()`
- Arrangement: `horizontalAlignment`, `verticalArrangement`, `spacedBy()`
- Understanding modifier chaining

## 🔑 Key Concepts Explained

### State with `remember` and `mutableStateOf`

```kotlin
var counter by remember { mutableStateOf(0) }
```

- **`mutableStateOf(0)`**: Creates an observable state object with initial value 0
- **`remember`**: Preserves the state across recompositions (UI updates)
- **`by`**: Property delegation that allows direct access to the value (instead of `counter.value`)

When the counter changes, Compose automatically recomposes (re-renders) only the parts of the UI that depend on it.

### Event Handling with Coroutines

```kotlin
val scope = rememberCoroutineScope()

Button(
    onClick = {
        counter++
        scope.launch {
            snackbarHostState.showSnackbar(
                message = "Incremented to $counter",
                duration = SnackbarDuration.Short
            )
        }
    }
) {
    Text("+")
}
```

- **`onClick`**: Lambda function triggered when button is pressed
- **`scope.launch`**: Starts a coroutine for asynchronous operations
- **`showSnackbar()`**: Suspending function that must run in a coroutine

### Material 3 Theming

The app uses Material 3 color scheme:
- `MaterialTheme.colorScheme.primary`: Brand color
- `MaterialTheme.colorScheme.primaryContainer`: Tinted container
- `MaterialTheme.colorScheme.onPrimaryContainer`: Text on container

### Modifier Chaining

```kotlin
modifier = Modifier
    .fillMaxSize()
    .padding(innerPadding)
    .padding(24.dp)
```

Modifiers are applied in order from top to bottom, creating a chain of transformations.

## 📂 Project Structure

```
app/src/main/java/com/example/androidkotlinlesson1/
├── MainActivity.kt          # Main activity with CounterScreen composable
└── ui/theme/
    ├── Color.kt            # Color definitions
    ├── Theme.kt            # App theme configuration
    └── Type.kt             # Typography definitions
```

## 🚀 How to Run

1. **Clone or open the project** in Android Studio
2. **Sync Gradle** (Android Studio should do this automatically)
3. **Run the app** on an emulator or physical device
4. **Interact with the counter**:
   - Tap `+` to increment
   - Tap `-` to decrement
   - Tap `Reset` to return to zero
   - Watch for snackbar notifications!

## 💡 Experiments to Try

Once you understand the basics, try these modifications:

### Beginner
1. **Change the initial counter value** from 0 to 10
2. **Modify button text** to use "Add" and "Subtract" instead of "+" and "-"
3. **Change colors** by modifying the Card's `containerColor`
4. **Adjust spacing** between elements by changing `Spacer` heights

### Intermediate
1. **Add step size**: Create buttons for +5 and -5
2. **Add boundaries**: Prevent counter from going below 0 or above 100
3. **Change snackbar duration**: Try `SnackbarDuration.Long`
4. **Add icons**: Import Material Icons and add to buttons

### Advanced
1. **Multiple counters**: Create a second independent counter
2. **Persist state**: Save counter value using `rememberSaveable`
3. **Custom colors**: Create different button colors based on counter value
4. **Action buttons in snackbar**: Add an "Undo" action to the snackbar

## 📚 Additional Resources

- [Jetpack Compose Basics](https://developer.android.com/jetpack/compose/tutorial)
- [State in Compose](https://developer.android.com/jetpack/compose/state)
- [Material 3 Components](https://developer.android.com/jetpack/compose/designsystems/material3)
- [Modifiers Guide](https://developer.android.com/jetpack/compose/modifiers)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-basics.html)

## 🔍 Code Walkthrough

### 1. Setting Up State (Lines 29-33)
```kotlin
var counter by remember { mutableStateOf(0) }
val snackbarHostState = remember { SnackbarHostState() }
val scope = rememberCoroutineScope()
```
We create three pieces of state:
- Counter value (mutable)
- Snackbar state holder
- Coroutine scope for async operations

### 2. Scaffold Structure (Lines 35-39)
```kotlin
Scaffold(
    modifier = Modifier.fillMaxSize(),
    snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
) { innerPadding ->
```
Scaffold provides the basic app structure and handles the snackbar positioning.

### 3. Layout with Column (Lines 40-45)
```kotlin
Column(
    modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .padding(24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center
)
```
Column arranges children vertically, centered on screen.

### 4. Counter Display Card (Lines 58-72)
A Card with elevation showing the current counter value using large display typography.

### 5. Action Buttons (Lines 78-119)
Buttons that modify the counter state and trigger snackbar notifications.

### 6. Info Card (Lines 127-152)
Educational card explaining the lesson concepts.

## 📝 License

This is an educational project. Feel free to use and modify for learning purposes.

---

**Happy Coding! 🚀**

Questions? Review the code comments in `MainActivity.kt` for inline explanations.
