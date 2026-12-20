# StatisticsChart · pressing a bar shows its day, value and kinds

❌ **Does not hold.** A plain press on yesterday's bar (Sat 19 Dec, at 285,480) never showed the readout. Across eight presses the chart kept showing "20 Nov" and "19 Dec" with the legend "Poop only 1.3" / "Pee + poop 0.0". Only a press-and-drag on the same bar brought up "Sat 19 Dec · 2" with "Poop only 2" / "Pee + poop 0", and the next press took them away (the screen now shows "20 Nov", "19 Dec", "Poop only 1.3", "Pee + poop 0.0"). The scenario says pressing yesterday's bar shows its short date, "· 2" and the legend "Poop only 2" and "Pee + poop 0"; a simple press does not.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pressing a bar shows its day, value and kinds
Given the same poops
When the parent presses yesterday's bar, then presses it again
Then the dates make way for yesterday's short date and "· 2", the legend reads "Poop only 2" and "Pee + poop 0", and the second press takes them away
```

**Test data**

- poop diapers at 9:00 on Wed 16, Thu 17, Fri 18 and Sat 19 Dec, and one at 13:00 on Sat 19 Dec (now Sun 20 Dec)

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 285,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 285,480">

3. after: click at 285,480<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 285,480">

4. after: click at 285,480<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 285,480">

5. after: click at 285,480<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 285,480">

6. after: click at 285,480<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 285,480">

7. after: click at 285,480<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 285,480">

8. 👁 watched, 0.6 s after click at 285,480<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 285,480">

9. 👁 watched, 1.1 s after click at 285,480<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 285,480">

10. 👁 watched, click at 285,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 285,480">

11. 👁 watched, 0.6 s after click at 285,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 285,480">

12. 👁 watched, 1.1 s after click at 285,480<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 285,480">

13. 👁 watched, drag from 285,470 to 286,480<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, drag from 285,470 to 286,480">

14. 👁 watched, 0.6 s after drag from 285,470 to 286,480<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after drag from 285,470 to 286,480">

15. 👁 watched, 1.1 s after drag from 285,470 to 286,480<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after drag from 285,470 to 286,480">

16. 👁 watched, click at 285,480<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 285,480">

17. 👁 watched, 0.6 s after click at 285,480<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 285,480">

18. 👁 watched, 1.1 s after click at 285,480<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 285,480">

19. 👁 watched, 1.6 s after click at 285,480<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 285,480">

**The screen it ended on**, after: click at 285,480

<img src="final.png" width="512" alt="pressing a bar shows its day, value and kinds: the final screen">
