pipeline {
    agent any

    options {
        timeout(time: 20, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '20'))
        timestamps()
        disableConcurrentBuilds()
    }

    parameters {
        choice(name: 'SUITE', choices: ['regression', 'smoke', 'full'],
               description: 'smoke = only smoke; regression = smoke + regression + quality; full = also nightly stage')
        booleanParam(name: 'FORCE_UI', defaultValue: false,
                     description: 'Force UI tests and PIT mutation analysis (Nightly stage)')
    }

    triggers {
        pollSCM('H/2 * * * *')
        cron('H 3 * * *')
    }

    environment {
        BASE_URL = 'https://practicetestautomation.com'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn -B -ntp -DskipTests clean test-compile'
            }
        }

        stage('Smoke') {
            steps {
                bat 'mvn -B -ntp test -Psmoke -Dtest.failure.ignore=false'
            }
        }

        stage('Regression') {
            when {
                expression { params.SUITE != 'smoke' }
            }
            steps {
                bat 'mvn -B -ntp verify -Pregression'
            }
        }

        stage('Quality') {
            when {
                expression { params.SUITE != 'smoke' }
            }
            steps {
                withSonarQubeEnv('sonarqube') {
                    bat 'mvn -B -ntp org.sonarsource.scanner.maven:sonar-maven-plugin:4.0.0.4121:sonar -Dsonar.projectKey=lab15-jenkins-ci'
                }
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Nightly') {
            when {
                anyOf {
                    triggeredBy 'TimerTrigger'
                    expression { params.FORCE_UI }
                    expression { params.SUITE == 'full' }
                }
            }
            parallel {
                stage('UI tests') {
                    steps {
                        bat 'mvn -B -ntp test -Pui -Djacoco.skip=true'
                    }
                }
                stage('PIT mutation') {
                    steps {
                        bat 'mvn -B -ntp org.pitest:pitest-maven:mutationCoverage'
                    }
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml, target/failsafe-reports/*.xml'
            script {
                if (fileExists('target/site/jacoco/jacoco.xml')) {
                    recordCoverage(
                        tools: [[parser: 'JACOCO', pattern: 'target/site/jacoco/jacoco.xml']],
                        sourceCodeRetention: 'LAST_BUILD')
                }
                if (fileExists('target/allure-results')) {
                    allure includeProperties: false, jdk: '', commandline: 'allure', results: [[path: 'target/allure-results']]
                }
            }
            archiveArtifacts artifacts: 'target/pit-reports/**', allowEmptyArchive: true
        }
        regression {
            script {
                currentBuild.description = "REGRESSION introduced in build #${env.BUILD_NUMBER}"
            }
        }
        fixed {
            script {
                currentBuild.description = "FIXED in build #${env.BUILD_NUMBER}: regression resolved"
            }
        }
        cleanup {
            cleanWs(deleteDirs: true, notFailBuild: true)
        }
    }
}