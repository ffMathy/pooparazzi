# EditSheet · nudges add up and back

✅ **Holds.** After −5m and then +1m five times under Fell asleep, the sheet shows Fell asleep at "1:00 PM" with no "was …" beside it. The duration row reads "Duration 1h 00m" with no " · was" part. Woke up still reads 2:00 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: nudges add up and back
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM
When the parent taps −5m and then +1m five times under Fell asleep
Then Fell asleep reads 1:00 PM again, with no "was", and "Duration 1h 00m"
```

**Test data**

- yesterday's existing sleep, set to 1:00 PM – 2:00 PM (Fell asleep nudged +5m from 12:55 PM and saved), then reopened from its History row

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,297<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,297">

3. after: click at 267,234<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 267,234">

4. after: click at 233,614<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,614">

5. after: click at 159,297<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,297">

6. after: click at 52,234<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,234">

7. after: click at 196,234<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 196,234">

8. after: click at 196,234<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 196,234">

9. after: click at 196,234<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 196,234">

10. after: click at 196,234<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 196,234">

**The screen it ended on**, after: click at 196,234

<img src="final.png" width="512" alt="nudges add up and back: the final screen">
