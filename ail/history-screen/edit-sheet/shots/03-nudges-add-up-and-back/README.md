# EditSheet · nudges add up and back

✅ **Holds.** After tapping −5m once and +1m five times under Fell asleep, the field reads "1:00 PM" with no "was" text, and the duration row reads "Duration 1h 00m" with no "was" either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: nudges add up and back
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM
When the parent taps −5m and then +1m five times under Fell asleep
Then Fell asleep reads 1:00 PM again, with no "was", and "Duration 1h 00m"
```

**Test data**

- a sleep yesterday (Wed 23 Dec) from 1:00 PM to 2:00 PM, logged with "sleep 1d 13:00 to 1d 14:00" on a new US phone

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 204,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 204,27">

4. after: click at 36,78<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 36,78">

5. after: click at 159,298<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,298">

6. after: click at 52,235<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,235">

7. after: click at 195,235<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 195,235">

8. after: click at 195,235<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 195,235">

9. after: click at 195,235<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 195,235">

10. after: click at 195,235<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 195,235">

**The screen it ended on**, after: click at 195,235

<img src="final.png" width="512" alt="nudges add up and back: the final screen">
