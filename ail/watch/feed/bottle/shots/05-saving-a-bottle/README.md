# WatchBottle · saving a bottle

✅ **Holds.** With Formula and 4.5 fl oz chosen, Save showed Logged reading "Bottle at 9:57 PM" (the time of the Feed tap, though Save was tapped at 9:58) over "Formula · 4.5 fl oz". With nothing chosen, Save showed Logged reading "Bottle at 9:58 PM", the time of that Feed tap, with no second line: only the synced-with-phone icon and Undo follow it.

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

- a bottle at 9:57 PM with Formula and 4.5 fl oz, logged on a new watch
- a bottle at 9:58 PM with no contents and no amount

**Steps** (26)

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

7. after: scroll down at 227,300<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 227,300">

8. after: click at 227,380<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,380">

9. after: click at 361,286<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 361,286">

10. after: click at 361,286<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 361,286">

11. after: click at 361,286<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 361,286">

12. 👁 watched, 0.6 s after click at 227,500<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,500">

13. 👁 watched, 1.1 s after click at 227,500<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,500">

14. 👁 watched, 1.6 s after click at 227,500<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 227,500">

15. 👁 watched, 2.1 s after click at 227,500<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 227,500">

16. 👁 watched, 2.6 s after click at 227,500<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 227,500">

17. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 227,500">

18. after: click at 227,500<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,500">

19. after: click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,271">

20. after: click at 227,376<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,376">

21. 👁 watched, 0.6 s after click at 227,500<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 227,500">

22. 👁 watched, 1.1 s after click at 227,500<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 227,500">

23. 👁 watched, 1.6 s after click at 227,500<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 227,500">

24. 👁 watched, 2.1 s after click at 227,500<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 227,500">

25. 👁 watched, 2.6 s after click at 227,500<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.6 s after click at 227,500">

26. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 227,500">

**The screen it ended on**, after: click at 227,500

<img src="final.png" width="512" alt="saving a bottle: the final screen">
