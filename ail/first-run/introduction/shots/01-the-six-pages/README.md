# Introduction · the six pages

✅ **Holds.** Tapping Next five times from the first page showed, in order, "Welcome to Pooparazzi", "Sleep", "Feeds and diapers", "Fix anything", "What comes next" and "Always at hand", each with its paragraph, and the dots read "Page 1 of 6" to "Page 6 of 6". The last page now shows "Get started" in place of Next, with Back under it and no Skip on the screen or in the screen reader list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the six pages
Given the introduction on its first page
When the parent taps Next five times
Then the pages read, in order, "Welcome to Pooparazzi", "Sleep", "Feeds and diapers", "Fix anything", "What comes next" and "Always at hand", each with its paragraph
And the dots read "Page 1 of 6" to "Page 6 of 6"
And the last page offers "Get started" in place of Next, and no Skip
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: scroll down at 160,500<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 160,500">

4. after: click at 158,312<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 158,312">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. 👁 watched, 0.6 s after click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 159,605">

7. 👁 watched, 1.1 s after click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,605">

8. 👁 watched, click at 159,605<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 159,605">

9. 👁 watched, 0.6 s after click at 159,605<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 159,605">

10. 👁 watched, 1.1 s after click at 159,605<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,605">

11. 👁 watched, click at 159,605<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,605">

12. 👁 watched, 0.6 s after click at 159,605<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 159,605">

13. 👁 watched, 1.1 s after click at 159,605<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,605">

14. 👁 watched, click at 159,605<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 159,605">

15. 👁 watched, 0.6 s after click at 159,605<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 159,605">

16. 👁 watched, 1.1 s after click at 159,605<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,605">

17. 👁 watched, click at 159,605<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 159,605">

18. 👁 watched, 0.6 s after click at 159,605<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 159,605">

19. 👁 watched, 1.1 s after click at 159,605<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 159,605">

20. 👁 watched, 1.6 s after click at 159,605<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 159,605">

**The screen it ended on**, after: click at 159,605

<img src="final.png" width="512" alt="the six pages: the final screen">
