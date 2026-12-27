# Notifications · a tap on the notification opens Home

✅ **Holds.** With the app left via the phone's Home and the shade showing "Asleep" "1m · since 10:07 PM", one tap on the notification opened the app on its Home screen, which reads "Asleep", 2 m, 10:07 PM, with the Feed, Diaper and Woke up buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a tap on the notification opens Home
Given a running sleep, and its notification in the shade
When the parent taps the notification
Then the app opens on Home, reading "Asleep"
```

**Test data**

- a running sleep started at 10:07 PM, with its notification in the shade

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 150,114<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 150,114">

3. after: click at 234,647<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 234,647">

4. after: click at 160,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,712">

5. after: click at 258,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 258,712">

**The screen it ended on**, after: click at 150,114

<img src="final.png" width="512" alt="a tap on the notification opens Home: the final screen">
