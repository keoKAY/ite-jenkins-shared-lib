def call(String name, String key, String version){
    def scannerHome = tool 'sonarqube-scanner'

    withSonarQubeEnv(credentialsId: 'SONARQUBE-TOKEN', 
    installationName: 'sonarqube-scanner') {
    script{

        sh """
        ${scannerHome}/bin/sonar-scanner \
        -Dsonar.projectKey=${key} \
        -Dsonar.projectName="${name}" \
        -Dsonar.projectVersion=${version} \
        """   
            
            }
    }
            
}