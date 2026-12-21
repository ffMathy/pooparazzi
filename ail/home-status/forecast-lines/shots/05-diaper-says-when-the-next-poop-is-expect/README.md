# ForecastLines · Diaper says when the next poop is expected

✅ **Holds.** After a new US install with poops at 09:00 and 21:00 on each of the last four days and one logged now (2:59 PM), Diaper's second line reads "12h 00m" and TalkBack reads "next poop in about 12 hours, around 2:59 AM", which is 12 hours from now.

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
- poop diapers at 9:00 AM and 9:00 PM on Thu 17 to Sun 20 Dec, and a poop diaper logged now (Mon 21 Dec 2:59 PM)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 640,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop 4d 09:00; poop 4d 21:00; poop 3d 0…” at 640,526">

**The screen it ended on**, after: click at 363,711

<img src="final.png" width="512" alt="Diaper says when the next poop is expected: the final screen">
