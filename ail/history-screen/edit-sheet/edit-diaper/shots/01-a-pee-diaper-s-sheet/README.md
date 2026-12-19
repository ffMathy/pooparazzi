# EditDiaper · a pee diaper's sheet

✅ **Holds.** Tapping the 'Pee, 9:00 AM' row on yesterday opened the 'Edit diaper' sheet. It has one Time block, with the day button reading 'Yesterday' and the time 9:00 AM, and the Pee and Poop tiles are shown (Pee ticked).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a pee diaper's sheet
Given a pee diaper yesterday at 9:00 AM
When the parent taps its row on yesterday
Then "Edit diaper" opens with one Time block reading "Yesterday" and 9:00 AM, and Pee and Poop
```

**Test data**

- a pee diaper logged yesterday (Fri 18 Dec) at 9:00 AM, alongside an existing bottle at 11:05 AM

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 243,654<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 243,654">

3. after: click at 253,129<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 253,129">

4. after: click at 87,362<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 87,362">

5. after: click at 145,224<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 145,224">

6. after: click at 77,233<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 77,233">

7. after: click at 159,151<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,151">

8. after: click at 253,50<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 253,50">

9. after: click at 250,377<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 250,377">

10. after: click at 233,614<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 233,614">

**The screen it ended on**, after: click at 159,346

<img src="final.png" width="512" alt="a pee diaper's sheet: the final screen">
