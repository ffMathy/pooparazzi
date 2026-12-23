# WatchLogged · tapping the background closes logged

❌ **Does not hold.** With Logged showing "Food at 6:21 PM" and its arc about a third drained, I tapped the background. The next screen still showed Logged, then the whole screen went black and stayed black through a further wait, a click in the middle, Escape and Home. The only window listed is an untitled 1024 × 768 one, showing nothing. The scenario says "Main is back, the Feed row reading how long since the feed", but neither Main nor the Feed row ever appeared. The screen doesn't show whether the app itself or the display/emulator it runs on went black, so check that before treating this as a fault in the background tap.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a food feed logged on the watch at 6:21 PM

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.4 s after wait 0.2 s<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.4 s after wait 0.2 s">

3. 👁 watched, 1 s after wait 0.2 s<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1 s after wait 0.2 s">

4. 👁 watched, 1.1 s after wait 0.2 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after wait 0.2 s">

5. 👁 watched, 1.3 s after wait 0.2 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.3 s after wait 0.2 s">

6. 👁 watched, click at 512,384<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 512,384">

7. 👁 watched, 0.5 s after click at 512,384<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.5 s after click at 512,384">

8. 👁 watched, 1 s after click at 512,384<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1 s after click at 512,384">

9. 👁 watched, 1.5 s after click at 512,384<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.5 s after click at 512,384">

10. 👁 watched, 2 s after click at 512,384<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2 s after click at 512,384">

11. 👁 watched, 2.5 s after click at 512,384<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.5 s after click at 512,384">

12. 👁 watched, press Escape<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, press Escape">

13. 👁 watched, 0.5 s after press Escape<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.5 s after press Escape">

14. 👁 watched, 1 s after press Escape<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1 s after press Escape">

15. 👁 watched, 1.5 s after press Escape<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.5 s after press Escape">

16. 👁 watched, 2 s after press Escape<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2 s after press Escape">

17. 👁 watched, 2.5 s after press Escape<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.5 s after press Escape">

18. 👁 watched, press Home<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, press Home">

19. 👁 watched, 1 s after press Home<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1 s after press Home">

20. 👁 watched, 2 s after press Home<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2 s after press Home">

21. 👁 watched, 3 s after press Home<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3 s after press Home">

22. 👁 watched, 4.1 s after press Home<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 4.1 s after press Home">

**The screen it ended on**, after: wait 0.2 s

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
