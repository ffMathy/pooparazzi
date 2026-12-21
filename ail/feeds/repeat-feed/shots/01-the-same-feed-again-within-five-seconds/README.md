# RepeatFeed · the same feed again within five seconds

✅ **Holds.** After the second Feed &gt; Food tap within five seconds of the first, a notice card showed in place of Today: "Food" over "Already logged at 6:41 PM", the first feed's time (watched screens 1–2 here, and earlier). Once time stepped on, the notice was gone and Today came back showing "1 feed", 0 pee, 0 poop. The TalkBack list also reads "Today: 1 feed". The "Couldn't save" chip is the phone having no Play services, which the harness explains.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same feed again within five seconds
Given Food logged from the Feed sheet a moment ago
When the parent taps Feed again within five seconds of the first tap on Feed, and taps Food
Then the notice reads "Food" over "Already logged at" the first feed's time
And Today still counts 1 feed
And two seconds later the notice is gone
```

**Test data**

- a fresh US install with onboarding skipped and the clock stepped; Food logged from the Feed sheet at 6:41 PM, then Feed &gt; Food again within 5 s

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 158,575<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 158,575">

7. after: click at 363,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 363,712">

8. after: click at 788,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 788,712">

9. after: click at 918,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 918,712">

10. after: click at 288,22<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 288,22">

11. after: click at 26,26<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 26,26">

12. after: click at 918,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 918,712">

13. after: click at 918,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 918,712">

14. after: click at 918,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 918,712">

15. 👁 watched, 0.6 s after click at 158,575<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 158,575">

16. 👁 watched, 1.1 s after click at 158,575<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 158,575">

17. 👁 watched, 1.7 s after click at 158,575<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.7 s after click at 158,575">

18. 👁 watched, 2.2 s after click at 158,575<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.2 s after click at 158,575">

19. 👁 watched, 2.7 s after click at 158,575<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.7 s after click at 158,575">

20. 👁 watched, click at 918,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 918,712">

21. 👁 watched, 0.7 s after click at 918,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.7 s after click at 918,712">

22. 👁 watched, 1.2 s after click at 918,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.2 s after click at 918,712">

23. 👁 watched, 1.7 s after click at 918,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.7 s after click at 918,712">

24. 👁 watched, 2.2 s after click at 918,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.2 s after click at 918,712">

25. 👁 watched, 2.7 s after click at 918,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.7 s after click at 918,712">

26. 👁 watched, click at 918,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 918,712">

27. 👁 watched, 0.7 s after click at 918,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.7 s after click at 918,712">

28. 👁 watched, 1.2 s after click at 918,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.2 s after click at 918,712">

29. 👁 watched, 1.7 s after click at 918,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.7 s after click at 918,712">

**The screen it ended on**, after: click at 158,575

<img src="final.png" width="512" alt="the same feed again within five seconds: the final screen">
