@Library('jenkins-shared-library@main') _

pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                buildJar()
            }
        }

        stage('Test') {
            steps {
                runTests()
            }
        }
    }

    post {
        always {
            echo 'Pipeline finished'
        }
        success {
            echo 'Pipeline completed successfully'
        }
        failure {
            echo 'Pipeline failed'
        }
    }
}