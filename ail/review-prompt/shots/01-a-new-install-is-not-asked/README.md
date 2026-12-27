# ReviewPrompt · a new install is not asked

✅ **Holds.** On a new install with its first run skipped and a sleep started and ended, Home sat idle for over 5 s (button back to "Start sleep", no sheet open). No "Enjoying Pooparazzi?" dialog showed on any watched screen or on the screen now, and the screen reader list has only Home's own items.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- a new US install, with "Your baby" and the welcome tour skipped
- one sleep started at 1:00 AM and ended with Woke up after less than a minute (the sheet said "Sleep cancelled, Slept &lt;1m")

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 288,23<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 288,23">

3. after: click at 358,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 358,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: wait 2 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 2 s">

7. after: click at 159,378<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,378">

8. after: click at 234,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 234,647">

9. after: click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,641">

10. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 234,647">

11. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 234,647">

12. 👁 watched, 3.1 s after click at 234,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 234,647">

13. 👁 watched, 4.1 s after click at 234,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 4.1 s after click at 234,647">

14. 👁 watched, 5.1 s after click at 234,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 5.1 s after click at 234,647">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="a new install is not asked: the final screen">
