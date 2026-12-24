# ForecastLines · Diaper says when the next poop is expected

✅ **Holds.** After logging a poop at 3:59 PM, Diaper's second line reads "12h 00m", and the screen reader list reads "next poop in about 12 hours, around 3:59 AM", which is 12 hours after the logged poop.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Diaper says when the next poop is expected
Given poop diapers at 9:00 AM and 9:00 PM on each of the last four days, and a poop diaper logged now
Then Diaper's second line reads "12h 00m"
And it is spoken "next poop in about 12 hours, around" the time 12 hours from now
```

**Test data**

- typed “poop 4d 09:00; poop 4d 21:00; poop 3d 0…”
- a fresh US install with poop diapers at 9:00 AM and 9:00 PM on each of the last four days (20 to 23 Dec)
- a poop diaper logged now (Thu 24 Dec, 3:59 PM) through the Diaper sheet

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 630,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 630,497">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 630,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 233,552<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,552">

7. after: click at 232,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 232,566">

8. after: click at 234,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 234,647">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="Diaper says when the next poop is expected: the final screen">
