## NOTE 
This is a jenkins shared library for learning purposes 


`gh` -> cli for github 
`glab` -> cli for gitlab 

```bash 
gh --version 
gh auth login 
# Token-> scope(repo, workflow,read:org )
gh auth status 

git init 

gh repo create ite-jenkins-shared-lib --public 

git remote add origin <url> 
git remote -v 
git add . 
git commit -m "message"
git push 
```