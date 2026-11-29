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

        stage('package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }
        stage('Docker image creation') {
            steps {
                sh 'docker build -t nayika-image:v1 .'
            }
        }
        stage('Docker conatiner creation') {
            steps {
                sh 'docker run -d --name nayika-conatiner -p 8085:8080 nayika-image:v1'
            }
        }
    }
}
