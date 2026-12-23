# WatchBottle · the chips follow the last bottle

✅ **Holds.** After a 4.5 fl oz bottle was logged at 10:54 PM and Bottle was reopened a minute later, the chips read 3.5, 4.5 and 5.5 fl oz. The screen reader list speaks the middle one as "4.5 fl oz, as last time". No chip is highlighted, bordered or checked, and the amount reads "No amount".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the chips follow the last bottle
Given a bottle of 4.5 fl oz logged a minute ago
When the parent opens Bottle again
Then the chips read 3.5, 4.5 and 5.5 fl oz, the middle one spoken "4.5 fl oz, as last time", none chosen
```

**Test data**

- a bottle of 4.5 fl oz logged on the watch at 10:54 PM, about a minute before Bottle was opened again

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: scroll down at 227,330<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 227,330">

5. after: scroll down at 227,330<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 227,330">

6. after: click at 227,378<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,378">

7. after: click at 227,500<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,500">

8. after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. after: click at 227,376<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,376">

11. after: scroll down at 227,330<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 227,330">

12. after: scroll down at 227,330<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 227,330">

**The screen it ended on**, after: scroll down at 227,330

<img src="final.png" width="512" alt="the chips follow the last bottle: the final screen">
