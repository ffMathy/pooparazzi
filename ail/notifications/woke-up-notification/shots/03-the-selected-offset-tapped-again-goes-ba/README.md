# WokeUpNotification · the selected offset tapped again goes back to the tapped time

✅ **Holds.** After tapping "✓ −10m" once, the notification reads "Woke up at 8:42 AM" again, the time Woke up was tapped, with "Slept 21m · 8:21 AM – 8:42 AM". Its buttons are "−5m", "−10m" and "−15m", none with a check (the system draws them in capitals, as the spec's look says).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the selected offset tapped again goes back to the tapped time
Given the woke-up notification moved with −10m
When the parent taps "✓ −10m"
Then it reads "Woke up at" the time Woke up was tapped again, with "−5m", "−10m" and "−15m"
```

**Test data**

- a running sleep started 20 minutes before setup, at 8:21 AM (logged with "sleep 20m to now")
- notifications allowed in the system settings
- the sleep ended with Woke up on its notification at 8:42 AM, then moved with −10m

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.7 s after click at 359,712">

3. 👁 watched, click at 258,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 258,712">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 53,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 53,712">

6. after: click at 289,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 289,27">

7. after: scroll down at 160,500<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 160,500">

8. after: click at 159,190<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,190">

9. after: click at 281,116<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 281,116">

10. after: click at 53,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 53,712">

11. after: click at 258,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 258,712">

12. after: click at 286,114<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 286,114">

13. 👁 watched, 1.1 s after click at 77,201<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 77,201">

14. 👁 watched, click at 286,114<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 286,114">

15. after: click at 77,201<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 77,201">

16. 👁 watched, 1.1 s after click at 113,201<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 113,201">

17. 👁 watched, click at 119,201<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 119,201">

18. 👁 watched, 1.1 s after click at 119,201<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 119,201">

19. 👁 watched, 2.1 s after click at 119,201<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 119,201">

**The screen it ended on**, after: click at 113,201

<img src="final.png" width="512" alt="the selected offset tapped again goes back to the tapped time: the final screen">
