# TodayGrid · tapping Today opens History

✅ **Holds.** On a fresh US install, Home's Today read 0 feeds, 0 pee, 0 poop, &lt;1m sleep. After one tap on Today, the History screen opened with the day heading "Today · Sat 26 Dec", which is today's date, and "Nothing logged on this day."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping Today opens History
Given a new install
When the parent taps Today
Then History opens on "Today ·" and today's date
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 957,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 957,498">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 160,428<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,428">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="tapping Today opens History: the final screen">
