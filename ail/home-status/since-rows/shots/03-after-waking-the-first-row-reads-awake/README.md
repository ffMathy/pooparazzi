# SinceRows · after waking the first row reads Awake

❌ **Does not hold.** The app's only window (untitled, at 0,0, 1024 × 768) stayed fully black after waiting about 6 seconds and clicking its centre. Home's status and its since-rows never appeared, so the Given (a sleep that started 20 minutes ago, ended with Woke up and Done) couldn't be set up and the "Awake" row couldn't be checked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: after waking the first row reads Awake
Given a sleep that started 20 minutes ago, ended with Woke up and Done
Then the first row reads "Awake" over the clock minutes since the wake-up ("<1m" within its minute), " · " and the wake-up's time
And it is spoken "Awake less than a minute, since" the wake-up's time
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="after waking the first row reads Awake: the final screen">
