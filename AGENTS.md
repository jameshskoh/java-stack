# Agent instructions

`README.md` states the goal of this repo. Protect it from detours by parking questions in `questions/`, in the format `questions/README.md` describes.

## Suggest deferring detours

When a question is a potential technical deep dive, or a detour from the current implementation goal:

1. Give a short answer if you have one readily available.
2. Suggest once that it be deferred. If the user wants to go deep now, do so.
3. If they agree to defer, create the file with any partial answer, then return to the implementation.

## Promote blockers

Don't defer a question that stops the POC from working. Investigate until the POC is unblocked, then suggest deferring whatever is still unexplained.

## Suggest graduating reusable answers

When an answer is useful beyond this repo, suggest graduating it to the user's knowledgebase. Never do this automatically. If they agree, keep a short conclusion and a pointer in the question file.
