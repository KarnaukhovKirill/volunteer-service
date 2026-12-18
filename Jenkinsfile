pipeline {
    agent any

    parameters {
        string(name: 'VERSION', defaultValue: '1.0.0')
    }

    environment {
//        NEW_VERSION = '1.3.0'
        IMAGE_NAME = 'volunteer-service'
        REGISTRY = ''
    }

    stages {
        stage('Check environment') {
            steps {
                sh 'java --version'
                sh 'docker --version'
            }
        }

        stage('Build') {
            steps {
                echo "Building new version ${VERSION}"
                sh './gradlew assemble'
            }
        }

        stage('Test') {
            steps {
                sh './gradlew test'
            }
        }

        stage('Docker Build') {
            steps {
//                sh 'docker build -t "$REGISTRY/$IMAGE_NAME:$VERSION" .'
                echo 'build docker image'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([
                        usernamePassword(
                            credentialsId: 'nexus',
                            usernameVariable: 'NEXUS_USER',
                            passwordVariable: 'NEXUS_PASSWORD'
                        )
                    ]) {
                    sh '''
                        echo "${NEXUS_USER}"
                        echo "${NEXUS_PASSWORD}"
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