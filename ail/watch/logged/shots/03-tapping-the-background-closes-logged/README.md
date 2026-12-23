# WatchLogged · tapping the background closes logged

✅ **Holds.** With the clock stepped, tapping the background of Logged ("Food at 9:55 PM") about 1.6 s after it appeared, before it would close by itself at 5 s, brought Main back: the Feed, Diaper and Start sleep controls show, and the Feed row reads "just now" (spoken "Last feed, food, just now, at 9:55 PM") while the watch's clock still reads 9:55.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a newly reset watch with no earlier logs
- a food feed logged on the watch at 9:55 PM

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 695,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 695,712">

5. after: click at 825,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 825,712">

**The screen it ended on**, after: click at 227,155

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
