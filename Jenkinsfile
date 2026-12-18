pipeline {
    agent any

    environment {
        NEW_VERSION = '1.3.0'
        SERVER_CREDENTIALS = credentials('nexus')
    }

    stages {
        stage("check environment") {
            steps {
                sh 'java --version'
                sh 'docker --version'
            }
        }
        stage("build") {
            steps {
                echo "building new version ${NEW_VERSION}"
                sh './gradlew assemble'
            }
        }
        stage("test") {
            steps {
                sh './gradlew test'
            }
        }
        stage("deploy") {
            steps {
                echo "${SERVER_CREDENTIALS}"
                echo 'deploying'
                withCredentials([
                        usernamePassword(credentials: 'nexus', usernameVariable: 'USER', passwordVariable: 'PWD')
                    ]) {
                    sh "some script ${USER} ${PWD}"
                }
            }
        }
    }
}