# Feeds · opening the Feed sheet

✅ **Holds.** After one tap on Feed from Home (baby awake, "No feeds yet"), the sheet "Feed" is open over 2:39 PM, the time now, with Cancel. It offers −15m, −10m, −5m and +5m; +5m is dimmed and the screen reader reads it as "5 minutes later · button, disabled". The rows are Breast "Then the sides, if you like", Bottle "Then milk or formula and the amount, if you like", Food and Just the time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: opening the Feed sheet
Given the baby is awake on Home with nothing logged
When the parent taps Feed
Then the sheet "Feed" opens over the time now, with Cancel
And it offers the nudges −15m, −10m, −5m and +5m, of which +5m can't be tapped
And it offers Breast "Then the sides, if you like", Bottle "Then milk or formula and the amount, if you like", Food and Just the time
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 2 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 2 s">

3. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.2 s after click at 288,23">

4. 👁 watched, click at 54,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 54,712">

5. 👁 watched, 1.1 s after click at 54,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 54,712">

6. 👁 watched, 2.1 s after click at 54,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 54,712">

7. after: click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 288,23">

8. 👁 watched, 1.1 s after click at 102,390<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 102,390">

9. 👁 watched, 2.3 s after click at 102,390<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.3 s after click at 102,390">

10. after: click at 102,390<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 102,390">

11. 👁 watched, 1.3 s after click at 516,330<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.3 s after click at 516,330">

12. 👁 watched, 2.1 s after click at 516,330<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 516,330">

13. 👁 watched, 3.2 s after click at 516,330<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.2 s after click at 516,330">

14. 👁 watched, click at 359,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 359,712">

15. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.6 s after click at 359,712">

16. 👁 watched, click at 160,429<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 160,429">

17. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 160,429">

18. 👁 watched, click at 288,23<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 288,23">

19. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.2 s after click at 288,23">

20. 👁 watched, click at 86,553<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 86,553">

21. 👁 watched, 1.1 s after click at 86,553<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 86,553">

22. 👁 watched, 2.1 s after click at 86,553<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 86,553">

23. 👁 watched, scroll down at 600,130<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, scroll down at 600,130">

**The screen it ended on**, after: click at 516,330

<img src="final.png" width="512" alt="opening the Feed sheet: the final screen">
