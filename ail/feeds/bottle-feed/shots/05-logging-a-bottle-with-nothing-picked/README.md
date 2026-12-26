# BottleFeed · logging a bottle with nothing picked

❌ **Does not hold.** The app never showed a screen, so the Bottle step could not be reached and Log feed was never tapped. After three fresh UK installs and one US install, the phone stayed black with an empty TalkBack list, for about 10 to 23 s each time. Opening Pooparazzi from its home screen icon (twice) and from the widget's Feed button also gave a black screen, still black 9 s after the last tap, though the phone's home screen itself did show. The scenario says the Lamp reads "Last fed" with the feed's time and "Bottle", spoken without contents; no Lamp and no spoken text appear. This is the app or its phone preview failing to display, not a wrong Lamp text that was seen.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a bottle with nothing picked
Given a phone in the United Kingdom, and the Bottle step
When the parent taps Log feed
Then the Lamp reads "Last fed" with the feed's time and "Bottle", spoken without contents
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 411,712">

3. 👁 watched, 4.1 s after click at 411,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 411,712">

4. 👁 watched, wait 5 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, wait 5 s">

5. 👁 watched, 5.1 s after wait 5 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 5.1 s after wait 5 s">

6. 👁 watched, click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,712">

7. 👁 watched, 3.1 s after click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 160,712">

8. 👁 watched, click at 102,390<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 102,390">

9. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 102,390">

10. 👁 watched, wait 5 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, wait 5 s">

11. 👁 watched, 3.1 s after wait 5 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after wait 5 s">

12. 👁 watched, click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 359,712">

13. 👁 watched, 5.1 s after click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.1 s after click at 359,712">

14. 👁 watched, wait 5 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, wait 5 s">

15. 👁 watched, 5.1 s after wait 5 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 5.1 s after wait 5 s">

16. 👁 watched, click at 160,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 160,712">

17. 👁 watched, 3.1 s after click at 160,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 160,712">

18. 👁 watched, click at 102,390<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 102,390">

19. 👁 watched, 3.1 s after click at 102,390<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 102,390">

20. 👁 watched, 6.1 s after click at 102,390<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 6.1 s after click at 102,390">

21. 👁 watched, click at 411,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 411,712">

22. 👁 watched, 5.1 s after click at 411,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 5.1 s after click at 411,712">

23. 👁 watched, click at 160,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 160,712">

24. 👁 watched, 3.1 s after click at 160,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 160,712">

25. 👁 watched, click at 66,163<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 66,163">

26. 👁 watched, 3.1 s after click at 66,163<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 66,163">

27. 👁 watched, 6.1 s after click at 66,163<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 6.1 s after click at 66,163">

28. 👁 watched, 9.1 s after click at 66,163<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 9.1 s after click at 66,163">

**The screen it ended on**, after: click at 411,712

<img src="final.png" width="512" alt="logging a bottle with nothing picked: the final screen">
