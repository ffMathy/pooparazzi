# ReviewPrompt · a new install is not asked

✅ **Holds.** On a new install with the first run skipped and a sleep started and ended, Home sat idle for about 5 s (longer than the 1.5 s the prompt waits). All five watched screens and the current one show only Home (Last fed, Today, Feed, Diaper, Start sleep). No "Enjoying Pooparazzi?" dialog appears, and the screen reader list doesn't have it either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- a new US install with the first run skipped
- one sleep started at 5:15 AM and ended with Woke up less than a minute later (the app said "Sleep cancelled", Slept &lt;1m)

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: wait 2 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 2 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 159,422<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,422">

6. after: click at 234,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 234,647">

7. after: wait 2 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 2 s">

8. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 234,647">

9. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 234,647">

10. 👁 watched, 3.1 s after click at 234,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 234,647">

11. 👁 watched, 4.1 s after click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after click at 234,647">

12. 👁 watched, 5.1 s after click at 234,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 5.1 s after click at 234,647">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="a new install is not asked: the final screen">
