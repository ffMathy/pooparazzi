# WatchLogged · logged says the log is kept on the watch

✅ **Holds.** After the plain diaper was logged with the phone out of reach, Logged showed "Diaper at 12:19 AM" with the crossed-out phone sync icon, and the screen reader panel read that icon as "Saved on watch · will sync" (image).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged says the log is kept on the watch
Given a food feed logged on the watch ten seconds ago, with no phone in reach
When the parent logs a plain diaper change
Then Logged's sync icon is spoken "Saved on watch · will sync"
```

**Test data**

- a new watch with the phone set out of reach
- a food feed logged on the watch at 12:19 AM, about ten seconds before the diaper
- a plain diaper change (neither pee nor poop) logged on the watch at 12:19 AM

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 689,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 689,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. 👁 watched, 1.6 s after click at 227,483<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,483">

6. 👁 watched, 3.1 s after click at 227,483<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.1 s after click at 227,483">

7. 👁 watched, 4.6 s after click at 227,483<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 4.6 s after click at 227,483">

8. 👁 watched, 6.1 s after click at 227,483<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6.1 s after click at 227,483">

9. 👁 watched, 7.6 s after click at 227,483<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 7.6 s after click at 227,483">

10. 👁 watched, click at 227,376<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 227,376">

11. after: click at 227,483<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,483">

12. 👁 watched, 1.1 s after click at 227,497<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,497">

13. 👁 watched, 2.1 s after click at 227,497<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,497">

14. 👁 watched, 3.1 s after click at 227,497<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 227,497">

15. 👁 watched, 4.1 s after click at 227,497<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 227,497">

**The screen it ended on**, after: click at 227,497

<img src="final.png" width="512" alt="logged says the log is kept on the watch: the final screen">
