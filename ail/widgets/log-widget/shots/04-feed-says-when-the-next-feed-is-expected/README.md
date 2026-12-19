# LogWidget · Feed says when the next feed is expected

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed says when the next feed is expected
Given feeds at 8:00 AM and 11:00 AM four days ago, and at 8:00 AM, 11:00 AM and 2:00 PM three and two days ago
And a feed logged now with Just the time, and a 4×2 widget
Then the widget's Feed reads the clock minutes since the feed ("just now" within its minute) over "3h 00m"
And it is spoken "Log feed, Last feed just now, next feed expected around" the time 3 hours from now, rounded to 5 minutes
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="Feed says when the next feed is expected: the final screen">
