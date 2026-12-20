pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
                echo 'Source code downloaded from GitHub'
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java application'

                bat 'if not exist build mkdir build'

                bat 'javac -d build src/main/java/Calculator.java'

                bat 'javac -cp build -d build src/test/java/CalculatorTest.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Running automated tests'

                bat 'java -cp build CalculatorTest'
            }
        }

        stage('Execute') {
            steps {
                echo 'Running Java Calculator'

                bat 'java -cp build Calculator'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline completed successfully!'
        }

        failure {
            echo 'CI Pipeline failed. Check the console output.'
        }
    }
}
