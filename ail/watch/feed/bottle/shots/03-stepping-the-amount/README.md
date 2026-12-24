# WatchBottle · stepping the amount

✅ **Holds.** From "No amount", one tap on + made the amount read "0.5 fl oz", spoken "Amount, 0.5 fl oz". Stepped up to the limit, the amount reads "10 fl oz", "0.5 fl oz more" is read as "button, disabled", and another tap on it left the amount at 10 fl oz.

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

- an unsaved bottle with no contents, its amount set to 0.5 fl oz with one tap on +, then to 4 fl oz with the chip and stepped up to 10 fl oz

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 361,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 361,429">

3. after: scroll down at 227,320<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 227,320">

4. after: click at 352,408<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 352,408">

5. after: click at 361,322<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 361,322">

6. after: click at 361,322<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 361,322">

7. after: click at 361,322<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 361,322">

8. after: click at 361,322<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 361,322">

9. after: click at 361,322<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 361,322">

10. after: click at 361,322<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 361,322">

11. after: click at 361,322<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 361,322">

12. after: click at 361,322<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 361,322">

13. after: click at 361,322<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 361,322">

14. after: click at 361,322<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 361,322">

15. after: click at 361,322<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 361,322">

16. after: click at 361,322<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 361,322">

**The screen it ended on**, after: click at 361,322

<img src="final.png" width="512" alt="stepping the amount: the final screen">
