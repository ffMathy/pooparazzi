# SignIn · asking for a sign-in link

❌ **Does not hold.** The Given can't be set up: the fresh US install stays on the onboarding's "Your baby" step and takes no input. Tapping "Skip for now" three times, "Continue" and Back left the screen unchanged, and typing "Ada" into the Name field twice still shows only the placeholder "Name". Welcome, Settings › Account and the sign-in link flow were never reached, so none of the Then lines could be checked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: asking for a sign-in link
Given the Account screen signed out
When the parent types "parent@example.com" and taps "Email me a sign-in link"
Then an email with a sign-in link goes to parent@example.com
And the screen reads "Check your email" and "We sent a sign-in link to parent@example.com. Tap the link in it on this phone.", with "Send again" and "Use another email"
When the parent taps "Send again"
Then a second email goes out, and the screen still reads "Check your email"
When the parent taps "Use another email"
Then the Email field and "Email me a sign-in link" are back
```

**Test data**

- typed “Ada”

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after wait 6 s<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after wait 6 s">

3. 👁 watched, 4.1 s after wait 6 s<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after wait 6 s">

4. 👁 watched, click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 363,712">

5. after: wait 6 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 6 s">

6. 👁 watched, 1.1 s after click at 160,430<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,430">

7. 👁 watched, 2.1 s after click at 160,430<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 160,430">

8. 👁 watched, type “Ada” at 160,151<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, type “Ada” at 160,151">

**The screen it ended on**, after: click at 160,430

<img src="final.png" width="512" alt="asking for a sign-in link: the final screen">
