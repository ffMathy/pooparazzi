# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With the week's feeds logged and Food at 6:08 PM (an hour ago), the Feed sheet showed "Expected 6:40 PM" under the nudges, outlined and not picked. 6:08 plus 30 minutes, to the nearest 5 minutes, is 6:40. The Diaper sheet now shows only the nudges, Pee, Poop and Save, with no Expected.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a forgotten feed is offered its expected time
Given feeds 30 minutes apart at about this time of day, three on each of the two days before today and two on the day before those, and Food logged an hour ago
When the parent taps Feed
Then under the nudges the sheet offers "Expected" with the time 30 minutes after that feed, to the nearest 5 minutes, not picked
And the Diaper sheet offers no Expected
```

**Test data**

- typed “food 73h30m; food 73h; food 49h30m; foo…”
- a US baby with feeds 30 minutes apart around 17:38–18:18: three on each of Sat 19 and Sun 20 Dec, two on Fri 18 Dec, and Food logged at 18:08 today (an hour before 19:08)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 73h30m; food 73h; food 49h30m; foo…” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 73h30m; food 73h; food 49h30m; foo…” at 640,519">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 264,284<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 264,284">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
