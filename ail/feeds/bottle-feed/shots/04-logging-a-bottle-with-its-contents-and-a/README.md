# BottleFeed · logging a bottle with its contents and amount

❌ **Does not hold.** The app never opened, so the scenario could not be reached. The phone screen stayed black after New: UK (twice, about 27 s and 19 s), after opening Pooparazzi from its home screen icon (about 14 s), and after New: US (about 20 s), where the panel says a start takes ~10 s. The phone's home screen did draw in between. The screen reader list still shows only "(a fresh install: the app starts again)". No Feed sheet, Bottle step, Lamp or History was ever shown, so Log feed could not be tapped and none of the Then lines were checked. This may be a fault in the app's start or in the phone it runs on, not in the bottle logging itself.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a bottle with its contents and amount
Given a phone in the United Kingdom, and the Bottle step with Formula and 120 ml
When the parent taps Log feed
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Bottle", spoken with "bottle, formula"
And History lists it as "Bottle · Formula" over the feed's time and "120 ml"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 411,712">

3. 👁 watched, click at 411,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 411,712">

4. 👁 watched, 3.1 s after click at 411,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 411,712">

5. 👁 watched, 6.1 s after click at 411,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 411,712">

6. 👁 watched, wait 10 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, wait 10 s">

7. 👁 watched, 3.1 s after wait 10 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after wait 10 s">

8. 👁 watched, 6.1 s after wait 10 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6.1 s after wait 10 s">

9. 👁 watched, click at 161,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 161,712">

10. 👁 watched, 2.1 s after click at 161,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 161,712">

11. 👁 watched, 4.1 s after click at 161,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after click at 161,712">

12. 👁 watched, click at 102,390<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 102,390">

13. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 102,390">

14. 👁 watched, wait 8 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, wait 8 s">

15. 👁 watched, 2.1 s after wait 8 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after wait 8 s">

16. 👁 watched, 4.1 s after wait 8 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.1 s after wait 8 s">

17. 👁 watched, click at 359,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 359,712">

18. 👁 watched, 5.1 s after click at 359,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 5.1 s after click at 359,712">

19. 👁 watched, wait 10 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, wait 10 s">

20. 👁 watched, 5.1 s after wait 10 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after wait 10 s">

21. 👁 watched, 10.1 s after wait 10 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 10.1 s after wait 10 s">

**The screen it ended on**, after: click at 411,712

<img src="final.png" width="512" alt="logging a bottle with its contents and amount: the final screen">
