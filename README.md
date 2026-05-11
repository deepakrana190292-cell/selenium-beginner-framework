Selenium Beginner Framework
===========================

Quickstart
----------

From project root (Windows cmd.exe):

cd /d C:\Users\dell\eclipse-workspace\selenium-beginner-framework
mvn test

Run a specific test class (example):

mvn -Dtest=tests.LoginTest test

Run tests in headless mode (uses Chrome headless):

mvn -Pheadless test

Reports and Artifacts
---------------------

- Extent HTML reports are written to `reports/` with timestamped filenames (e.g. `reports/index_YYYYMMDD_HHMMSS.html`).
- Screenshots are saved to `screenshots/` and attached to the Extent report on failures.
- Surefire/TestNG raw reports are in `target/surefire-reports/`.

Logging
-------

This project uses Log4j2. The Maven POM includes a SLF4J -> Log4j2 binding so framework and third-party logs appear in the Log4j system.

Extending/Customization
-----------------------

- To enable headless by default, set `headless=true` in `src/test/resources/config.properties` or run with `-Dheadless=true`.
- To include test logs in the Extent report, the framework registers a lightweight log collector that captures logs per-test and attaches them to the generated report.

Troubleshooting
---------------

- If you see Selenium CDP warnings about a devtools mismatch, they are informational; you can add a matching `selenium-devtools-vXX` dependency if needed.
- If SLF4J complains about missing binder, ensure Maven dependencies are up to date and run `mvn -U test`.

Contact
-------

If you want me to add CI integration (GitHub Actions), data-driven tests, or more robust logging/reporting features, tell me which and I'll implement them.
