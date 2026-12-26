# Notifications · notifications allowed later in the system's settings

✅ **Holds.** With the sleep running since 3:37 AM and notifications denied, the shade was empty. After turning Allow notifications on in the system's settings and coming back to the app, the shade shows "Asleep" with "&lt;1m · since 3:37 AM" for that running sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: notifications allowed later in the system's settings
Given a sleep running after notifications were not allowed
When the parent allows them in the system's settings and comes back to the app
Then the shade shows "Asleep" for the running sleep
```

**Test data**

- a fresh US install with onboarding skipped
- a sleep started on Home at 3:37 AM and left running, with the notification question answered Don't allow
- Allow notifications turned on afterwards in the system's App notifications settings

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: click at 159,422<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,422">

7. after: click at 234,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 234,647">

8. after: click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 258,712">

9. after: click at 160,143<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,143">

10. after: click at 281,116<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 281,116">

11. after: click at 53,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 53,712">

12. after: click at 53,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 53,712">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="notifications allowed later in the system's settings: the final screen">
