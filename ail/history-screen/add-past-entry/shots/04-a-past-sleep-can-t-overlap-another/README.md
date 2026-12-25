# AddPastEntry · a past sleep can't overlap another

✅ **Holds.** With a sleep yesterday from 1:00 PM to 2:00 PM already logged, setting a new sleep yesterday from 1:30 PM to 3:00 PM shows "Overlaps the 1:00 PM sleep. Sleeps can't overlap." Save is greyed out, and tapping it did nothing: the sheet stayed open with the same times and message.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a past sleep can't overlap another
Given a sleep yesterday from 1:00 PM to 2:00 PM
When the parent sets a new sleep yesterday from 1:30 PM to 3:00 PM
Then it reads "Overlaps the 1:00 PM sleep. Sleeps can't overlap." and Save can't be tapped
```

**Test data**

- typed “01”
- typed “1”
- typed “30”
- a sleep yesterday (Thu 24 Dec) from 1:00 PM to 2:00 PM, already logged
- an unsaved new sleep yesterday from 1:30 PM to 3:00 PM, entered in the Add past entry sheet

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 243,654<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 243,654">

3. after: click at 65,127<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 65,127">

4. after: click at 148,225<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 148,225">

5. after: click at 64,377<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 64,377">

6. after: type “01” at 83,64<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “01” at 83,64">

7. after: click at 83,64<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 83,64">

8. after: type “1”<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “1”">

9. after: press Backspace<br>
   <img src="step-09.png" width="512" alt="step 9: after: press Backspace">

10. after: click at 182,64<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 182,64">

11. after: press Backspace<br>
   <img src="step-11.png" width="512" alt="step 11: after: press Backspace">

12. after: click at 182,64<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 182,64">

13. after: press Delete<br>
   <img src="step-13.png" width="512" alt="step 13: after: press Delete">

14. after: click at 64,147<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 64,147">

15. after: click at 182,66<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 182,66">

16. after: click at 159,315<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,315">

17. after: click at 252,83<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 252,83">

18. after: click at 250,377<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 250,377">

19. after: click at 148,384<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 148,384">

20. after: click at 241,233<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 241,233">

21. after: click at 159,151<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,151">

22. after: click at 252,83<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 252,83">

23. after: click at 250,377<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 250,377">

**The screen it ended on**, after: click at 233,615

<img src="final.png" width="512" alt="a past sleep can't overlap another: the final screen">
