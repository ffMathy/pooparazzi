# Watch · main shows how long since the last feed and diaper

✅ **Holds.** Back on Main at 10:58, the Feed row shows the history icon and "just now", spoken "Feed. Last feed, food, just now, at 10:58 AM". The Diaper row shows the history icon and "just now", spoken "Diaper. Last diaper, pee, just now, at 10:58 AM". The title line reads "Pee just now", spoken "Last diaper, pee, just now".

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

- a food feed logged on the watch at 10:58 AM
- a pee diaper logged on the watch at 10:58 AM, after the feed

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: click at 227,484<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,484">

4. after: click at 227,250<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,250">

5. after: click at 76,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 76,712">

6. after: click at 227,376<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,376">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 133,254<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 133,254">

9. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,496">

10. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,496">

11. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,496">

12. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 227,496">

13. 👁 watched, 2.6 s after click at 227,496<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after click at 227,496">

14. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 227,496">

15. 👁 watched, 3.6 s after click at 227,496<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.6 s after click at 227,496">

16. 👁 watched, 4.1 s after click at 227,496<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.1 s after click at 227,496">

17. 👁 watched, 4.6 s after click at 227,496<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.6 s after click at 227,496">

18. 👁 watched, 5.1 s after click at 227,496<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 5.1 s after click at 227,496">

**The screen it ended on**, after: click at 227,496

<img src="final.png" width="512" alt="main shows how long since the last feed and diaper: the final screen">
