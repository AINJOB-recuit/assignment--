DROP TABLE IF EXISTS approval_history;
DROP TABLE IF EXISTS approval_line;
DROP TABLE IF EXISTS approval_document;
DROP TABLE IF EXISTS employee;

CREATE TABLE employee (
    id       BIGSERIAL PRIMARY KEY,
    name     VARCHAR(50) NOT NULL,
    position VARCHAR(50) NOT NULL
);

CREATE TABLE approval_document (
    id           BIGSERIAL PRIMARY KEY,
    title        VARCHAR(200) NOT NULL,
    drafter_id   BIGINT       NOT NULL REFERENCES employee (id),
    status       SMALLINT     NOT NULL,
    current_step INT          NOT NULL,
    version      BIGINT       NOT NULL DEFAULT 0,
    created_at   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE approval_line (
    id           BIGSERIAL PRIMARY KEY,
    document_id  BIGINT   NOT NULL REFERENCES approval_document (id),
    step_order   INT      NOT NULL,
    approver_id  BIGINT   NOT NULL REFERENCES employee (id),
    status       SMALLINT NOT NULL,
    processed_at TIMESTAMP,
    UNIQUE (document_id, step_order)
);

CREATE TABLE approval_history (
    id          BIGSERIAL PRIMARY KEY,
    document_id BIGINT    NOT NULL REFERENCES approval_document (id),
    employee_id BIGINT    NOT NULL REFERENCES employee (id),
    step_order  INT       NOT NULL,
    action      SMALLINT  NOT NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
