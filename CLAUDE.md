# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Overview

REST API automation framework testing the public [restful-booker](https://restful-booker.herokuapp.com) demo API. Stack: Java + Maven + RestAssured + TestNG + Allure. POJO-based (de)serialization via Gson.

## Commands

```bash
# Compile
mvn clean compile

# Run a suite (suite XML selects tests by TestNG group)
mvn test -DsuiteXmlFile=testng-smoke.xml
mvn test -DsuiteXmlFile=testng-qa.xml      # sanity/reg/prod/sanity variants also exist

# Run a single test class
mvn test -Dtest=testCreateBooking

# Run a single test method
mvn test -Dtest=testCreateBooking#testVerifyCreateBookingPOST01

# Allure report from results
allure serve allure-results
```

Note: `pom.xml` has **no maven-surefire-plugin configured**, so `-DsuiteXmlFile=` is not wired in yet — running suite XMLs requires adding surefire with `<suiteXmlFiles>`. Class-level `mvn test -Dtest=...` works via surefire defaults. Tests are also runnable directly from the IDE against the suite XMLs.

## Architecture

Two source roots split responsibilities:

- **`src/main/java`** — reusable framework code (no tests):
  - `endpoints/APIConstants.java` — base URL + all endpoint paths as static constants.
  - `pojos/` — request/response models. `Booking`/`BookingDates` (nested) for requests, `BookingResponse`/`Auth`/`AuthResponse` for responses.
  - `modules/PayloadManager.java` — builds request payloads (Java object → JSON string via Gson) and parses responses (JSON string → POJO). All request bodies are constructed here, not in tests.

- **`src/test/java`**:
  - `base/BaseTest.java` — `@BeforeMethod setUp()` builds a shared `RequestSpecification` (base URI + JSON content-type) and instantiates `PayloadManager` + `AssertActions`. **All test classes extend `BaseTest`** and reuse its `requestSpecification`, `response`, `vRes` fields.
  - `asserts/AssertActions.java` — reusable assertion wrappers (mixes TestNG `assertEquals` and AssertJ fluent asserts). Use these instead of raw asserts in tests.
  - `tests/crud/` — CRUD tests per resource. `tests/sample/` — integration flow skeleton.

Test flow pattern: `given().spec(requestSpecification).basePath(APIConstants.X).body(payloadManager.buildX())` → `.when().post()` → parse with `payloadManager` → verify with `assertActions`.

## Test selection / groups

- Tests are tagged with TestNG `groups` (e.g. `@Test(groups = {"qa"})`). Suite XMLs (`testng-*.xml`) filter by `<groups><run><include name="..."/>`.
- **Known mismatch:** `testng-smoke.xml` includes group `smoke` and references class `org.example.sample.TestIntegrationSample`, but the actual tests are in package `org.example.tests.sample` and tagged group `qa`. Fix the package path and group name when wiring suites.

## Test data

- `src/test/resources/data.properties` — expected values (names, status codes) as key/value.
- `src/test/resources/testData.xlsx` — Excel data (Apache POI is a dependency); no reader wired yet.
- Currently `PayloadManager` hardcodes payload values rather than reading from these files.
