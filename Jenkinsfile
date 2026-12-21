@Library('jenkins-shared-library@main') _

pipeline {
    environment {
        APP_VERSION = '1.0.0'
        IMAGE_NAME = 'buzzerbitter/volunteer-service'
    }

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

        stage('Build image') {
            steps {
                buildDockerImage()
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