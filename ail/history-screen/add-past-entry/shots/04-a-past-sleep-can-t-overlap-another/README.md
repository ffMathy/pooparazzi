# AddPastEntry · a past sleep can't overlap another

✅ **Holds.** In the Add past entry sheet with Sleep picked, Fell asleep reads "Yesterday" 1:30 PM and Woke up reads "Yesterday" 3:00 PM. The sheet reads "Overlaps the 1:00 PM sleep. Sleeps can't overlap." and the Save button is greyed out (disabled). The existing sleep yesterday from 1:00 PM to 2:00 PM was seen listed on History before the sheet was opened.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a past sleep can't overlap another
Given a sleep yesterday from 1:00 PM to 2:00 PM
When the parent sets a new sleep yesterday from 1:30 PM to 3:00 PM
Then it reads "Overlaps the 1:00 PM sleep. Sleeps can't overlap." and Save can't be tapped
```

**Test data**

- a sleep yesterday (Sun 20 Dec) from 1:00 PM to 2:00 PM, already on History

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 65,124<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 65,124">

4. after: click at 146,224<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 146,224">

5. after: click at 201,162<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 201,162">

6. after: click at 158,315<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 158,315">

7. after: click at 250,377<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 250,377">

8. after: click at 146,383<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 146,383">

9. after: click at 241,233<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 241,233">

10. after: click at 158,151<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 158,151">

**The screen it ended on**, after: click at 250,377

<img src="final.png" width="512" alt="a past sleep can't overlap another: the final screen">
