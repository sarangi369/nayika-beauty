pipeline {
    agent {
        label 'worker1'
    }
  environment {
        JAVA_HOME = '/usr/lib/jvm/java-21-amazon-corretto.x86_64'
        PATH = "/usr/lib/jvm/java-21-amazon-corretto.x86_64/bin:${env.PATH}"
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
