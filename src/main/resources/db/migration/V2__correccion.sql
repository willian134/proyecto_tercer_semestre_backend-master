
DROP TABLE IF EXISTS users CASCADE;
DROP TABLE IF EXISTS skills CASCADE;
DROP TABLE IF EXISTS projects CASCADE;


CREATE TABLE projects (
                          id              BIGINT GENERATED ALWAYS AS IDENTITY,
                          title           VARCHAR(150) NOT NULL,
                          estimate        NUMERIC(12, 2) NOT NULL DEFAULT 0.00,
                          description     TEXT,
                          estimated_time  DATE,
                          work_level      VARCHAR(50),
                          type_work       VARCHAR(50),
                          created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),

                          CONSTRAINT pk_projects PRIMARY KEY (id),
                          CONSTRAINT chk_projects_estimate_non_negative CHECK (estimate >= 0)
);


CREATE TABLE skills (
                        id              BIGINT GENERATED ALWAYS AS IDENTITY,
                        project_id      BIGINT NOT NULL,
                        description     VARCHAR(200) NOT NULL,
                        created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),

                        CONSTRAINT pk_skills PRIMARY KEY (id),
                        CONSTRAINT fk_skills_project FOREIGN KEY (project_id)
                            REFERENCES projects (id)
                            ON DELETE CASCADE
                            ON UPDATE CASCADE
);

CREATE INDEX idx_skills_project_id ON skills (project_id);

CREATE TABLE users (
                       id              BIGINT GENERATED ALWAYS AS IDENTITY,
                       skill_id        BIGINT NOT NULL,
                       fullname        VARCHAR(100) NOT NULL,
                       email           VARCHAR(150) NOT NULL,
                       contact         VARCHAR(20),
                       state           VARCHAR(50) NOT NULL DEFAULT 'ACTIVE',
                       created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),

                       CONSTRAINT pk_users PRIMARY KEY (id),
                       CONSTRAINT uq_users_email UNIQUE (email),
                       CONSTRAINT fk_users_skill FOREIGN KEY (skill_id)
                           REFERENCES skills (id)
                           ON DELETE RESTRICT
                           ON UPDATE CASCADE
);

CREATE INDEX idx_users_skill_id ON users (skill_id);