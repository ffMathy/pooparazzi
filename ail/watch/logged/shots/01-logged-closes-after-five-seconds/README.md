# WatchLogged · logged closes after five seconds

✅ **Holds.** With nothing touched on the watch, Logged still read "Food at 6:57 PM" about 4.2 s after it appeared (arc about 17% left). Once the arc had run out past five seconds, Logged closed by itself and Main was back. Its Feed row reads "2m" (spoken "Last feed, food, 2 minutes ago, at 6:57 PM") with the watch's clock at 6:59, which is the correct number of clock minutes since the feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged closes after five seconds
Given a food feed logged on the watch just now
When the parent does nothing
Then Logged still reads "Food at" its time four seconds later
And after five seconds Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a newly reset watch, with the harness clock on 0.85 s steps
- a food feed logged on the watch at 6:57 PM (Feed row, then Food)

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.5 s">

6. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 950,712">

7. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 950,712">

8. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 950,712">

9. 👁 watched, click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 950,712">

10. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 950,712">

11. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 950,712">

12. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 950,712">

13. 👁 watched, click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 950,712">

14. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 950,712">

15. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 950,712">

16. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 950,712">

17. 👁 watched, click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 950,712">

18. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 950,712">

19. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 950,712">

20. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 950,712">

21. 👁 watched, click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 950,712">

22. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 950,712">

23. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 950,712">

24. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 950,712">

25. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="logged closes after five seconds: the final screen">
