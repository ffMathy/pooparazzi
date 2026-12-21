# SwitchBaby · each baby has its own sleep

✅ **Holds.** With Noa chosen, Home's sleep button read "Start sleep". After switching back to Ida, the top bar is spoken "Ida. Switch baby" and the button reads "Woke up" (spoken "Woke up, end sleep · Asleep since 8:24 AM"), so Ida's sleep is still running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: each baby has its own sleep
Given two babies, "Noa" and "Ida", with Ida the current baby
When the parent starts a sleep for Ida and switches to Noa
Then Home's sleep button reads "Start sleep" for Noa
When the parent switches back to Ida
Then the sleep button reads "Woke up": Ida's sleep is still running
```

**Test data**

- a sleep started for Ida at 8:24 AM, left running while Noa was the current baby

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 40,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 40,26">

3. after: click at 158,647<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 158,647">

4. after: click at 159,641<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,641">

5. after: click at 233,647<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,647">

6. after: click at 34,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 34,26">

7. after: click at 158,600<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 158,600">

8. after: click at 40,26<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 40,26">

**The screen it ended on**, after: click at 158,647

<img src="final.png" width="512" alt="each baby has its own sleep: the final screen">
