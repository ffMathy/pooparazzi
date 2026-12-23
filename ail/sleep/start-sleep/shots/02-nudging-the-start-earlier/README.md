# StartSleep · nudging the start earlier

✅ **Holds.** After one tap on −15m and one on −5m, the receipt's time line reads "12:07 PM · was 12:27 PM": 20 minutes before the logged start, followed by "was" and that time. The Lamp behind it reads "Asleep", "21m", since 12:07 PM, which is the clock minutes from that start once the minute has turned.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: nudging the start earlier
Given the receipt of a sleep started now
When the parent taps −15m and then −5m
Then the receipt's time reads 20 minutes ago, followed by "was" and the time now
And the Lamp reads "Asleep" since 20 minutes ago, for how long in clock minutes from that start to the time now ("20m" right then, "21m" once the minute turns)
```

**Test data**

- a fresh US install with onboarding skipped and the baby awake
- a sleep started at 12:27 PM, nudged −15m and then −5m to 12:07 PM

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 160,641">

7. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,641">

8. 👁 watched, click at 159,378<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 159,378">

9. 👁 watched, 0.6 s after click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 159,378">

10. 👁 watched, click at 52,591<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 52,591">

11. 👁 watched, 0.6 s after click at 52,591<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 52,591">

12. 👁 watched, 1.1 s after click at 52,591<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 52,591">

13. after: click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,641">

14. 👁 watched, 0.6 s after click at 195,591<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 195,591">

15. 👁 watched, 1.1 s after click at 195,591<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 195,591">

**The screen it ended on**, after: click at 195,591

<img src="final.png" width="512" alt="nudging the start earlier: the final screen">
