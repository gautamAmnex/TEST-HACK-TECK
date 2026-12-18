# Book store (test project for Dvapar)

A small Java book store with **problems planted on purpose**, so Dvapar has something to find and fix.
Every key and password in it is made up. Do not deploy it.

Run it: `mvn verify` (9 tests), then `java -cp "target/bookstore.jar;target/lib/*" com.example.bookstore.BookStoreApp`
and open http://localhost:8080/search?title=Gitanjali

## What Dvapar should find

| Kind | Where | Problem |
|---|---|---|
| Code | `BookSearch.java` | SQL built by joining text (SQL injection) |
| Code | `Backup.java` | Command built by joining text (command injection) |
| Code | `Cart.java` | Deserializing untrusted bytes |
| Code | `Customers.java` | MD5 password fingerprint |
| Secret | `PaymentSettings.java` | API key in the code |
| Secret, history only | `src/main/resources/database.yml` (first commit) | Password, deleted in the second commit |
| Library | `log4j-core 2.14.1` | Log4Shell, on the CISA KEV list: score about 96, P1 |
| Library | `commons-text 1.9` | Text4Shell, critical |
| Library | `snakeyaml 1.33` | High |
| Licence | `itextpdf` | AGPL, denied by the licence policy |
| Dockerfile | `Dockerfile` | `latest` tag, `ADD`, no `USER`, no `HEALTHCHECK` |
| Kubernetes | `k8s/deployment.yaml` | privileged, hostNetwork, root, privilege escalation, `latest` |
| Terraform | `terraform/main.tf` | public S3 bucket, SSH open to the internet |

The release gate is **Blocked**.

## What Solve issues should fix

Prepared statement, separate command arguments, deserialization filter, SHA-256, the API key moved to an
environment variable, safer Dockerfile, Kubernetes and Terraform, and library upgrades. The project's 9 tests
must still pass after the fixes.

## What needs a person

* The two secrets stay in the Git history: mark them revoked and ask for an exception, approved by a different
  user with the release role.
* `itextpdf` is used by `Invoice.java`, so Solve does not remove it: replace it or ask for an exception.
