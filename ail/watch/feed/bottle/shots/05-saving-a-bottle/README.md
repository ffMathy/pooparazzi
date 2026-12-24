# WatchBottle · saving a bottle

✅ **Holds.** After Save with Formula and 4.5 fl oz chosen, Logged read "Bottle at 1:01 PM" (the time of the Feed tap) over "Formula · 4.5 fl oz". After a second Save with nothing chosen, Logged read "Bottle at 1:02 PM" (the time of that Feed tap, though the clock was already at 1:03) with no second line; the screen reader list also shows no details line.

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

- a bottle at 1:01 PM with Formula and 4.5 fl oz, logged on a new watch
- a second bottle at 1:02 PM with no contents and no amount chosen

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,376">

5. after: click at 227,358<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,358">

6. after: scroll down at 227,300<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 227,300">

7. after: click at 384,445<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 384,445">

8. after: click at 361,358<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 361,358">

9. 👁 watched, 0.6 s after click at 227,500<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,500">

10. 👁 watched, 1.1 s after click at 227,500<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,500">

11. 👁 watched, 1.6 s after click at 227,500<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,500">

12. 👁 watched, 2.1 s after click at 227,500<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 227,500">

13. 👁 watched, 2.6 s after click at 227,500<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after click at 227,500">

14. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 227,500">

15. after: click at 227,500<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,500">

16. after: click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,271">

17. after: click at 227,376<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,376">

18. 👁 watched, 0.6 s after click at 227,500<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,500">

19. 👁 watched, 1.1 s after click at 227,500<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,500">

20. 👁 watched, 1.6 s after click at 227,500<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 227,500">

21. 👁 watched, 2.1 s after click at 227,500<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 227,500">

22. 👁 watched, 2.6 s after click at 227,500<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.6 s after click at 227,500">

23. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after click at 227,500">

**The screen it ended on**, after: click at 227,500

<img src="final.png" width="512" alt="saving a bottle: the final screen">
