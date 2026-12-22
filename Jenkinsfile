
pipeline {
    agent any

    stages {

        stage('Git Checkout') {
            steps {
                echo 'GitHub source code checked out successfully'
            }
        }

        stage('Maven Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Unit Testing') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Package Application') {
            steps {
                bat 'mvn package'
            }
        }
    }

    post {
        always {
            junit '**/target/surefire-reports/*.xml'
        }

        success {
            echo 'Employee Management Build Successful!'
        }

        failure {
            echo 'Build Failed! Check Console Output.'
        }
    }
}
