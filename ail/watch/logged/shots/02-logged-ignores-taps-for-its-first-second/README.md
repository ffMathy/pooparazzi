# WatchLogged · logged ignores taps for its first second

✅ **Holds.** With the clock stepped, I tapped the background (first run) and Undo (second run) as the first tap on a just-opened Logged. Both times Logged stayed on "Food at 9:54 PM" with Dismiss, the time and Undo all read as disabled. One clock step later, past the first second, all three read as enabled. The feed was kept: after closing Logged, Main's Feed row reads "just now" ("Last feed, food, just now, at 9:54 PM"), not "No feeds yet". The two early taps were made in separate runs because each tap moves the stepped clock on by 0.85 s.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged ignores taps for its first second
Given a food feed logged on the watch just now
When the parent taps the background and Undo at once
Then Logged stays, Undo and the time can't be tapped, and the feed is kept
And a second after Logged appeared, Undo and the time can be tapped
```

**Test data**

- a food feed logged on a freshly reset watch at 9:54 PM, for the early background tap
- a food feed logged on a freshly reset watch at 9:54 PM, for the early Undo tap

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 695,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 695,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,484">

6. after: click at 100,270<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 100,270">

7. after: click at 572,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 572,712">

8. after: click at 695,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 695,712">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. after: click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 825,712">

**The screen it ended on**, after: click at 100,270

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
