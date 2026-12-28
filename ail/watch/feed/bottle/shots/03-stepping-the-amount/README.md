# WatchBottle · stepping the amount

✅ **Holds.** From "No amount", one tap on + made the amount read "0.5 fl oz", spoken "Amount, 0.5 fl oz". Stepped up to the maximum, the amount reads "10 fl oz" and the screen reader lists "0.5 fl oz more · button, disabled"; a further tap on + left it at "10 fl oz".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: stepping the amount
Given Bottle with no amount
When the parent taps "0.5 fl oz more"
Then the amount reads "0.5 fl oz", spoken "Amount, 0.5 fl oz"
And at "10 fl oz" "0.5 fl oz more" can't be tapped
```

**Test data**

- an unsaved bottle with no contents chosen, its amount stepped from No amount to 0.5 fl oz, then set to 4 fl oz with the chip and stepped up to 10 fl oz

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: scroll down at 227,300<br>
   <img src="step-02.png" width="512" alt="step 2: after: scroll down at 227,300">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 360,243<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 360,243">

5. after: click at 352,352<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 352,352">

6. after: click at 360,243<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 360,243">

7. after: click at 360,243<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 360,243">

8. after: click at 360,243<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 360,243">

9. after: click at 360,243<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 360,243">

10. after: click at 360,243<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 360,243">

11. after: click at 360,243<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 360,243">

12. after: click at 360,243<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 360,243">

13. after: click at 360,243<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 360,243">

14. after: click at 360,243<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 360,243">

15. after: click at 360,243<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 360,243">

16. after: click at 360,243<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 360,243">

**The screen it ended on**, after: click at 360,243

<img src="final.png" width="512" alt="stepping the amount: the final screen">
