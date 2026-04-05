pipeline {

    agent any

    tools {
        jdk 'JDK17'
        maven 'maven 3.9.9'
    }

    stages {

        stage('Clone Repo') {
            steps {
                git url: 'https://github.com/your-username/student-result-app.git'
            }
        }

        stage('Build Maven') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t student-result-app .'
            }
        }

        stage('Push Docker Image') {
            steps {
                bat 'docker tag student-result-app username/student-result-app'
                bat 'docker push username/student-result-app'
            }
        }

        stage('Deploy to Kubernetes') {
            steps {
                bat 'kubectl apply -f deployment.yaml'
            }
        }
    }
}
