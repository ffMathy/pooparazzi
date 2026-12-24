# Introduction · back on the first page can't be tapped

✅ **Holds.** On the introduction's first page the screen reader listed "Skip" as a button, "Next" as a button and "Back" as a button, disabled. Tapping Back's place under Next changed nothing over 2 s of watching: it stayed on page 1. Tapping Next turned to page 2, "Sleep", and, back on page 1, tapping Skip closed the introduction and Home shows now ("Last fed", "No feeds yet", Feed, Diaper, Start sleep).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back on the first page can't be tapped
Given the introduction on its first page
Then Skip and Next can be tapped, and Back is there but can't be tapped
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (20)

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

7. 👁 watched, 0.6 s after click at 159,650<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 159,650">

8. 👁 watched, 1.1 s after click at 159,650<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,650">

9. 👁 watched, 1.6 s after click at 159,650<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 159,650">

10. 👁 watched, click at 159,605<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,605">

11. 👁 watched, 0.6 s after click at 159,605<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 159,605">

12. 👁 watched, 1.1 s after click at 159,605<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 159,605">

13. 👁 watched, click at 159,650<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 159,650">

14. 👁 watched, 0.6 s after click at 159,650<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 159,650">

15. 👁 watched, 1.1 s after click at 159,650<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 159,650">

16. 👁 watched, click at 288,22<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 288,22">

17. 👁 watched, 0.7 s after click at 288,22<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.7 s after click at 288,22">

18. 👁 watched, 1.1 s after click at 288,22<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 288,22">

19. 👁 watched, 1.7 s after click at 288,22<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.7 s after click at 288,22">

20. 👁 watched, 2.1 s after click at 288,22<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 288,22">

**The screen it ended on**, after: click at 159,650

<img src="final.png" width="512" alt="back on the first page can't be tapped: the final screen">
