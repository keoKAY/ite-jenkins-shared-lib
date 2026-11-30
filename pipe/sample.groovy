@Library('ite-jenkins-shared-lib@main') _
pipeline {
    agent any

    environment{
        DH_IMAGE="jenkins-libs"
        TAG="v1.0.${env.BUILD_NUMBER}"
        FULL_IMAGE="${DH_IMAGE}:${TAG}"
    }

    options{
        // discard old build 
        // timeout 
         timeout(time: 3, unit: 'MINUTES')
         buildDiscarder(logRotator(numToKeepStr: '3', daysToKeepStr: '7'))
    }
    stages {
      
       
        stage('Git Checkout') {
            steps {
                git 'https://github.com/keoKAY/reactjs-devop8-template.git'
            }
        }
        stage('OWASP Dependency Check') {
            when {
                expression { false }
            }
        steps {
            dependencyCheck(
                additionalArguments: """
                    --project "${env.JOB_NAME}"
                    --scan .
                    --out dependency-check-report
                    --format XML
                    --format HTML
                    --prettyPrint
                """,
                odcInstallation: 'OWASP-Dependency-Check'
            )

            dependencyCheckPublisher(
                pattern: 'dependency-check-report/dependency-check-report.xml',
                failedTotalCritical: 1,
                failedTotalHigh: 1
            )
        }
}
  stage('Sonarqube Scan V2'){
            when { 
                expression { false }
            }
            environment { 
                scannerHome = tool 'sonarqube-scanner'
            }
            steps{
             script{
                def key = "reactjs-test"
                def version = "1.0.0"
                def name = "Reactjs-Test"
                sonarScanV2(
                     projectName: "${name}", 
                     projectKey:"${key}" , 
                     projectVersion: "${version}", 
                     command: "${scannerHome}/bin/sonar-scanner -Dsonar.projectKey=${key}  "

                   )
             }
            } 
        }
        stage('Sonarqube Scan '){
            when { 
                expression { false }
            }
            steps{
             script{
                    def key = 'reactjs-ite-template' 
                    def name = 'ReactjsITEtemplate'
                    def version = '1.0.0' 
                    sonarScan("${name}","${key}","${version}")
             }
            } 
        }
        
        stage("Wait for Quality Gate"){
            when { 
                expression { false }
            }
            steps{
                script{
                    def qg = waitForQualityGate()
                    if ( qg.status != 'OK'){
                        sh """
                        echo " No need to build since you QG is failed "
                        """

                        currentBuild.result='FAILURE'
                        error("Quality Gate is Failed !! ")
                        return 
                    }else {
                        // quality gate is passed ! 
                        echo "Quality of code is okay!! "
                        currentBuild.result='SUCCESS'
                    }
                }
            }
        }
        stage('Build Image') {
                    steps {
                        script{

                            def imageName = dockerBuild(
                                imageName:"${DH_IMAGE}", 
                                dockerfile: "lib.Dockerfile", 
                                template: "react.Dockerfile"

                            )

                            
                        }
                    }
                
                }
        stage("Push"){
            when {
                expression { false }
            }
            steps{
                withCredentials([usernamePassword(credentialsId: 'DH_STAG', passwordVariable: 'PASS', usernameVariable: 'NAME')]) {
                sh """
                    docker tag ${FULL_IMAGE} ${NAME}/${FULL_IMAGE}
                    docker login -u ${NAME} -p ${PASS}
                    docker push ${NAME}/${FULL_IMAGE} 
                    
                    
                """
                }
            }
        }
            }

}
