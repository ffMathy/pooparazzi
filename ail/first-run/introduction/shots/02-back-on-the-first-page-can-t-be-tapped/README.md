# Introduction · back on the first page can't be tapped

✅ **Holds.** On the first page ("Welcome to Pooparazzi", Page 1 of 6) the screen reader lists Skip and Next as buttons and "Back · button, disabled". Tapping Next went to page 2, tapping Skip closed the introduction to Home, and tapping Back's place under Next left it on page 1 of 6.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back on the first page can't be tapped
Given the introduction on its first page
Then Skip and Next can be tapped, and Back is there but can't be tapped
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,650<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,650">

3. after: click at 159,650<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,650">

4. after: click at 159,650<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,650">

5. after: click at 159,650<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,650">

6. after: click at 159,650<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,650">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

8. after: click at 159,650<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,650">

9. 👁 watched, 0.6 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 288,23">

10. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 288,23">

11. 👁 watched, 1.6 s after click at 288,23<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 288,23">

12. 👁 watched, click at 289,26<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 289,26">

13. after: click at 288,23<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 288,23">

14. after: scroll down at 159,450<br>
   <img src="step-14.png" width="512" alt="step 14: after: scroll down at 159,450">

15. after: click at 159,312<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,312">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="back on the first page can't be tapped: the final screen">
