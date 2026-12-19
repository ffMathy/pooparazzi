# SinceRows · while asleep the first row is the last feed

❌ **Does not hold.** The app never drew anything. After waiting 2 s and 4 s and then clicking the centre, the whole 1024×768 screen is still black. The only window is a full-screen one with no title, and no Home status, rows or controls ever appeared, so the Given (a feed 15 minutes ago, then a sleep) could not be set up and the "Last fed" row could not be checked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: while asleep the first row is the last feed
Given a feed logged 15 minutes ago with Just the time, then a sleep started now
Then the first row reads "Last fed" over the clock minutes since the feed ("15m" right then, "16m" once the minute turns), " · " and the feed's time
And tapping it opens "Edit feed" at the feed's time
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
