pipeline {
    agent any

    stages {
        stage("check environment") {
            steps {
                sh 'java --version'
                sh 'docker --version'
            }
        }
        stage("build") {
            steps {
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
                echo 'deploying'
            }
        }
    }
}