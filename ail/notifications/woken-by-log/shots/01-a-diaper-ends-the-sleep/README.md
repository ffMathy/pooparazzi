# WokenByLog · a diaper ends the sleep

✅ **Holds.** With notifications allowed and a sleep running since 2:16 AM, saving a pee at 2:37 AM gave a notification "Woke up at 2:37 AM" over "The diaper change ended the sleep · Slept 21m" (21m matches 2:16 to 2:37; a minute passed during setup). Expanded it reads "The diaper change ended the sleep", "Slept 21m · 2:16 AM – 2:37 AM", "Pee just now · 2:37 AM", "Today · 0 feeds · 1 pee · 0 poop · 21m sleep", with the buttons −5m, −10m and −15m (drawn in capitals, read by the screen reader as "−5m", "−10m", "−15m").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper ends the sleep
Given notifications allowed, and a sleep started 20 minutes ago
When the parent logs a pee on Home's Diaper sheet now
Then the shade shows "Woke up at" the time now, over "The diaper change ended the sleep · Slept" the sleep's length ("Slept 20m")
And expanded it reads "The diaper change ended the sleep", then "Slept" its length "·" its start "–" its end, then "Pee" how long since the change in clock minutes ("just now" within its minute, "1m ago" once it turns) "·" the time, then the Today line
And it has the buttons "−5m", "−10m" and "−15m"
```

**Test data**

- typed “sleep 20m to now”
- a fresh US install with notifications switched on in Manage
- a running sleep started 20 minutes before the install's log, at 2:16 AM
- a pee logged on Home's Diaper sheet at 2:37 AM

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,489">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 20m to now” at 630,489<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 630,489">

5. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.6 s after click at 359,712">

6. 👁 watched, click at 233,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 233,553">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 87,566<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 87,566">

9. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 233,647">

10. 👁 watched, click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 258,712">

11. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 258,712">

12. 👁 watched, click at 159,143<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,143">

13. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,143">

14. 👁 watched, click at 281,116<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 281,116">

15. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 281,116">

16. 👁 watched, click at 359,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 359,712">

17. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.2 s after click at 359,712">

18. 👁 watched, click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 258,712">

19. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 258,712">

20. 👁 watched, click at 159,143<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 159,143">

21. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 159,143">

22. 👁 watched, click at 281,116<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 281,116">

23. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 281,116">

24. 👁 watched, click at 53,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 53,712">

25. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 53,712">

26. 👁 watched, click at 53,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 53,712">

27. 👁 watched, 1.3 s after click at 53,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.3 s after click at 53,712">

28. 👁 watched, click at 233,553<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 233,553">

29. after: click at 233,647<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 233,647">

30. after: click at 87,566<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 87,566">

31. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 233,647">

32. 👁 watched, click at 258,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 258,712">

33. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 258,712">

34. 👁 watched, click at 286,114<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 286,114">

35. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 286,114">

36. 👁 watched, 2.1 s after click at 286,114<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 286,114">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper ends the sleep: the final screen">
