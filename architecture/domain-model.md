# Domain Model

## Entities

- Claim
- Staff
- ClaimDocument
- ClaimStatus

## Relationships

Staff (1) -> (Many) Claims

Claim (1) -> (Many) ClaimDocuments

## Claim Lifecycle

SUBMITTED

↓

UNDER_REVIEW

↓

APPROVED / REJECTED