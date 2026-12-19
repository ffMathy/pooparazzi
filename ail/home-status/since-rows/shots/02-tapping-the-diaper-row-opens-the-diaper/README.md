# SinceRows · tapping the diaper row opens the diaper

❌ **Does not hold.** The app's only window (untitled, 1024×768 at 0,0) stayed fully black for over 10 seconds of waiting and after a click in it. It never drew Home or any screen, so the diaper row and "Edit diaper" could not be reached.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the diaper row opens the diaper
Given a poop diaper logged now
When the parent taps its row
Then "Edit diaper" opens with its Time, Pee, Poop, Colour and Texture
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 5 s

<img src="final.png" width="512" alt="tapping the diaper row opens the diaper: the final screen">
