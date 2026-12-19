# StartSleep · edit opens the sleep

✅ **Holds.** After tapping Edit, the receipt is gone and a bottom sheet titled "Edit sleep" is open. Fell asleep reads 9:52 PM, the time the sleep was started (the Lamp reads "Asleep, less than a minute, since 9:52 PM"). Woke up reads "Still asleep" with an End now button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: edit opens the sleep
Given the receipt of a sleep started now
When the parent taps Edit
Then the receipt closes and "Edit sleep" opens, with Fell asleep at the time now and Woke up reading "Still asleep"
```

**Test data**

- a sleep started at 9:52 PM today on a freshly installed app (New: US)

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 917,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 917,712">

**The screen it ended on**, after: click at 63,647

<img src="final.png" width="512" alt="edit opens the sleep: the final screen">
