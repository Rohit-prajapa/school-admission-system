CREATE TABLE staff_roles (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institutions(id),
    staff_email VARCHAR(255) NOT NULL,
    role_name VARCHAR(64) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT uq_staff_roles_institution_email_role UNIQUE (institution_id, staff_email, role_name)
);

CREATE INDEX idx_staff_roles_institution_id ON staff_roles(institution_id);
CREATE INDEX idx_staff_roles_institution_email ON staff_roles(institution_id, staff_email);
