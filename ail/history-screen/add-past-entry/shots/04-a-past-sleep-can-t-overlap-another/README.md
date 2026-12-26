# AddPastEntry · a past sleep can't overlap another

✅ **Holds.** With a new sleep set yesterday from 1:30 PM to 3:00 PM (Duration 1h 30m), the sheet reads "Overlaps the 1:00 PM sleep. Sleeps can't overlap." Save is greyed out, and tapping it did nothing: the sheet stayed open and unchanged.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a past sleep can't overlap another
Given a sleep yesterday from 1:00 PM to 2:00 PM
When the parent sets a new sleep yesterday from 1:30 PM to 3:00 PM
Then it reads "Overlaps the 1:00 PM sleep. Sleeps can't overlap." and Save can't be tapped
```

**Test data**

- typed “1”
- typed “01”
- a sleep yesterday from 1:00 PM to 2:00 PM
- an unsaved new sleep yesterday from 1:30 PM to 3:00 PM

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 243,654<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 243,654">

3. after: click at 66,131<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 66,131">

4. after: click at 160,225<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,225">

5. after: click at 64,377<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 64,377">

6. after: press Backspace<br>
   <img src="step-06.png" width="512" alt="step 6: after: press Backspace">

7. after: type “1”<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “1”">

8. after: click at 64,147<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 64,147">

9. after: click at 84,67<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 84,67">

10. after: click at 200,162<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 200,162">

11. after: click at 159,315<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,315">

12. after: click at 252,83<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 252,83">

13. after: click at 250,377<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 250,377">

14. after: click at 160,384<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,384">

15. after: click at 241,233<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 241,233">

16. after: click at 159,151<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,151">

17. after: click at 252,83<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 252,83">

18. after: click at 250,377<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 250,377">

**The screen it ended on**, after: click at 234,615

<img src="final.png" width="512" alt="a past sleep can't overlap another: the final screen">
