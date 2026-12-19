# DiaperWhileAsleep · the Diaper sheet says the sleep will end

✅ **Holds.** The Diaper sheet (3:05 PM) of a sleep running since 2:45 PM (the Lamp reads 'Asleep 20m') shows 'Woke up will be logged too' right under the nudges −15m, −10m, −5m, +5m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Diaper sheet says the sleep will end
Given a sleep that started 20 minutes ago
When the parent taps Diaper
Then the Diaper sheet reads "Woke up will be logged too" under the nudges
```

**Test data**

- a sleep started via Start sleep, back-dated by −15m and −5m to 2:45 PM, 20 minutes before now (3:05 PM)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 174,711<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 174,711">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 52,591<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,591">

7. after: click at 196,591<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 196,591">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 263,539<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 263,539">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="the Diaper sheet says the sleep will end: the final screen">
