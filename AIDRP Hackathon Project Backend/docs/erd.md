```mermaid
erDiagram
    users ||--o{ allocations : requests
    resources ||--o{ allocations : includes
    alerts {
        bigint id PK
        varchar title
        text description
        varchar severity
        varchar status
        timestamptz created_at
        timestamptz updated_at
    }
    users {
        bigint id PK
        varchar username
        varchar password
        varchar role
        timestamptz created_at
        timestamptz updated_at
    }
    resources {
        bigint id PK
        varchar name
        varchar type
        int quantity
        varchar location
        timestamptz created_at
        timestamptz updated_at
    }
    allocations {
        bigint id PK
        bigint resource_id FK
        int quantity
        varchar assigned_to
        varchar status
        timestamptz created_at
        timestamptz updated_at
    }
    ingestion_records {
        bigint id PK
        varchar source
        text payload
        varchar status
        timestamptz created_at
        timestamptz updated_at
    }
```




