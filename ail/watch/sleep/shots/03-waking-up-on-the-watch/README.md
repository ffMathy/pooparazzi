# WatchSleep · waking up on the watch

✅ **Holds.** After tapping Woke up at 10:17, Logged read "Woke up at 10:17 PM" over "Slept 10m", spoken "Slept 10 minutes", with an Undo button. Once Logged closed by itself, Main's sleep edge button read "Start sleep", with the spoken state "Awake since 10:17 PM" (the clock showed 10:17, and has since turned to 10:18).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up on the watch
Given a sleep that started 10 minutes ago
When the parent taps Woke up
Then Logged reads "Woke up at" the time now over "Slept 10m", spoken "Slept 10 minutes", with Undo
And once Logged has closed, the sleep edge button reads "Start sleep", in the state "Awake since" the time now
```

**Test data**

- a sleep started on the watch at 10:12 PM, its start moved back 5 minutes to 10:07 PM in Time, so it was 10 minutes old at 10:17 PM

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 228,191<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 228,191">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: click at 228,508<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 228,508">

6. 👁 watched, 0.6 s after click at 228,480<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 228,480">

7. 👁 watched, 1.1 s after click at 228,480<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 228,480">

8. 👁 watched, 1.6 s after click at 228,480<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 228,480">

9. 👁 watched, 2.1 s after click at 228,480<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 228,480">

10. 👁 watched, 2.6 s after click at 228,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after click at 228,480">

11. 👁 watched, 3.1 s after click at 228,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 228,480">

12. 👁 watched, 3.6 s after click at 228,480<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.6 s after click at 228,480">

13. 👁 watched, 4.1 s after click at 228,480<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 4.1 s after click at 228,480">

14. 👁 watched, 4.6 s after click at 228,480<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 4.6 s after click at 228,480">

15. 👁 watched, 5.1 s after click at 228,480<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 5.1 s after click at 228,480">

16. 👁 watched, 5.6 s after click at 228,480<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.6 s after click at 228,480">

17. 👁 watched, 6.1 s after click at 228,480<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 6.1 s after click at 228,480">

18. 👁 watched, 6.6 s after click at 228,480<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 6.6 s after click at 228,480">

19. 👁 watched, 7.1 s after click at 228,480<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 7.1 s after click at 228,480">

20. 👁 watched, 7.6 s after click at 228,480<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 7.6 s after click at 228,480">

21. 👁 watched, 8.1 s after click at 228,480<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 8.1 s after click at 228,480">

**The screen it ended on**, after: click at 228,480

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
