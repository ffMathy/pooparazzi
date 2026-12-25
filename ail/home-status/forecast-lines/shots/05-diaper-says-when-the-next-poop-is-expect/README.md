# ForecastLines · Diaper says when the next poop is expected

✅ **Holds.** With poops at 9:00 AM and 9:00 PM on each of the last four days and one logged now (7:51 AM), Diaper's second line reads "12h 00m", and it is spoken "next poop in about 12 hours, around 7:51 PM", 12 hours from now.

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
- poop diapers at 9:00 AM and 9:00 PM on each of the last four days (Mon 21 to Thu 24 Dec)
- a poop diaper logged now (Fri 25 Dec, 7:51 AM)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 620,496">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…”">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, 9.2 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 9.2 s after click at 359,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="Diaper says when the next poop is expected: the final screen">
