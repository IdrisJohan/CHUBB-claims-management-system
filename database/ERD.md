# Entity Relationship Diagram

Staff (1) ------< Claims (Many)

Claims (1) -----< ClaimDocuments (Many)

## Relationships

- One staff member can manage many claims.
- One claim can be assigned to one staff member.
- One claim can contain many documents.
- One document belongs to one claim.