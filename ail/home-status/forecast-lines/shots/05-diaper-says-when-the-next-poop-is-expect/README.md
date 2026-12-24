# ForecastLines · Diaper says when the next poop is expected

✅ **Holds.** With poops at 9:00 AM and 9:00 PM on each of the last four days and a poop logged now (2:40 AM), Diaper's second line reads "12h 00m", and the screen reader speaks "next poop in about 12 hours, around 2:40 PM", which is 12 hours from now.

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
- poop diapers at 9:00 AM and 9:00 PM on 20, 21, 22 and 23 December (the last four days)
- a poop diaper logged now, at 2:40 AM on 24 December, through the Diaper sheet

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…”">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, click at 233,552<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 233,552">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 232,566<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 232,566">

10. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 234,647">

11. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 234,647">

12. 👁 watched, 3.1 s after click at 234,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 234,647">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="Diaper says when the next poop is expected: the final screen">
