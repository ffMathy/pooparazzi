# EditSheet · a History row opens its entry

✅ **Holds.** Tapping yesterday's sleep row opened "Edit sleep" with Delete, on "Yesterday · Sun 20 Dec". Fell asleep reads "Yesterday" and 1:00 PM, and Woke up reads "Yesterday" and 2:00 PM, each with −5m −1m +1m +5m. Then "Duration 1h 00m", then Cancel and Save.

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
- a sleep on Sun 20 Dec (yesterday) from 1:00 PM to 2:00 PM, logged on a new US install

**Steps** (6)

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

6. after: click at 160,298<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,298">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a History row opens its entry: the final screen">
