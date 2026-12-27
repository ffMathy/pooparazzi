# DeleteEntry · deleting from History, and Undo

✅ **Holds.** After one tap on Delete, the edit sheet closed, the sleep row was gone ("Nothing logged on this day.") and a note at the bottom read "Sleep deleted" with Undo. After tapping Undo, History lists "Sleep · 1h 00m", 1:00 PM – 2:00 PM, under Yesterday again.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting from History, and Undo
Given a sleep yesterday from 1:00 PM to 2:00 PM, its edit sheet open from History
When the parent taps Delete
Then the sheet closes, the row is gone, and the note reads "Sleep deleted" with Undo
And tapping Undo lists "Sleep · 1h 00m" again
```

**Test data**

- typed “sleep 1d 13:00 to 1d 14:00”
- a sleep yesterday (Sat 26 Dec) from 1:00 PM to 2:00 PM, logged through the Logs box on a new US install

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 630,444">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “sleep 1d 13:00 to 1d 14:00” at 630,444<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 1d 13:00 to 1d 14:00” at 630,444">

5. after: click at 356,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 356,712">

6. after: click at 204,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,27">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 36,78<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 36,78">

9. after: click at 160,298<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,298">

10. after: click at 263,59<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 263,59">

11. after: click at 266,589<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 266,589">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="deleting from History, and Undo: the final screen">
