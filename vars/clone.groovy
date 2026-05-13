def call(String repoUrl, String branchName){
    echo "Cloning repository: ${repoUrl} with branch: ${branchName}"
    // Add your cloning logic here, for example using Git plugin
    // git url: repoUrl, branch: branchName
    git url: repoUrl, branch: branchName
    
}