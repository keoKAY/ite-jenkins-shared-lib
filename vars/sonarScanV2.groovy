// sonarScanV2.groovy
def call(Map config = [:]){
    
    def name = config.projectName 
    def key = config.projectKey 
    def version = config.projectVersion 
    def command = config.command 

    if(!projectKey || !command ){
        error "Sonarqube Scan required command and project key ! "
    }
    withSonarQubeEnv(credentialsId: 'SONARQUBE-TOKEN', 
    installationName: 'sonarqube-scanner') {
    script{

        sh """
            ${command}
        """   
            
            }
    }
            
}