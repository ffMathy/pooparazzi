# StartSleep · starting a sleep

✅ **Holds.** The receipt shows "Sleep started" with the time 9:48 PM under it, and Undo at the end of that row. Below it are the nudges −15m, −10m, −5m and +5m, then Edit and Done; TalkBack reads all of them. +5m is dimmed, and TalkBack reads it as disabled. The sleep button is now "Woke up, end sleep · Asleep since 9:48 PM". The Lamp reads "Asleep" and "just now" with 9:48 PM under it. The first tap on Start sleep showed no receipt, so I tapped it a second time; only one sleep, since 9:48 PM, is shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: starting a sleep
Given the baby is awake on Home
When the parent taps Start sleep
Then the receipt reads "Sleep started" over the time now, with Undo
And it offers the nudges −15m, −10m, −5m and +5m, then Edit and Done
And +5m can't be tapped, because the start would be in the future
And the sleep button now reads "Woke up"
And the Lamp reads "Asleep" since the time now, "just now" while the minute hasn't turned
```

**Test data**

- a fresh US install with onboarding skipped and the baby awake on Home

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. 👁 watched, 0.6 s after click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 288,22">

5. 👁 watched, 1.1 s after click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 288,22">

6. 👁 watched, 1.6 s after click at 288,22<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 288,22">

7. after: click at 288,22<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 288,22">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 160,641">

10. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 160,641">

11. 👁 watched, click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 160,641">

12. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 160,641">

13. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 160,641">

14. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 160,641">

15. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 160,641">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="starting a sleep: the final screen">
