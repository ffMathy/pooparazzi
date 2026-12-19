# SinceRows · a diaper shows in the second row

❌ **Does not hold.** The app never drew its interface. For about 15 seconds of waiting, and after a hover to force a repaint, the only window was a black, untitled, full-screen one. There was no Home status, top bar, Lamp or since-rows, so no pee diaper could be logged and no second row could be checked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 5 s

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
