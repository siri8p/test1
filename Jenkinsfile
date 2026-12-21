pipeline {
    agent any

    options {
        disableConcurrentBuilds()
    }

    tools {
        maven 'MyMaven'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'master', url: 'https://github.com/siri8p/test1.git'
            }
        }

        stage('Build and Test') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t test111:latest .'
            }
        }

        stage('Run Container') {
            steps {
                bat '''
                    docker container inspect test111-jenkins-add1 >nul 2>&1
                    if not errorlevel 1 (
                        docker rm -f test111-jenkins-add1
                        if errorlevel 1 exit /b 1
                    )

                    docker run -d --name test111-jenkins-add1 -e SERVER_PORT=8082 -p 127.0.0.1:8084:8082 test111:latest
                    exit /b %ERRORLEVEL%
                '''
            }
        }
        stage('Push to Docker Hub') {
            steps {
                withCredentials([string(credentialsId: 'jenkinspush', variable: 'jen')]) {
                    bat '''
                @echo off
                echo %jen%| docker login --username siri781 --password-stdin
                exit /b %ERRORLEVEL%
            '''
                }

                bat 'docker tag test111:latest siri781/test111:v1'
                bat 'docker push siri781/test111:v1'
            }
        }

    }
}