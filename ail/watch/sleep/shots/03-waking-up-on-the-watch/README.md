# WatchSleep · waking up on the watch

✅ **Holds.** After one tap on Woke up at 12:05, Logged read "Woke up at 12:05 PM" over "Slept 10m", spoken "Slept 10 minutes", with an Undo button (watched screens 1-5). Once Logged closed, the sleep edge button reads "Start sleep", with the state "Awake since 12:05 PM" in the screen reader's list, and the watch clock shows 12:05.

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

- a sleep started on the watch at 12:00 PM, its start moved to 11:55 AM through Time, so it was 10 minutes old at 12:05 PM
- that sleep ended with Woke up at 12:05 PM

**Steps** (15)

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

6. after: wait 15 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 15 s">

7. 👁 watched, 1.1 s after click at 228,490<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 228,490">

8. 👁 watched, 2.1 s after click at 228,490<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 228,490">

9. 👁 watched, 3.1 s after click at 228,490<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 228,490">

10. 👁 watched, 4.1 s after click at 228,490<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.1 s after click at 228,490">

11. 👁 watched, 5.1 s after click at 228,490<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 5.1 s after click at 228,490">

12. 👁 watched, 6.1 s after click at 228,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 6.1 s after click at 228,490">

13. 👁 watched, 7.1 s after click at 228,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 7.1 s after click at 228,490">

14. 👁 watched, 8.1 s after click at 228,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 8.1 s after click at 228,490">

15. 👁 watched, 9.1 s after click at 228,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 9.1 s after click at 228,490">

**The screen it ended on**, after: click at 228,490

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
