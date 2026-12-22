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
            when {
                branch 'main'
            }

            steps {
                sshagent(credentials: ['deploy-server-ssh']) {
                    withCredentials([
                            usernamePassword(
                                credentialsId: 'dockerhub',
                                usernameVariable: 'DOCKER_USER',
                                passwordVariable: 'DOCKER_PASSWORD'
                            )
                        ]) {
                        sh '''
                    set +x

                    scp -o BatchMode=yes \
                        -o StrictHostKeyChecking=yes \
                        postgres-docker-compose.yaml \
                        deploy@10.130.0.17:/opt/volunteer-service/compose.yaml

                    printf '%s\\n' "$DOCKER_PASSWORD" |
                    ssh -o BatchMode=yes \
                        -o StrictHostKeyChecking=yes \
                        deploy@10.130.0.17 \
                        "docker login -u '$DOCKER_USER' --password-stdin"

                    ssh -o BatchMode=yes \
                        -o StrictHostKeyChecking=yes \
                        deploy@10.130.0.17 \
                        "cd /opt/volunteer-service &&
                         export APP_VERSION='$APP_VERSION' &&
                         docker compose pull volunteer-service &&
                         docker compose up -d &&
                         docker compose ps"
                '''
                    }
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