pipeline {

    agent any

    tools {
        jdk 'jdk-21'
        maven 'maven'
    }

    environment {
        PROJECT_DIR = "campusstay-java-app"

        IMAGE_NAME = "campusstay-app"
        IMAGE_TAG = "v1"
        CONTAINER_NAME = "campusstay-app"

        MYSQL_CONTAINER = "campusstay-mysql"
        MYSQL_ROOT_PASSWORD = "Admin@123"
        MYSQL_DATABASE = "campusstay"
        MYSQL_USER = "campususer"
        MYSQL_PASSWORD = "Campus@123"

        DOCKER_NETWORK = "campusstay-network"

        EMAIL_TO = "jaganbandi06@gmail.com"
    }

    stages {

        stage('Git Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/JaganBandi/Hostel-Management-System-Project.git'
            }
        }

        stage('Create Docker Network') {
            steps {
                sh '''
                docker network create $DOCKER_NETWORK || true
                '''
            }
        }

        stage('Deploy MySQL Database') {
            steps {
                sh '''
                docker stop $MYSQL_CONTAINER || true
                docker rm $MYSQL_CONTAINER || true

                docker run -d \
                --name $MYSQL_CONTAINER \
                --restart always \
                --network $DOCKER_NETWORK \
                -e MYSQL_ROOT_PASSWORD=$MYSQL_ROOT_PASSWORD \
                -e MYSQL_DATABASE=$MYSQL_DATABASE \
                -e MYSQL_USER=$MYSQL_USER \
                -e MYSQL_PASSWORD=$MYSQL_PASSWORD \
                -p 3306:3306 \
                mysql:8.0

                echo "Waiting for MySQL container to start..."
                sleep 45

                docker exec -i $MYSQL_CONTAINER \
                mysql -u root -p$MYSQL_ROOT_PASSWORD $MYSQL_DATABASE < database/campusstay.sql
                '''
            }
        }

        stage('Maven Clean') {
            steps {
                dir("${PROJECT_DIR}") {
                    sh 'mvn clean'
                }
            }
        }

        stage('Maven Compile') {
            steps {
                dir("${PROJECT_DIR}") {
                    sh 'mvn compile'
                }
            }
        }

        stage('Maven Test') {
            steps {
                dir("${PROJECT_DIR}") {
                    sh 'mvn test'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                dir("${PROJECT_DIR}") {
                    withSonarQubeEnv('sonar') {
                        sh '''
                        mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.7.0.6970:sonar \
                        -Dsonar.projectKey=CampusStay \
                        -Dsonar.projectName=CampusStay \
                        -Dsonar.java.binaries=target/classes
                        '''
                    }
                }
            }
        }

        stage('Maven Package') {
            steps {
                dir("${PROJECT_DIR}") {
                    sh 'mvn package'
                }
            }
        }

        stage('Upload WAR to Nexus') {
            steps {
                dir("${PROJECT_DIR}") {
                    sh 'mvn deploy'
                }
            }
        }

        stage('Create Dockerfile') {
            steps {
                dir("${PROJECT_DIR}") {
                    sh '''
                    cat > Dockerfile <<EOF
FROM tomcat:10.1-jdk21

RUN rm -rf /usr/local/tomcat/webapps/*

COPY target/CampusStay.war /usr/local/tomcat/webapps/CampusStay.war

EXPOSE 8080

CMD ["catalina.sh", "run"]
EOF
                    '''
                }
            }
        }

        stage('Docker Build') {
            steps {
                dir("${PROJECT_DIR}") {
                    sh '''
                    docker build -t $IMAGE_NAME:$IMAGE_TAG .
                    '''
                }
            }
        }

        stage('Run CampusStay App Container') {
            steps {
                sh '''
                docker stop $CONTAINER_NAME || true
                docker rm $CONTAINER_NAME || true

                docker run -d \
                --name $CONTAINER_NAME \
                --restart always \
                --network $DOCKER_NETWORK \
                -p 8082:8080 \
                $IMAGE_NAME:$IMAGE_TAG
                '''
            }
        }

        stage('Verify Containers') {
            steps {
                sh '''
                docker ps
                '''
            }
        }
    }

    post {

        success {
            mail to: "${EMAIL_TO}",
                 subject: "SUCCESS: CampusStay CI/CD Pipeline",
                 body: "CampusStay CI/CD pipeline completed successfully. MySQL and CampusStay application are deployed using Docker."
        }

        failure {
            mail to: "${EMAIL_TO}",
                 subject: "FAILED: CampusStay CI/CD Pipeline",
                 body: "CampusStay CI/CD pipeline failed. Please check Jenkins console output."
        }
    }
}
