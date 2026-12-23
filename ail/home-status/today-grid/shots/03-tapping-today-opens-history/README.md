# TodayGrid · tapping Today opens History

✅ **Holds.** On a new install, after one tap on Today on Home, the History screen opened with its day header reading "Today · Wed 23 Dec", which is today's date. It shows 0 feeds, 0 pee, 0 poop, &lt;1m sleep and "Nothing logged on this day."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping Today opens History
Given a new install
When the parent taps Today
Then History opens on "Today ·" and today's date
```

**Test data**

- a new install (New: US) with nothing logged, baby setup and welcome tour skipped

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 957,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 957,498">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,429">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="tapping Today opens History: the final screen">
