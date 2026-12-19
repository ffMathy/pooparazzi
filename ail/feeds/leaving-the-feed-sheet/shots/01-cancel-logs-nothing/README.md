# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** After tapping Cancel the sheet closed and Home showed the Lamp still reading "No feeds yet" with Today at 0 feeds (watched screen 1). Tapping Feed straight away opened the Feed sheet again within 0.7 s (watched screens 2–4, and the screen now shows the sheet "Feed · 12:22 PM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancel logs nothing
Given the Feed sheet opened now
When the parent taps Cancel
Then the sheet closes and the Lamp still reads "No feeds yet"
And Feed opens the sheet again at once
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 394,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 394,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 26,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 26,26">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 264,498<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 264,498">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. 👁 watched, 0.4 s after click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.4 s after click at 85,553">

10. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 85,553">

11. 👁 watched, 0.8 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.8 s after click at 85,553">

12. 👁 watched, click at 264,322<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 264,322">

13. 👁 watched, 0.4 s after click at 264,322<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.4 s after click at 264,322">

14. 👁 watched, 0.7 s after click at 264,322<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.7 s after click at 264,322">

15. 👁 watched, 1 s after click at 264,322<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1 s after click at 264,322">

16. 👁 watched, click at 85,553<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 85,553">

17. 👁 watched, 0.4 s after click at 85,553<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.4 s after click at 85,553">

18. 👁 watched, 0.7 s after click at 85,553<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.7 s after click at 85,553">

19. 👁 watched, 1 s after click at 85,553<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1 s after click at 85,553">

20. 👁 watched, 1.3 s after click at 85,553<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.3 s after click at 85,553">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
