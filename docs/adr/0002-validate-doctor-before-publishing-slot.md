# ADR 0002 — Validate the doctor before publishing a slot

**Status** Accepted  
**Date** 2026-11-27

## Context

Directory owns doctor profiles. Appointment owns slots and needs to know whether the doctor exists before making a slot available to patients.

## Decision

Appointment checks the doctor ID with Directory before saving a slot.

- If Directory confirms the doctor exists, Appointment can save and publish the slot after its own validation succeeds.
- If Directory confirms the doctor does not exist, Appointment reports that the doctor was not found and saves no slot.
- If Directory is temporarily unavailable, Appointment returns HTTP 503 Service Unavailable and saves no slot. The doctor can retry later.

## Trade-off

Publication depends on Directory being reachable. Asking the doctor to retry keeps the first version simple. Accepting pending requests would require durable storage, background retries, and a way for the doctor to see the outcome.

## Verification

Test publication with an existing doctor, an unknown doctor ID, and an unavailable Directory. For the outage case, verify both the HTTP 503 response and the absence of a saved slot. After Directory recovers, retry a valid request and verify that the slot becomes available.