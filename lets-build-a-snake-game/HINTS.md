# Hints

Open one, try again, and only then open the next.

<details><summary>Hint 1: where to start</summary>

Make the snake move first. Ignore food and walls. Turn each direction into a change in row and column.
</details>

<details><summary>Hint 2: what changes in a move?</summary>

Only the two ends of the snake change. The middle stays exactly where it is.
</details>

<details><summary>Hint 3: storing the body</summary>

You need to add at one end and remove from the other, both quickly. Which data structure does that?
</details>

<details><summary>Hint 4: did I hit myself?</summary>

Searching the whole body gets slower as the snake grows. Keep a second structure that answers "is this cell taken?" at once, and update both together.
</details>

<details><summary>Hint 5: order matters</summary>

Check for a collision before you remove the tail.
</details>
