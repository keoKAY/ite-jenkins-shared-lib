@Library('ite-jenkins-shared-lib@main') _
pipeline{


    agent any 
    stages{
        stage("Test"){
            steps {
                script{
                    helloWorld()
                }
            }
        }
    }
}