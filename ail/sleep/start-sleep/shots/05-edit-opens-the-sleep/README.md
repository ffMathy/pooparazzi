# StartSleep · edit opens the sleep

✅ **Holds.** After tapping Edit the receipt is closed and the "Edit sleep" sheet is open. Fell asleep reads 11:49 AM, which is the time now: the top bar says "Asleep, less than a minute, since 11:49 AM". Woke up reads "Still asleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: edit opens the sleep
Given the receipt of a sleep started now
When the parent taps Edit
Then the receipt closes and "Edit sleep" opens, with Fell asleep at the time now and Woke up reading "Still asleep"
```

**Test data**

- a sleep started at 11:49 AM today (Sat 19 Dec) with Start sleep, still running

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 63,647<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 63,647">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="edit opens the sleep: the final screen">
