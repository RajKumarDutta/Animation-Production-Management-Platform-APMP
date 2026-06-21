## Business Problems
- Nobody Knows Who Is Working On What
``
With excel sheets it's very complex to track "Who is doing What?"
``
- Assets Are Everywhere
``
Hard to find the correct and approved assets versions.
``
- Rendering Takes Forever
``
Image:
1 Frame = 10 mins, So 10,000 Frames = 10,000 * 10 mins = 10^4 Frames/mins 
For a single machine it's impossible.
``
- Different Countries
``
On uploads visibility issues accordiing to countries.
``
---

## Solutions:
- For "Nobody Knows Who Is Working On What"
``
Production Tracking System
``

```text
Example:

Task:
Animate Dragon

Assigned:
Raj

Status:
IN_PROGRESS

Due:
30 June
```

- For "Assets Are Everywhere"
  ``
  S3 Bucket for version control and asset management.
    Like Google Drive + Metadata.
  ``

```text
Example:
A single system:

Search:
dragon

Returns:

dragon_v12

Created by:
Raj

Approved:
Yes
```
- For "Rendering Takes Forever"
  ``
  Need for Scheduler.
  ``

```text
Solution

Render Farm

Machine 1
Machine 2
Machine 3
...
Machine 500

Each machine renders frames.

Need scheduler.
```
- For "Different Countries"
````
        Studios:
          India
          Canada
          USA

        Artist in India uploads:
        dragon_model_v3
        USA team should see it.
````

```text
Solution
Near real-time synchronization
```

