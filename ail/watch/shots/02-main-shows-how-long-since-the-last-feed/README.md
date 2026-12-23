# Watch · main shows how long since the last feed and diaper

✅ **Holds.** Back on Main at 11:30, the Feed row reads "1m" after the history icon, spoken "Feed. Last feed, food, 1 minute ago, at 11:29 PM". The Diaper row reads "just now" after the history icon, spoken "Diaper. Last diaper, pee, just now, at 11:30 PM". The title line reads "Pee just now", spoken "Last diaper, pee, just now".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main shows how long since the last feed and diaper
Given a food feed and then a pee logged on the watch a moment ago
When the parent is back on Main
Then the Feed row reads how long since the feed in clock minutes ("just now" within its minute) after the history icon, spoken "Feed. Last feed, food," that duration ", at" the feed's time
And the Diaper row reads how long since the pee the same way, spoken "Diaper. Last diaper, pee," that duration ", at" the pee's time
And the title line is the last diaper, spoken "Last diaper, pee, just now"
```

**Test data**

- a food feed logged on the watch at 11:29 PM
- a pee diaper logged on the watch at 11:29 PM
- a second pee diaper logged on the watch at 11:30 PM, to see the title within its minute

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 227,376<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,376">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 133,254<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 133,254">

8. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 227,496">

9. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,496">

10. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 227,496">

11. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 227,496">

12. 👁 watched, 2.6 s after click at 227,496<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after click at 227,496">

13. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 227,496">

14. after: click at 227,496<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,496">

15. after: click at 227,376<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,376">

16. after: click at 133,254<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 133,254">

17. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 227,496">

18. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 227,496">

19. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 227,496">

20. 👁 watched, 4.1 s after click at 227,496<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 227,496">

21. 👁 watched, 5.1 s after click at 227,496<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.1 s after click at 227,496">

22. 👁 watched, 6.1 s after click at 227,496<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.1 s after click at 227,496">

23. 👁 watched, 7.1 s after click at 227,496<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 7.1 s after click at 227,496">

**The screen it ended on**, after: click at 227,496

<img src="final.png" width="512" alt="main shows how long since the last feed and diaper: the final screen">
