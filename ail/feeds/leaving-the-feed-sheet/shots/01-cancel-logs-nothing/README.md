# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** After tapping Cancel the sheet closed and Home's Lamp read "No feeds yet" (the screen before step 17). One tap on Feed then opened the sheet again at once: "Feed · 11:13 AM" shows with its Breast, Bottle, Food and Just the time rows. The Lamp behind it still reads "No feeds yet". Home also shows a "Couldn't save · Tap to retry" notice, which this scenario doesn't cover.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancel logs nothing
Given the Feed sheet opened now
When the parent taps Cancel
Then the sheet closes and the Lamp still reads "No feeds yet"
And Feed opens the sheet again at once
```

**Test data**

- deleted all 5 earlier feed entries in History (Food ×4 and one Feed) so the Lamp read "No feeds yet"

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: click at 26,26<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,26">

4. after: click at 204,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,26">

5. after: click at 159,297<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,297">

6. after: click at 263,59<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 263,59">

7. after: click at 159,297<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,297">

8. after: click at 263,59<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 263,59">

9. after: click at 159,297<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,297">

10. after: click at 263,59<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 263,59">

11. after: click at 159,297<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,297">

12. after: click at 263,59<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 263,59">

13. after: click at 159,297<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,297">

14. after: click at 263,59<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 263,59">

15. after: click at 26,26<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 26,26">

16. after: click at 85,552<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 85,552">

17. after: click at 264,322<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 264,322">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
