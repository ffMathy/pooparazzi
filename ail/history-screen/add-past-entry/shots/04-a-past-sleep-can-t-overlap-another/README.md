# AddPastEntry · a past sleep can't overlap another

✅ **Holds.** With the existing sleep yesterday from 1:00 PM to 2:00 PM, the new sleep is set to Fell asleep Yesterday 1:30 PM and Woke up Yesterday 3:00 PM. The sheet reads "Overlaps the 1:00 PM sleep. Sleeps can't overlap." and the Save button is shown greyed out, so it can't be tapped.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a past sleep can't overlap another
Given a sleep yesterday from 1:00 PM to 2:00 PM
When the parent sets a new sleep yesterday from 1:30 PM to 3:00 PM
Then it reads "Overlaps the 1:00 PM sleep. Sleeps can't overlap." and Save can't be tapped
```

**Test data**

- a sleep yesterday (Sat 19 Dec) from 1:00 PM to 2:00 PM, listed on History as "Sleep, 1 hour, 1:00 PM to 2:00 PM"

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 243,654<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 243,654">

3. after: click at 65,128<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 65,128">

4. after: click at 160,224<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,224">

5. after: click at 200,162<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 200,162">

6. after: click at 158,315<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 158,315">

7. after: click at 252,82<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 252,82">

8. after: click at 250,377<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 250,377">

9. after: click at 147,383<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 147,383">

10. after: click at 240,233<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 240,233">

11. after: click at 158,151<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 158,151">

12. after: click at 252,82<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 252,82">

**The screen it ended on**, after: click at 250,377

<img src="final.png" width="512" alt="a past sleep can't overlap another: the final screen">
