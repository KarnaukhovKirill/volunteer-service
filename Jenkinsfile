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

        stage('Deploy') {
            steps {
                sshagent(credentials: ['deploy-server-ssh']) {
                    sh '''
                ssh -o BatchMode=yes \
                    -o StrictHostKeyChecking=yes \
                    deploy@10.130.0.17 \
                    'hostname && whoami && docker ps && docker compose version'
            '''
                }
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