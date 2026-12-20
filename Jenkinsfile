pipeline {

    agent any

    environment {
        REGISTRY = "localhost:5000"
        IMAGE_NAME = "java-calculator"
    }

    stages {

        stage('1. Checkout Code') {
            steps {
                checkout scm
                echo 'Java source code downloaded successfully'
            }
        }

        stage('2. Java Build & Test') {
            steps {
                echo 'Compiling Java application'

                bat 'if not exist build mkdir build'

                bat 'javac -d build src/main/java/Calculator.java'

                bat 'javac -cp build -d build src/test/java/CalculatorTest.java'

                echo 'Running automated Java tests'

                bat 'java -cp build CalculatorTest'
            }
        }

        stage('3. Build & Tag Docker Image') {
            steps {
                echo 'Building Docker image'

                bat "docker build -t ${REGISTRY}/${IMAGE_NAME}:${BUILD_NUMBER} -t ${REGISTRY}/${IMAGE_NAME}:latest ."
            }
        }

        stage('4. Push Image to Registry') {
            steps {
                echo 'Pushing Docker images to local registry'

                bat "docker push ${REGISTRY}/${IMAGE_NAME}:${BUILD_NUMBER}"

                bat "docker push ${REGISTRY}/${IMAGE_NAME}:latest"
            }
        }
    }

    post {
        success {
            echo "Pipeline completed successfully!"
        }

        failure {
            echo "Pipeline failed!"
        }
    }
}
