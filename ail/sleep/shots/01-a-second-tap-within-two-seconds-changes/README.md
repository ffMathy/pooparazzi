# Sleep · a second tap within two seconds changes nothing

❌ **Does not hold.** Right after my one tap on Woke up (watched screens 1 and 2, 0.7–1.2 s), the button still read "Woke up" and the notice read "Asleep" over "Already asleep since 7:17 PM", as the spec says. But at 1.7 s, with no further tap, the sleep ended anyway. A "Sleep cancelled · Slept &lt;1m" receipt opened, Today switched to "Last fed · No feeds yet", and TalkBack now reads the sleep button as "Start sleep". The spec says the sleep keeps running, the button still reads "Woke up", and two seconds later the notice is simply gone. Here the refused tap still ended the sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing
Given a sleep started a second ago, its receipt closed with Done
When the parent taps Woke up
Then the sleep keeps running and the sleep button still reads "Woke up"
And the notice reads "Asleep" over "Already asleep since" the sleep's start
And two seconds later the notice is gone
```

**Test data**

- a sleep started at 7:17 PM from Start sleep on Home, its receipt closed with Done

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 880,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 880,712">

5. after: click at 175,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 175,711">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 240,648<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 240,648">

8. 👁 watched, 0.7 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.7 s after click at 159,641">

9. 👁 watched, 1.2 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.2 s after click at 159,641">

10. 👁 watched, 1.7 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.7 s after click at 159,641">

11. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 159,641">

12. 👁 watched, 2.7 s after click at 159,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.7 s after click at 159,641">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
