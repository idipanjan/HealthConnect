# ADR 0001 — Appointment booking ownership

**Status** Accepted  
**Date** 2026-11-27

## Context

Two patients can see the same slot as available and try to book it at the same time. A cancelled booking must remain visible in history, and an eligible slot must be available for rebooking.

## Decision

The Appointment Service owns slots and bookings. Its PostgreSQL database enforces at most one active booking per slot, including when requests reach different service instances. The booking response confirms success after the transaction commits. If two requests compete for a bookable slot and one commits, the other receives HTTP 409 Conflict.

Cancellation preserves the booking in history. A cancelled booking frees the slot for a new booking if the slot is still bookable.

## Rationale

An availability check can return the same result to both patients before either booking commits. Enforcing the rule in PostgreSQL protects the committed state. Uniqueness across all bookings for a slot would also count cancelled bookings and prevent rebooking.

## Verification

- Submit two concurrent booking requests for one bookable slot. Verify one success, one HTTP 409 Conflict, and exactly one active booking in PostgreSQL.
- Cancel the winning booking and book the slot again while it is still bookable. Verify that history contains both the cancelled booking and the new active booking.

The database enforcement mechanism and transaction implementation will be chosen during the booking module.