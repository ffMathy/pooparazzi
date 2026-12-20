# RepeatDiaper · the same diaper again within five seconds

❌ **Does not hold.** The app never showed its screens. The display stayed entirely black after about 8 s of waiting and a click to wake it; the only window (untitled, 1024×768 at 0,0) never drew anything. So the Diaper sheet, the notice and Today could not be reached, and the scenario could not be performed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same diaper again within five seconds
Given a pee saved from the Diaper sheet a moment ago
When the parent saves a pee again, within five seconds of the first
Then the notice reads "Pee" over "Already logged at" the first change's time
And two seconds later the notice is gone, and Today is back in its place, still counting 1 pee
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 3 s

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
