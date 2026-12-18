# QA Automated Build & Test Report (Attempt 2)

- **Overall Verdict:** `PASSED`
- **Compiled:** `True`
- **Built:** `True`
- **Tests Passed:** `True` (`gradle test`)
- **Exit Code:** `0`
- **Tests Run:** `21` (failures=`0`, errors=`0`, skipped=`0`)
- **Timed Out:** `False`
- **Duration:** `5.07s`
- **Summary:** All 21 test(s) passed (skipped=0).

## Test Output (stdout)
```text
> Task :compileJava
> Task :processResources
> Task :classes
> Task :compileTestJava
> Task :processTestResources NO-SOURCE
> Task :testClasses
2026-12-19T09:41:30.419+11:00  INFO 95273 --- [project-manager-api] [ionShutdownHook] j.LocalContainerEntityManagerFactoryBean : Closing JPA EntityManagerFactory for persistence unit 'default'
2026-12-19T09:41:30.420+11:00  INFO 95273 --- [project-manager-api] [ionShutdownHook] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Shutdown initiated...
2026-12-19T09:41:30.421+11:00  INFO 95273 --- [project-manager-api] [ionShutdownHook] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Shutdown completed.
2026-12-19T09:41:30.422+11:00  INFO 95273 --- [project-manager-api] [ionShutdownHook] j.LocalContainerEntityManagerFactoryBean : Closing JPA EntityManagerFactory for persistence unit 'default'
2026-12-19T09:41:30.422+11:00  INFO 95273 --- [project-manager-api] [ionShutdownHook] com.zaxxer.hikari.HikariDataSource       : HikariPool-2 - Shutdown initiated...
2026-12-19T09:41:30.423+11:00  INFO 95273 --- [project-manager-api] [ionShutdownHook] com.zaxxer.hikari.HikariDataSource       : HikariPool-2 - Shutdown completed.
2026-12-19T09:41:30.423+11:00  INFO 95273 --- [project-manager-api] [ionShutdownHook] j.LocalContainerEntityManagerFactoryBean : Closing JPA EntityManagerFactory for persistence unit 'default'
> Task :test

BUILD SUCCESSFUL in 4s
4 actionable tasks: 4 executed
Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.0.0/userguide/configuration_cache_enabling.html
```

## Diagnostics (stderr)
```text
OpenJDK 64-Bit Server VM warning: Sharing is only supported for boot loader classes because bootstrap classpath has been appended
```
