# StartSleep · edit opens the sleep

✅ **Holds.** After tapping Edit the receipt is gone: TalkBack no longer lists 'Sleep started', Undo or Done. The 'Edit sleep' sheet is open with Fell asleep at 7:21 PM, the time the sleep started, which is still under a minute ago per the bar. Woke up reads 'Still asleep'.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: edit opens the sleep
Given the receipt of a sleep started now
When the parent taps Edit
Then the receipt closes and "Edit sleep" opens, with Fell asleep at the time now and Woke up reading "Still asleep"
```

**Test data**

- a sleep started at 7:21 PM on Sat 19 Dec, still running

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 62,647<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 62,647">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="edit opens the sleep: the final screen">
