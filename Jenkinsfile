pipeline {
    agent {
        docker {
            image 'maven:3.9-eclipse-temurin-25'
            args  '-v maven-repo:/root/.m2'   // cachea las dependencias entre builds
        }
    }
    stages {
        stage('API Tests') {
            steps {
                sh 'mvn -B clean test'
            }
        }
    }
    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
        }
    }
}
