pipeline {
  agent any
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Backend Test') {
      steps { dir('backend') { sh 'mvn -B test package' } }
    }
    stage('Frontend Build') {
      steps { dir('frontend') { sh 'npm install' ; sh 'npm run build' } }
    }
    stage('Docker Build') { steps { sh 'docker compose build' } }
  }
  post {
    success { echo 'Hospital application build completed successfully.' }
    failure { echo 'Pipeline failed. Review the stage logs.' }
  }
}
