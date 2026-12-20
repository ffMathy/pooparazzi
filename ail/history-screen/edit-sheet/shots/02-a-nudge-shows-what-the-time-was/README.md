# EditSheet · a nudge shows what the time was

✅ **Holds.** After one tap on −5m under Fell asleep, the sheet read 12:55 PM with "was 1:00 PM" and "Duration 1h 05m · was 1h 00m". The screen reader also read "Fell asleep, 12:55 PM, was 1:00 PM" and "Duration 1 hour 5 minutes, was 1 hour". Tapping Save closed the sheet, and yesterday's History row now reads "Sleep · 1h 05m" over "12:55 PM – 2:00 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a nudge shows what the time was
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM
When the parent taps −5m under Fell asleep
Then Fell asleep reads 12:55 PM and "was 1:00 PM", and "Duration 1h 05m · was 1h 00m"
And Save lists "Sleep · 1h 05m" over "12:55 PM – 2:00 PM"
```

**Test data**

- a sleep logged yesterday (Sat 19 Dec) from 1:00 PM to 2:00 PM

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,234<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,234">

3. after: scroll down at 640,400<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 640,400">

**The screen it ended on**, after: click at 233,614

<img src="final.png" width="512" alt="a nudge shows what the time was: the final screen">
