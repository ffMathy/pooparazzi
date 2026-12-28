# WokenByLog · a log that ended the sleep over half an hour ago says nothing

✅ **Holds.** After logging Food nudged 35 minutes back (9:51 PM, at 10:26 PM), Home showed "Awake 35m" since 9:51 PM with a 15m sleep, so the sleep that started at 9:36 PM ended at the feed's time. The shade, opened afterwards, says "No notifications".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a log that ended the sleep over half an hour ago says nothing
Given notifications allowed, and a sleep started 50 minutes ago
When the parent logs Food nudged 35 minutes back
Then the sleep ends at the feed's time, and the shade shows no notification
```

**Test data**

- typed “sleep 50m to now”
- a running sleep started 50 minutes ago (9:36 PM, with the phone at 10:26 PM), logged through the Logs box on a new US install
- a Food feed logged on Home's Feed sheet, nudged 35 minutes back to 9:51 PM

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 50m to now” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 50m to now” at 630,444">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “sleep 50m to now” at 630,444<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 50m to now” at 630,444">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. after: click at 53,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 53,712">

8. after: click at 86,553<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 86,553">

9. after: click at 52,348<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 52,348">

10. after: click at 52,348<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 52,348">

11. after: click at 195,348<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 195,348">

12. after: click at 159,576<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,576">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="a log that ended the sleep over half an hour ago says nothing: the final screen">
