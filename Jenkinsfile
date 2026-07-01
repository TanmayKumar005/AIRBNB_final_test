pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
        jdk 'JDK-17'
    }

    environment {
        CHROME_OPTS = '--headless=new --no-sandbox --disable-dev-shm-usage'
        REPORT_DIR = 'reports'
        SCREENSHOT_DIR = 'screenshots'
    }

    parameters {
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run Chrome in headless mode')
        string(name: 'APP_URL', defaultValue: 'https://www.airbnb.com/', description: 'Target Airbnb URL')
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code...'
                checkout scm
            }
        }

        stage('Setup Config') {
            steps {
                echo 'Updating config.properties from build parameters...'
                sh """
                    sed -i 's|app.url=.*|app.url=${params.APP_URL}|g' src/test/resources/config.properties
                    sed -i 's|headless=.*|headless=${params.HEADLESS}|g' src/test/resources/config.properties
                """
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling project...'
                sh 'mvn clean compile test-compile -q'
            }
        }

        stage('Run Tests') {
            steps {
                echo 'Running Airbnb UI tests via TestNG...'
                sh 'mvn test -Dsurefire.suiteXmlFiles=testng.xml'
            }
            post {
                always {
                    echo 'Test execution completed'
                }
            }
        }

        stage('Publish TestNG Report') {
            steps {
                echo 'Publishing TestNG results...'
                testNG reportFilenamePattern: '**/testng-results.xml'
            }
        }

        stage('Publish ExtentReport') {
            steps {
                echo 'Archiving ExtentReports HTML report...'
                publishHTML(target: [
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: "${REPORT_DIR}",
                    reportFiles: 'AirbnbTestReport.html',
                    reportName: 'Airbnb Extent Report',
                    reportTitles: 'Airbnb UI Automation Report'
                ])
            }
        }

        stage('Archive Artifacts') {
            steps {
                echo 'Archiving screenshots and reports...'
                archiveArtifacts artifacts: "${SCREENSHOT_DIR}/**/*.png", allowEmptyArchive: true
                archiveArtifacts artifacts: "${REPORT_DIR}/**/*", allowEmptyArchive: true
                archiveArtifacts artifacts: 'target/surefire-reports/**/*', allowEmptyArchive: true
            }
        }
    }

    post {
        success {
            echo "All Airbnb UI tests passed successfully"
            emailext(
                subject: "BUILD SUCCESS: Airbnb UI Tests - Build #${BUILD_NUMBER}",
                body: """
                    Build Status : SUCCESS
                    Build Number : ${BUILD_NUMBER}
                    Build URL    : ${BUILD_URL}
                    Report       : ${BUILD_URL}Airbnb_Extent_Report/

                    All 10 test cases passed.
                """,
                recipientProviders: [[$class: 'DeveloperInclusion']]
            )
        }
        failure {
            echo "One or more Airbnb UI tests failed"
            emailext(
                subject: "BUILD FAILED: Airbnb UI Tests - Build #${BUILD_NUMBER}",
                body: """
                    Build Status : FAILED
                    Build Number : ${BUILD_NUMBER}
                    Build URL    : ${BUILD_URL}
                    Console Log  : ${BUILD_URL}console

                    Check the console output and screenshots for failure details.
                """,
                recipientProviders: [[$class: 'DeveloperInclusion']]
            )
        }
        always {
            echo 'Cleaning up workspace...'
            cleanWs()
        }
    }
}
