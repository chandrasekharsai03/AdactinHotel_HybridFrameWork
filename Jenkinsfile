pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
        jdk 'JDK-17'
    }

    environment {
        ALLURE_RESULTS = "${WORKSPACE}/allure-results"
        ALLURE_REPORT = "${WORKSPACE}/allure-report"
        EXTENT_REPORT = "${WORKSPACE}/extent-reports"
        SCREENSHOTS = "${WORKSPACE}/screenshots"
    }

    parameters {
        choice(
            name: 'SUITE',
            choices: ['regression', 'smoke', 'sanity'],
            description: 'Select test suite to execute'
        )
        choice(
            name: 'BROWSER',
            choices: ['chrome', 'firefox', 'edge'],
            description: 'Select browser for execution'
        )
        string(
            name: 'THREAD_COUNT',
            defaultValue: '3',
            description: 'Number of parallel threads'
        )
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Clean Workspace') {
            steps {
                cleanWs()
            }
        }

        stage('Maven Build') {
            steps {
                sh 'mvn clean compile -DskipTests'
            }
        }

        stage('Execute Tests') {
            steps {
                script {
                    def suiteFile = "testng.xml"
                    if (params.SUITE == "smoke") {
                        suiteFile = "testng-smoke.xml"
                    } else if (params.SUITE == "sanity") {
                        suiteFile = "testng-sanity.xml"
                    }

                    sh """
                        mvn clean test \
                            -DsuiteXmlFile=${suiteFile} \
                            -Dbrowser=${params.BROWSER} \
                            -DthreadCount=${params.THREAD_COUNT} \
                            -Dallure.results.directory=${ALLURE_RESULTS}
                    """
                }
            }
            post {
                always {
                    junit 'target/cucumber-reports/*.xml'
                }
                failure {
                    echo "Tests failed. Generating reports..."
                }
            }
        }

        stage('Generate Allure Report') {
            when {
                expression { fileExists('allure-results') }
            }
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn allure:report'
                    } else {
                        bat 'mvn allure:report'
                    }
                }
            }
        }

        stage('Archive Reports') {
            steps {
                archiveArtifacts artifacts: 'extent-reports/**/*', allowEmptyArchive: true
                archiveArtifacts artifacts: 'allure-report/**/*', allowEmptyArchive: true
                archiveArtifacts artifacts: 'screenshots/**/*', allowEmptyArchive: true
                archiveArtifacts artifacts: 'logs/**/*', allowEmptyArchive: true
            }
        }
    }

    post {
        always {
            echo "Pipeline execution completed."
            deleteDir()
        }
        success {
            echo "All tests passed successfully!"
        }
        failure {
            echo "Some tests failed. Check reports for details."
        }
    }
}
