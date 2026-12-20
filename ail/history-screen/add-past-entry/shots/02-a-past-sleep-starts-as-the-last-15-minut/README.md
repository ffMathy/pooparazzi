# AddPastEntry · a past sleep starts as the last 15 minutes

✅ **Holds.** After tapping Add entry and then Sleep, "Add past entry" shows Sleep selected. Fell asleep has a "Today" chip and reads 12:52 AM. Woke up has a "Today" chip and reads 1:07 AM, which is the current time when the sheet opened. The time 12:52 AM is 15 minutes earlier, and the sheet reads "Duration 15m".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a past sleep starts as the last 15 minutes
Given a new install, on History
When the parent taps Add entry, then Sleep
Then Fell asleep reads 15 minutes ago and Woke up the time now, both "Today", with "Duration 15m"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,27">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

**The screen it ended on**, after: click at 65,126

<img src="final.png" width="512" alt="a past sleep starts as the last 15 minutes: the final screen">
