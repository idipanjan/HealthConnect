CREATE TABLE patients (
    id UUID PRIMARY KEY,
    name TEXT NOT NULL,
    email TEXT NOT NULL,
    phone TEXT,
    CONSTRAINT patients_email_lowercase CHECK (email = lower(email)),
    CONSTRAINT patients_email_unique UNIQUE (email)
);
