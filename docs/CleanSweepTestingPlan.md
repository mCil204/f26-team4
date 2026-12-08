**Project Name:** CleanSweep \
**Version:** 1.0 \
**Date:** 2026-12-01 \
**Purpose:** Requirements test plan for the CleanSweep application

## Actors

- Provider P: Cleaning Company or Cleaning Professional
- Customer C: User seeking cleaning services
- Service S: Cleaning Service offered by a Provider

## Use Cases

#### 1. Provider US-20 - Create cleaner profile, US-21 - Define services and pricing.

1. Provider P1 registers for the first time creates a new profile with business information.
2. P1 adds specialties, prices, and availability to profile.
3. P1 creates a new service S1 with searchable criteria (Business Name, Location, Description).
4. P1 logs out.

#### 2. Customer: US‑1 — Register & manage profile

1. Customer C1 registers for the first time and creates a profile.
2. C1 edits their profile with updated information.
3. C1 exits.

#### 3. Customer: US‑2 — Browse a selection of available cleaners based on preferences, US‑3 — Book a cleaning appointment

1. Customer C2 logs in for the first time and creates a profile.
2. C2 edits their profile with updated information.
3. Customer C2 selects browse tab.
4. Customer C2 filters services based on preferences.
5. C2 books a service at a specific time and cleaning type.
6. View appointment(s) at profile dashboard.

#### 4. Customer: US‑4 — Cancel a cleaning appointment 

1. Customer C1 logs in and navigates to the profile page.
2. C1 navigates to apointments tab with a list of their appointments.
3. C1 views the list of providers.
4. C1 selects a provider to cancel.

#### 5. Provider: US-30 - Edit and update profile

1. Provider P1 logs in and lands on profile page.
2. P1 navigates to edit profile page.
3. P1 updates profile with correct/updated information
4. P1 exits


## CROSS-CUTTING TEST SCENARIOS (Non-Functional Requirements)

### Performance Requirements

**Scenario P1: Discover page response time < 2 seconds**

- **Setup:** Server under typical load
- **Steps:**
  1. Measure response time for "Browse" page load with at least 5 active providers
  2. Repeat 10 times
- **Expected Outcome:** 95% of requests ≤ 2 seconds

**Scenario P2:** Cleaner profile card details load < 1.5 seconds

- **Setup:** Server under typical load
- **Steps:**
  1. Measure response time for loading a cleaner profile with 5 services and 10 reviews
  2. Repeat 10 times
- **Expected Outcome:** 95% of requests ≤ 1.5 seconds

### Security & Privacy Requirements

**Scenario S1:** Role based access control for cleaner and customer data

- **Setup:** Customer tries to access cleaner-only data and vice versa
- **Steps:**
  1. Customer logs in.
  2. Attempts to navigate to "/cleaner/profile" and access cleaner-only data.
  3. Observe the response.
- **Expected Outcome:**
  - Access is denied.
  - Customer is redirected to an error page or login page.
  - No sensitive cleaner data is exposed to the customer.

### Usability Requirements

**Scenario U1:** New customer completes registration and books a service within 5 minutes

- **Setup:** New customer participates in hallway testing with a facilitator observing the process.
- **Steps:**
  1. New customer logs in for the first time and creates a profile.
  2. Customer edits their profile to add preferences.
  3. Customer browses available services and selects one.
  4. Customer books a service with a provider.
  5. Record the time taken from login to booking confirmation.
- **Expected Outcome:**
  - Time to complete registration and book a service is ≤ 5 minutes.