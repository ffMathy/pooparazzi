# AddPastEntry · a past sleep starts as the last 15 minutes

✅ **Holds.** After Add entry then Sleep on a new install, the sheet shows Fell asleep 8:57 PM with "Today", Woke up 9:12 PM with "Today", and "Duration 15m". The phone's clock in the shade read 9:13 PM about a minute after the sheet opened, so Woke up was the time now and Fell asleep 15 minutes earlier.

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

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 65,127<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 65,127">

8. after: click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 258,712">

**The screen it ended on**, after: click at 54,712

<img src="final.png" width="512" alt="a past sleep starts as the last 15 minutes: the final screen">
