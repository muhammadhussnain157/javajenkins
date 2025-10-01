pipeline {
    agent any
    
    tools {
        maven 'Maven-3.9.0' // Make sure this matches your Jenkins Maven installation
        jdk 'JDK-11'        // Make sure this matches your Jenkins JDK installation
    }
    
    environment {
        MAVEN_OPTS = '-Dmaven.compiler.debug=true'
    }
    
    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out source code...'
                checkout scm
            }
        }
        
        stage('Build') {
            steps {
                echo 'Building the application...'
                bat 'mvn clean compile'
            }
        }
        
        stage('Test') {
            steps {
                echo 'Running unit tests...'
                bat 'mvn test'
            }
            post {
                always {
                    // Publish test results
                    junit '**/target/surefire-reports/*.xml'
                    
                    // Publish coverage reports (if using JaCoCo)
                    publishHTML([
                        allowMissing: false,
                        alwaysLinkToLastBuild: true,
                        keepAll: true,
                        reportDir: 'target/site/jacoco',
                        reportFiles: 'index.html',
                        reportName: 'Coverage Report'
                    ])
                }
            }
        }
        
        stage('Package') {
            steps {
                echo 'Creating JAR package...'
                bat 'mvn package -DskipTests'
            }
            post {
                success {
                    // Archive the built JAR file
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }
        
        stage('Code Quality Analysis') {
            steps {
                echo 'Running code quality checks...'
                bat 'mvn verify'
            }
        }
        
        stage('Deploy to Staging') {
            when {
                branch 'master'
            }
            steps {
                echo 'Deploying to staging environment...'
                // Add your deployment steps here
                bat 'echo "Deployment simulation - JAR ready for staging"'
            }
        }
    }
    
    post {
        always {
            echo 'Pipeline completed!'
        }
        success {
            echo 'Pipeline succeeded! 🎉'
            // You can add notification steps here (email, Slack, etc.)
        }
        failure {
            echo 'Pipeline failed! 😞'
            // You can add failure notification steps here
        }
        cleanup {
            // Clean up workspace
            cleanWs()
        }
    }
}