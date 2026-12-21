# EditSheet · a History row opens its entry

✅ **Holds.** Tapping yesterday's sleep row opened "Edit sleep" with Delete, over "Yesterday · Sun 20 Dec" (today is Mon 21 Dec). Fell asleep shows a "Yesterday" chip and 1:00 PM, and Woke up shows "Yesterday" and 2:00 PM. Each has −5m, −1m, +1m and +5m. Below them it reads "Duration 1h 00m", then Cancel and Save.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a History row opens its entry
Given a sleep yesterday from 1:00 PM to 2:00 PM
When the parent taps its row on yesterday
Then "Edit sleep" opens with Delete, on "Yesterday ·" and yesterday's short date
And Fell asleep reads "Yesterday" and 1:00 PM, Woke up "Yesterday" and 2:00 PM, each with −5m, −1m, +1m and +5m
And it reads "Duration 1h 00m", then Cancel and Save
```

**Test data**

- typed “sleep 1d 13:00 to 1d 14:00”
- a sleep logged yesterday (Sun 20 Dec) from 13:00 to 14:00 on a new US install

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 640,519">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 204,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,26">

5. after: click at 36,78<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 36,78">

**The screen it ended on**, after: click at 159,297

<img src="final.png" width="512" alt="a History row opens its entry: the final screen">
