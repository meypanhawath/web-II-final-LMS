git init
read -p "GitHub repository URL: " repo;
git remote add origin "$repo";
git add .
read -p "Commit message: " msg;
git commit -m "$msg"
git push -u origin master;