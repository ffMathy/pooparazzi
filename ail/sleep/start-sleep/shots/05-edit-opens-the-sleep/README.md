# StartSleep · edit opens the sleep

✅ **Holds.** After one tap on Edit the receipt is gone and the sheet "Edit sleep" is open (Today · Wed 23 Dec). Fell asleep reads 4:35 PM, the time the sleep was started and shown on the receipt, and Woke up reads "Still asleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: edit opens the sleep
Given the receipt of a sleep started now
When the parent taps Edit
Then the receipt closes and "Edit sleep" opens, with Fell asleep at the time now and Woke up reading "Still asleep"
```

**Test data**

- a running sleep started at 4:35 PM today by tapping Start sleep on Home

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,641">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

**The screen it ended on**, after: click at 63,648

<img src="final.png" width="512" alt="edit opens the sleep: the final screen">
