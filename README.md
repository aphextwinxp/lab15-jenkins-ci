# lab15-jenkins-ci

Laboratory work 15: Jenkins CI/CD pipeline for regression testing.

- Unit and integration tests: JUnit 5 (Surefire, Failsafe)
- Coverage: JaCoCo
- Mutation analysis: PIT
- UI tests: Selenium WebDriver (headless Chrome)
- Static analysis: SonarQube
- Pipeline: Jenkinsfile (Declarative)

Test suites are selected with Maven profiles: smoke, regression, ui, full.