pipeline {
    agent any

    tools {
        maven 'Maven3'   
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }
        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }
    }

    post {
        success {
            slackSend(
                channel: '#jenkins-notifications',
                color: 'good',
                message: "✅ SUCCÈS : ${env.JOB_NAME} #${env.BUILD_NUMBER} (<${env.BUILD_URL}|Voir le build>)"
            )
        }
        failure {
            slackSend(
                channel: '#jenkins-notifications',
                color: 'danger',
                message: "❌ ÉCHEC : ${env.JOB_NAME} #${env.BUILD_NUMBER} (<${env.BUILD_URL}|Voir le build>)"
            )
        }
        always {
            echo 'Pipeline terminé.'
        }
    }
}