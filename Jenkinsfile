pipeline {
    agent any

    tools {
        // Must match the name defined in Manage Jenkins -> Tools
        maven 'Maven'
    }

    stages {
        stage('Checkout') {
            steps {
                // Pulls the latest source code from your GitHub repository
                git branch: 'master', url: 'https://github.com/CyberBrain18/SeleniumProject.git'
            }
        }

        stage('Build') {
            steps {
                // Compiles the code and downloads dependencies (Selenium, Guava, etc.)
                sh 'mvn clean compile'
            }
        }

        stage('Run Selenium Tests') {
            steps {
                // Executes the main method in your App class
                // The -Dexec.mainClass identifies the entry point of your program
                sh 'mvn exec:java -Dexec.mainClass="com.example.App"'
            }
        }
    }

    post {
        success {
            echo 'Pipeline completed successfully: UI tests passed!'
        }
        failure {
            echo 'Pipeline failed: Please check the console log for Selenium stack traces.'
        }
    }
}
