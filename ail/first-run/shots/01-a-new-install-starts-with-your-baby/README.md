# FirstRun · a new install starts with your baby

✅ **Holds.** After a fresh US install with nothing logged, the app opens on the "Your baby" screen (Name field, Add birth date, Continue, Skip for now), not Home. No Welcome, sign-in, account, consent or backup screen came first. The screen-reader list mentions no account or backup; it only notes that names stay on this phone and the watch.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install starts with your baby
Given a new install with nothing logged
When the app opens
Then "Your baby" shows, not Home
And nothing about an account or a backup is asked first
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 370,712

<img src="final.png" width="512" alt="a new install starts with your baby: the final screen">
