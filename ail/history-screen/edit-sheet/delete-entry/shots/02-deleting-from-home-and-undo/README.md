# DeleteEntry · deleting from Home, and Undo

❌ **Does not hold.** I set up the Given three times: reinstalled with a feed logged 15m ago, then on Home tapped the Lamp ("Last fed 15m") to open its edit sheet. Each time, tapping Delete sent the app back to the onboarding screen ("Your baby", Skip for now). No receipt sheet appeared, so I never saw "Feed deleted" with Undo and Done, and there was no Undo to tap. After skipping onboarding, Home now shows the Lamp reading "No feeds yet" and a "Couldn't save · Tap to retry" button. The scenario expects the receipt "Feed deleted" with Undo and Done, then the notice "Undone" after Undo, with the Lamp counting from the feed again.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting from Home, and Undo
Given a feed logged 15 minutes ago with Just the time, its edit sheet open from the Lamp
When the parent taps Delete
Then the receipt reads "Feed deleted" with Undo and Done, with no nudges and no Edit, and the Lamp reads "No feeds yet"
And tapping Undo shows the notice "Undone" and the Lamp counts from the feed again
```

**Test data**

- typed “feed 15m”
- a fresh install (New: US) with one feed logged 15 minutes ago ("feed 15m")

**Steps** (35)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 15m” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 640,527">

5. after: click at 363,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,711">

6. after: click at 160,180<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,180">

7. after: click at 263,59<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 263,59">

8. after: click at 160,429<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,429">

9. after: click at 288,22<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 288,22">

10. after: click at 363,711<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 363,711">

11. after: click at 160,180<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,180">

12. after: click at 263,59<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 263,59">

13. after: click at 160,429<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,429">

14. after: click at 288,22<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 288,22">

15. after: click at 363,711<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 363,711">

16. after: click at 160,180<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 160,180">

17. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 263,59">

18. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 263,59">

19. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 263,59">

20. 👁 watched, click at 160,429<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 160,429">

21. after: click at 263,59<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 263,59">

22. after: click at 288,22<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 288,22">

23. 👁 watched, 2.1 s after click at 363,711<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 363,711">

24. 👁 watched, 4.1 s after click at 363,711<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.1 s after click at 363,711">

25. 👁 watched, 6.1 s after click at 363,711<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 6.1 s after click at 363,711">

26. 👁 watched, 8.1 s after click at 363,711<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 8.1 s after click at 363,711">

27. 👁 watched, click at 160,180<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 160,180">

28. after: click at 363,711<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 363,711">

29. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 263,59">

30. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 263,59">

31. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after click at 263,59">

32. 👁 watched, 2.1 s after click at 263,59<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 263,59">

33. 👁 watched, 2.6 s after click at 263,59<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.6 s after click at 263,59">

34. 👁 watched, click at 160,429<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 160,429">

35. after: click at 263,59<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 263,59">

**The screen it ended on**, after: click at 288,22

<img src="final.png" width="512" alt="deleting from Home, and Undo: the final screen">
