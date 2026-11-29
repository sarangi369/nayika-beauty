pipeline {
    agent {
        label 'worker1'
    }
 
    stages {
        stage('Git clone') {
            steps {
                git branch: 'main', credentialsId: 'git-cred', url: 'https://github.com/sarangi369/nayika-beauty.git'
            }
        }
        stage('Compile') {
            steps {
                sh 'mvn clean compile'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }
        stage('package') {
            steps {
                sh 'mvn package'
            }
        }
    }
}
