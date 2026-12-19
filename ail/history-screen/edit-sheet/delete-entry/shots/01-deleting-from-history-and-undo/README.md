# DeleteEntry · deleting from History, and Undo

✅ **Holds.** Tapping Delete closed the edit sheet; the Sleep row was gone from Yesterday and the bottom note read "Sleep deleted" with an Undo action. Tapping Undo listed "Sleep · 1h 00m" (1:00 PM – 2:00 PM) under Yesterday again, and the summary shows 1h 00m sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting from History, and Undo
Given a sleep yesterday from 1:00 PM to 2:00 PM, its edit sheet open from History
When the parent taps Delete
Then the sheet closes, the row is gone, and the note reads "Sleep deleted" with Undo
And tapping Undo lists "Sleep · 1h 00m" again
```

**Test data**

- a sleep yesterday (Fri 18 Dec) from 1:00 PM to 2:00 PM, added through History's Add entry

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 243,654<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 243,654">

3. after: click at 65,126<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 65,126">

4. after: click at 145,224<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 145,224">

5. after: click at 201,162<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 201,162">

6. after: click at 159,146<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,146">

7. after: click at 250,377<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 250,377">

8. after: click at 145,383<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 145,383">

9. after: click at 231,192<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 231,192">

10. after: click at 159,151<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,151">

11. after: click at 250,377<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 250,377">

12. after: click at 233,615<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 233,615">

13. after: wait 1.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1.5 s">

14. after: click at 159,297<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,297">

15. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 263,59">

16. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 263,59">

17. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 263,59">

18. 👁 watched, click at 266,588<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 266,588">

19. 👁 watched, 0.6 s after click at 266,588<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 266,588">

20. 👁 watched, 1.1 s after click at 266,588<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 266,588">

21. 👁 watched, 1.6 s after click at 266,588<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 266,588">

22. 👁 watched, 2.1 s after click at 266,588<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 266,588">

**The screen it ended on**, after: click at 263,59

<img src="final.png" width="512" alt="deleting from History, and Undo: the final screen">
