# WatchBottle · saving a bottle

✅ **Holds.** With Formula and 4.5 fl oz chosen, Save showed Logged reading "Bottle at 4:45 AM" (the time of the Feed tap) over "Formula · 4.5 fl oz". With nothing chosen, Logged now reads "Bottle at 4:46 AM" (the time of that Feed tap) with no contents or amount line; the screen reader list goes straight from it to the sync icon and Undo.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving a bottle
Given Bottle with Formula and 4.5 fl oz chosen
When the parent taps Save
Then Logged reads "Bottle at" the time of the Feed tap over "Formula · 4.5 fl oz"
And with nothing chosen, Logged reads "Bottle at" that time with no second line
```

**Test data**

- a bottle logged on a new watch at 4:45 AM with Formula and 4.5 fl oz
- a bottle logged on a new watch at 4:46 AM with no contents and no amount

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,376">

5. after: click at 200,358<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 200,358">

6. after: scroll down at 227,300<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 227,300">

7. after: scroll down at 227,300<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 227,300">

8. after: click at 352,378<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 352,378">

9. after: click at 361,286<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 361,286">

10. after: click at 227,500<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,500">

11. after: click at 572,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 572,712">

12. after: click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,271">

13. after: click at 227,376<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,376">

**The screen it ended on**, after: click at 227,500

<img src="final.png" width="512" alt="saving a bottle: the final screen">
