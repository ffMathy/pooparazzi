# Introduction · the six pages

✅ **Holds.** Tapping Next five times from the first page showed, in order, "Welcome to Pooparazzi", "Sleep", "Feeds and diapers", "Fix anything", "What comes next" and "Always at hand", each with its paragraph, and the dots read "Page 1 of 6" to "Page 6 of 6". The last page offers "Get started" in place of Next, with only Back under it and no Skip.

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

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: scroll down at 160,500<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 160,500">

4. after: click at 160,312<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,312">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. 👁 watched, 0.8 s after click at 160,605<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.8 s after click at 160,605">

7. 👁 watched, click at 160,605<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,605">

8. 👁 watched, 0.9 s after click at 160,605<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.9 s after click at 160,605">

9. 👁 watched, click at 160,605<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 160,605">

10. 👁 watched, 0.9 s after click at 160,605<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 160,605">

11. 👁 watched, click at 160,605<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 160,605">

12. 👁 watched, 1 s after click at 160,605<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1 s after click at 160,605">

13. 👁 watched, click at 160,605<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 160,605">

14. 👁 watched, 1.1 s after click at 160,605<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 160,605">

15. 👁 watched, 2.1 s after click at 160,605<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 160,605">

**The screen it ended on**, after: click at 160,605

<img src="final.png" width="512" alt="the six pages: the final screen">
