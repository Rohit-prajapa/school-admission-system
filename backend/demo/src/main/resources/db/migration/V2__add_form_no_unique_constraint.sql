ALTER TABLE admission_applications
    ALTER COLUMN form_no SET NOT NULL;

ALTER TABLE admission_applications
    ADD CONSTRAINT uk_admission_form_no UNIQUE (form_no);