# Security policy

This is an educational project demonstrating enterprise application
evolution, including a public, sanitized vulnerability-treatment loop:
intake, triage, agent-assisted remediation on isolated branches,
verification, human review, and progress reporting. The full description
is in [docs/vulnerability-treatment/README.md](docs/vulnerability-treatment/README.md).

## Reporting a vulnerability

Please use GitHub's private vulnerability reporting for this repository
(Security tab → Report a vulnerability) rather than opening a public
issue. Include the affected module, the dependency or code path involved,
and steps to reproduce if you have them.

## Supported versions

Only the `main` branch is maintained. Fixes land on `main` through
`fix/vuln-*` branches with human review before merge; there is no
auto-merge for security fixes.
