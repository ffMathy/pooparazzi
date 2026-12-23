# WatchDiaper · unticking poop keeps its choices hidden

✅ **Holds.** After unticking Poop the colours were hidden, and after ticking it again they were back with Yellow still chosen. Unticked again, Save showed Logged reading "Diaper at 11:00 PM", the time of the Diaper tap, with no mention of poop or a colour; Main then read "Diaper just now".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: unticking poop keeps its choices hidden
Given Diaper with Poop ticked and Yellow chosen
When the parent unticks Poop and ticks it again
Then the colours are back with Yellow still chosen
And unticked again, Save shows Logged "Diaper at" the time of the Diaper tap: a plain change, without the colour
```

**Test data**

- a new watch with nothing logged
- a diaper opened at 11:00 PM with Poop ticked and Yellow chosen, then Poop unticked and saved as a plain change

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 240,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 240,376">

4. after: click at 320,255<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 320,255">

5. after: click at 102,408<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 102,408">

6. after: click at 320,255<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 320,255">

7. after: click at 320,255<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 320,255">

8. after: click at 320,255<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 320,255">

9. 👁 watched, 0.6 s after click at 227,495<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,495">

10. 👁 watched, 1.1 s after click at 227,495<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,495">

11. 👁 watched, 1.6 s after click at 227,495<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,495">

12. 👁 watched, 2.1 s after click at 227,495<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 227,495">

**The screen it ended on**, after: click at 227,495

<img src="final.png" width="512" alt="unticking poop keeps its choices hidden: the final screen">
