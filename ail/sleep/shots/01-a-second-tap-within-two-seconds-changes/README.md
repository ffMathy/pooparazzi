# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** I tapped Woke up once, under two seconds after the sleep started and more than 600 ms after its receipt closed with Done. The tap changed nothing: Home still shows "Asleep" since 11:47 PM and the button still reads "Woke up". In the watched screens, a notice took Today's place reading "Asleep" over "Already asleep since 11:47 PM", the sleep's start. About two seconds later it is gone, and Today shows again with the sleep still running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing
Given a sleep started a second ago, its receipt closed with Done
When the parent taps Woke up
Then the sleep keeps running and the sleep button still reads "Woke up"
And the notice reads "Asleep" over "Already asleep since" the sleep's start
And two seconds later the notice is gone
```

**Test data**

- a sleep started at 11:47 PM and left running (the earlier test sleeps were ended or cancelled)

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 787,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 787,712">

5. after: click at 918,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 918,712">

6. after: click at 918,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 918,712">

7. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 159,641">

8. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,641">

9. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 159,641">

10. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 159,641">

11. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 159,641">

12. 👁 watched, click at 918,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 918,712">

13. after: click at 159,641<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,641">

14. after: click at 918,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 918,712">

15. after: click at 787,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 787,712">

16. after: click at 918,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 918,712">

17. after: click at 918,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 918,712">

18. after: click at 918,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 918,712">

19. after: click at 918,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 918,712">

20. after: click at 918,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 918,712">

21. after: click at 918,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 918,712">

22. 👁 watched, 0.5 s after click at 159,641<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.5 s after click at 159,641">

23. 👁 watched, 0.9 s after click at 159,641<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.9 s after click at 159,641">

24. 👁 watched, 1.3 s after click at 159,641<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.3 s after click at 159,641">

25. 👁 watched, 1.7 s after click at 159,641<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.7 s after click at 159,641">

26. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 159,641">

27. 👁 watched, 2.5 s after click at 159,641<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.5 s after click at 159,641">

28. 👁 watched, click at 918,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 918,712">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
