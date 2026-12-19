# EditSheet · a History row opens its entry

✅ **Holds.** Tapping the sleep row on yesterday opened "Edit sleep" with Close and Delete in the header and "Yesterday · Fri 18 Dec" under the title. Fell asleep shows the "Yesterday" chip and 1:00 PM; Woke up shows the "Yesterday" chip and 2:00 PM. Each has −5m, −1m, +1m and +5m. Below them it reads "Duration 1h 00m", then Cancel and Save.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a History row opens its entry
Given a sleep yesterday from 1:00 PM to 2:00 PM
When the parent taps its row on yesterday
Then "Edit sleep" opens with Delete, on "Yesterday ·" and yesterday's short date
And Fell asleep reads "Yesterday" and 1:00 PM, Woke up "Yesterday" and 2:00 PM, each with −5m, −1m, +1m and +5m
And it reads "Duration 1h 00m", then Cancel and Save
```

**Test data**

- a sleep yesterday (Fri 18 Dec) from 1:00 PM to 2:00 PM, added through Add past entry

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 243,654<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 243,654">

3. after: click at 65,126<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 65,126">

4. after: click at 145,224<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 145,224">

5. after: click at 200,162<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 200,162">

6. after: click at 158,151<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 158,151">

7. after: click at 250,377<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 250,377">

8. after: click at 145,383<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 145,383">

9. after: click at 230,192<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 230,192">

10. after: click at 158,151<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 158,151">

11. after: click at 250,377<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 250,377">

12. after: click at 233,615<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 233,615">

13. after: wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1 s">

**The screen it ended on**, after: click at 160,297

<img src="final.png" width="512" alt="a History row opens its entry: the final screen">
