CREATE TABLE courses (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institutions(id),
    code VARCHAR(64) NOT NULL,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT uq_courses_institution_code UNIQUE (institution_id, code)
);

CREATE TABLE batches (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institutions(id),
    course_id BIGINT NOT NULL REFERENCES courses(id),
    code VARCHAR(64) NOT NULL,
    name VARCHAR(255) NOT NULL,
    academic_year VARCHAR(32) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT uq_batches_institution_code UNIQUE (institution_id, code),
    CONSTRAINT uq_batches_id_institution UNIQUE (id, institution_id)
);

CREATE INDEX idx_courses_institution_id ON courses(institution_id);
CREATE INDEX idx_batches_institution_id ON batches(institution_id);
CREATE INDEX idx_batches_course_id ON batches(course_id);
