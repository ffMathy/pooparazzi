# WatchDiaper · logging pee and poop with a colour and texture

✅ **Holds.** With Pee, Poop, Yellow and Seedy chosen, tapping Save showed Logged reading "Pee + poop at 1:48 AM", the time in the Diaper title from the Diaper tap. The screen reader panel reads "Pee and poop at 1:48 AM". There is no second line about colour or texture, only the synced icon and Undo.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging pee and poop with a colour and texture
Given Diaper with Pee and Poop ticked
When the parent chooses Yellow and Seedy and taps Save
Then Logged reads "Pee + poop at" the time of the Diaper tap, spoken "Pee and poop at" that time, with no second line
```

**Test data**

- a diaper logged on the watch at 1:48 AM with Pee and Poop ticked, colour Yellow and texture Seedy

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 133,254<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 133,254">

6. after: click at 321,254<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 321,254">

7. after: click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 950,712">

8. after: click at 102,412<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 102,412">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 321,330<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 321,330">

13. after: click at 227,500<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,500">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="logging pee and poop with a colour and texture: the final screen">
