# WatchLogged · logged closes after five seconds

✅ **Holds.** With nothing tapped on the watch, Logged still read "Food at 8:09 PM" 4.25 s after the log on the app's stepped clock (five steps of 0.85 s). After the sixth step (5.1 s) Main was back, with the Feed row reading "just now" (spoken "Last feed, food, just now, at 8:09 PM") while the watch still showed 8:09.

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

- a food feed logged on the watch at 8:09 PM, with the phone in reach

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. 👁 watched, 0.6 s after click at 200,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 200,484">

4. 👁 watched, 1.1 s after click at 200,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 200,484">

5. 👁 watched, 1.6 s after click at 200,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 200,484">

6. 👁 watched, 2.1 s after click at 200,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 200,484">

7. 👁 watched, 2.6 s after click at 200,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 200,484">

8. 👁 watched, 3.1 s after click at 200,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 200,484">

9. 👁 watched, 3.6 s after click at 200,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.6 s after click at 200,484">

10. 👁 watched, 4.1 s after click at 200,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.1 s after click at 200,484">

11. 👁 watched, 4.6 s after click at 200,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.6 s after click at 200,484">

12. 👁 watched, 5.1 s after click at 200,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 5.1 s after click at 200,484">

13. 👁 watched, 5.6 s after click at 200,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.6 s after click at 200,484">

14. 👁 watched, 6.1 s after click at 200,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 6.1 s after click at 200,484">

15. 👁 watched, 6.6 s after click at 200,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 6.6 s after click at 200,484">

16. 👁 watched, 7.1 s after click at 200,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 7.1 s after click at 200,484">

17. 👁 watched, 7.6 s after click at 200,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 7.6 s after click at 200,484">

18. 👁 watched, click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 950,712">

19. after: click at 200,484<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 200,484">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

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
