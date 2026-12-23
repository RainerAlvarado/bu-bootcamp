# Module 4 Notes: Git and GitHub Workflow

- A commit is a snapshot of the staged files. `git add` picks what goes in, `git commit -m` saves it with a message.
- `git status` before every commit, so I know exactly what is staged and what is not.
- Commit messages should say what changed and why, in a short line someone else can read later.
- A branch lets me work on a change without touching main. `git checkout -b feature/name` creates one and switches to it.
- `git push -u origin branch-name` publishes the branch and sets its upstream, so later a plain `git push` works.
- A pull request is where the change gets reviewed before it is merged into main. I check the Files changed tab before merging.
- After the merge I delete the branch, switch back to main, and `git pull` so my local copy matches GitHub.
