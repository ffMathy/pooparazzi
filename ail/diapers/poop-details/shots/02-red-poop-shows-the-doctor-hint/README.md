# PoopDetails · red poop shows the doctor hint

✅ **Holds.** After tapping Red once, Red showed as picked and the sheet read "Pale, red or black poop can be a reason to call your doctor or health visitor." (seen on the screens watched after step 11). After the second tap on Red, the screens show the Red chip unfilled like the other colours. No hint text appears under the colour chips, and the screen reader goes straight from Pale to Texture.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: red poop shows the doctor hint
Given the Diaper sheet with Poop ticked
When the parent picks Red
Then the sheet reads "Pale, red or black poop can be a reason to call your doctor or health visitor."
And a second tap on Red clears it, and the hint is gone
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 131,482<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 131,482">

3. after: click at 131,441<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 131,441">

4. after: click at 131,482<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 131,482">

5. after: click at 128,441<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 128,441">

6. after: click at 131,482<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 131,482">

7. after: click at 130,441<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 130,441">

8. 👁 watched, 0.6 s after click at 131,482<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 131,482">

9. 👁 watched, 1.1 s after click at 131,482<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 131,482">

10. 👁 watched, click at 131,441<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 131,441">

11. 👁 watched, 0.6 s after click at 131,441<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 131,441">

12. 👁 watched, 1.1 s after click at 131,441<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 131,441">

13. 👁 watched, click at 131,482<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 131,482">

14. 👁 watched, 0.6 s after click at 131,482<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 131,482">

15. 👁 watched, 1.1 s after click at 131,482<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 131,482">

16. 👁 watched, click at 131,441<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 131,441">

17. 👁 watched, 0.6 s after click at 131,441<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 131,441">

18. 👁 watched, 1.1 s after click at 131,441<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 131,441">

19. 👁 watched, click at 131,482<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 131,482">

20. 👁 watched, 0.6 s after click at 131,482<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 131,482">

21. 👁 watched, 1.1 s after click at 131,482<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 131,482">

22. 👁 watched, click at 131,441<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 131,441">

23. 👁 watched, 0.6 s after click at 131,441<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 131,441">

24. 👁 watched, 1.1 s after click at 131,441<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 131,441">

25. 👁 watched, 1.6 s after click at 131,441<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 131,441">

**The screen it ended on**, after: click at 131,482

<img src="final.png" width="512" alt="red poop shows the doctor hint: the final screen">
