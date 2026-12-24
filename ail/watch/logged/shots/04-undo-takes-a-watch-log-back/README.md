# WatchLogged · undo takes a watch log back

✅ **Holds.** With Logged showing for a food feed and past its first second, tapping Undo showed a screen reading "Undone". On the stepped clock (0.85 s a step), Main was back by the next step, which is consistent with a second and a half at that resolution. The Feed row reads "No feeds yet", and the screen reader list says "Feed. No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undo takes a watch log back
Given Logged for a food feed, after its first second
When the parent taps Undo
Then Undone reads "Undone"
And a second and a half later Main is back, the Feed row reading "No feeds yet"
```

**Test data**

- a new watch with no feeds, diapers or sleeps logged
- a food feed logged on the watch at 3:29 AM, then taken back with Undo

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.5 s after click at 227,483<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 227,483">

5. 👁 watched, 0.9 s after click at 227,483<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 227,483">

6. 👁 watched, 1.3 s after click at 227,483<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 227,483">

7. after: click at 227,483<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,483">

8. 👁 watched, 0.3 s after click at 227,510<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.3 s after click at 227,510">

9. 👁 watched, 0.6 s after click at 227,510<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,510">

10. 👁 watched, 0.8 s after click at 227,510<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.8 s after click at 227,510">

11. 👁 watched, 1.1 s after click at 227,510<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,510">

12. 👁 watched, 1.3 s after click at 227,510<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.3 s after click at 227,510">

13. 👁 watched, 1.6 s after click at 227,510<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,510">

14. 👁 watched, 1.8 s after click at 227,510<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.8 s after click at 227,510">

15. 👁 watched, 2.1 s after click at 227,510<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 227,510">

16. 👁 watched, 2.3 s after click at 227,510<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.3 s after click at 227,510">

17. 👁 watched, 2.6 s after click at 227,510<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 227,510">

18. 👁 watched, 2.8 s after click at 227,510<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.8 s after click at 227,510">

19. 👁 watched, 3.1 s after click at 227,510<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 227,510">

20. 👁 watched, 3.3 s after click at 227,510<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.3 s after click at 227,510">

21. 👁 watched, 3.6 s after click at 227,510<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.6 s after click at 227,510">

22. after: click at 227,510<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,510">

23. after: click at 841,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 841,712">

24. after: click at 572,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 572,712">

25. after: click at 841,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 841,712">

26. after: click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 950,712">

27. after: click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 950,712">

28. after: click at 227,510<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 227,510">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undo takes a watch log back: the final screen">
