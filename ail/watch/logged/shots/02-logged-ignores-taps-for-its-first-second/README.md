# WatchLogged · logged ignores taps for its first second

✅ **Holds.** With Logged just shown, the reader list gave Dismiss, the time and Undo as disabled. Undo tapped in that first second did nothing: Logged still reads "Food at 2:49 PM", not "Undone". A background tap in the first second of an earlier food log was ignored too: Logged stayed, and Main then showed the feed kept ("just now"). The two taps were made on separate logs, because each tap moves the stepped clock on. About a second after Logged appeared, the list shows "Food at 2:49 PM · button" and "Undo · button" with no disabled state, so both can be tapped.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged ignores taps for its first second
Given a food feed logged on the watch just now
When the parent taps the background and Undo at once
Then Logged stays, Undo and the time can't be tapped, and the feed is kept
And a second after Logged appeared, Undo and the time can be tapped
```

**Test data**

- phone and watch reset with New: US, onboarding skipped
- watch clock set to 0.85 s a step
- food feeds logged on the watch at 2:49 PM, one for the background tap and one for the Undo tap
- a stray sleep at 2:49 PM from a voided first attempt, taken back with Undo
- an extra food feed at 2:49 PM from a missed attempt, taken back with Undo

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: click at 494,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 494,712">

5. after: click at 957,498<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 957,498">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,429">

8. after: click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 912,712">

9. after: click at 841,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 841,712">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 240,508<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 240,508">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 227,271<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,271">

16. after: click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,484">

17. after: click at 70,290<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 70,290">

18. after: click at 70,290<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 70,290">

19. after: click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,271">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. after: click at 227,271<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,271">

23. after: click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,484">

**The screen it ended on**, after: click at 240,508

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
