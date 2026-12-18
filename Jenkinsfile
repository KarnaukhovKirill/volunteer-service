pipeline {
    agent any

    parameters {
        string(name: 'VERSION', defaultValue: '1.0.0')
    }

    environment {
//        NEW_VERSION = '1.3.0'
        IMAGE_NAME = 'volunteer-service'
        REGISTRY = 'buzzerbitter/'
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
                sh 'docker build -t "$IMAGE_NAME:$VERSION" .'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([
                        usernamePassword(
                            credentialsId: 'dockerhub',
                            usernameVariable: 'DOCKER_USER',
                            passwordVariable: 'DOCKER_PASSWORD'
                        )
                    ]) {
                    sh '''
                        echo ${DOCKER_PASSWORD} | docker login -u ${DOCKER_USER} --password-stdin
                        docker push "${REGISTRY}$IMAGE_NAME:$VERSION"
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