# WatchLogged · logged says the log is kept on the watch

✅ **Holds.** With the phone out of reach and a food feed logged about ten seconds earlier, logging a plain diaper showed Logged "Diaper at 7:11 PM" with the sync icon under the time pill, and the screen reader list reads it as "Saved on watch · will sync" (image).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged says the log is kept on the watch
Given a food feed logged on the watch ten seconds ago, with no phone in reach
When the parent logs a plain diaper change
Then Logged's sync icon is spoken "Saved on watch · will sync"
```

**Test data**

- a new watch with the phone switched out of reach
- a food feed logged on the watch at 7:10 PM
- a plain diaper change (nothing checked) logged on the watch at 7:11 PM, about ten seconds after the feed

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 689,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 689,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,484">

6. after: let 10 s pass<br>
   <img src="step-06.png" width="512" alt="step 6: after: let 10 s pass">

7. after: click at 227,376<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,376">

8. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 227,496">

9. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,496">

10. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 227,496">

11. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 227,496">

12. 👁 watched, 2.6 s after click at 227,496<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after click at 227,496">

13. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 227,496">

**The screen it ended on**, after: click at 227,496

<img src="final.png" width="512" alt="logged says the log is kept on the watch: the final screen">
