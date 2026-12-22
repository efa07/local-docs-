CREATE TABLE audit_event (
 tenant_id VARCHAR(128) NOT NULL, event_id CHAR(36) NOT NULL, actor_id VARCHAR(255) NOT NULL,
 action_code VARCHAR(80) NOT NULL, domain_code VARCHAR(40) NOT NULL, resource_type VARCHAR(80) NOT NULL,
 resource_id VARCHAR(128) NOT NULL, outcome VARCHAR(40) NOT NULL, occurred_at TIMESTAMP(6) NOT NULL,
 correlation_id VARCHAR(128) NOT NULL, request_id VARCHAR(128), summary_code VARCHAR(80) NOT NULL,
 PRIMARY KEY (tenant_id,event_id),
 KEY idx_audit_resource (tenant_id,resource_type,resource_id,occurred_at,event_id),
 KEY idx_audit_correlation (tenant_id,correlation_id,occurred_at),
 KEY idx_audit_time (tenant_id,occurred_at,event_id)
) ENGINE=InnoDB;
CREATE TABLE policy_definition (
 tenant_id VARCHAR(128) NOT NULL, definition_id CHAR(36) NOT NULL, category VARCHAR(80) NOT NULL,
 policy_key VARCHAR(128) NOT NULL, created_by VARCHAR(255) NOT NULL, created_at TIMESTAMP(6) NOT NULL,
 PRIMARY KEY (tenant_id,definition_id), UNIQUE KEY uq_policy_key (tenant_id,category,policy_key)
) ENGINE=InnoDB;
CREATE TABLE policy_draft (
 tenant_id VARCHAR(128) NOT NULL, draft_id CHAR(36) NOT NULL, definition_id CHAR(36) NOT NULL,
 revision BIGINT NOT NULL, state VARCHAR(24) NOT NULL, content_json LONGTEXT NOT NULL,
 schema_version INT NOT NULL, source_ref VARCHAR(255) NOT NULL, maker_id VARCHAR(255) NOT NULL,
 reviewer_id VARCHAR(255), approver_id VARCHAR(255), updated_at TIMESTAMP(6) NOT NULL,
 PRIMARY KEY (tenant_id,draft_id), KEY idx_draft_definition (tenant_id,definition_id,state),
 CONSTRAINT fk_draft_definition FOREIGN KEY (tenant_id,definition_id) REFERENCES policy_definition (tenant_id,definition_id)
) ENGINE=InnoDB;
CREATE TABLE policy_version (
 tenant_id VARCHAR(128) NOT NULL, version_id CHAR(36) NOT NULL, definition_id CHAR(36) NOT NULL,
 version_number BIGINT NOT NULL, canonical_json LONGTEXT NOT NULL, schema_version INT NOT NULL,
 content_sha256 CHAR(64) NOT NULL, source_ref VARCHAR(255) NOT NULL, maker_id VARCHAR(255) NOT NULL,
 reviewer_id VARCHAR(255) NOT NULL, approver_id VARCHAR(255) NOT NULL,
 published_at TIMESTAMP(6) NOT NULL, effective_from DATETIME(6) NOT NULL, effective_until DATETIME(6),
 PRIMARY KEY (tenant_id,version_id), UNIQUE KEY uq_policy_version (tenant_id,definition_id,version_number),
 KEY idx_policy_effective (tenant_id,definition_id,effective_from,effective_until),
 CONSTRAINT fk_version_definition FOREIGN KEY (tenant_id,definition_id) REFERENCES policy_definition (tenant_id,definition_id)
) ENGINE=InnoDB;
CREATE TABLE policy_activation (
 tenant_id VARCHAR(128) NOT NULL, activation_id CHAR(36) NOT NULL, version_id CHAR(36) NOT NULL,
 effective_from DATETIME(6) NOT NULL, effective_until DATETIME(6), activated_by VARCHAR(255) NOT NULL,
 activated_at TIMESTAMP(6) NOT NULL, PRIMARY KEY (tenant_id,activation_id),
 UNIQUE KEY uq_policy_activation_version (tenant_id,version_id),
 KEY idx_policy_activation_effective (tenant_id,effective_from,effective_until),
 CONSTRAINT fk_activation_version FOREIGN KEY (tenant_id,version_id) REFERENCES policy_version (tenant_id,version_id)
) ENGINE=InnoDB;
CREATE TABLE policy_draft_revision (
 tenant_id VARCHAR(128) NOT NULL, draft_id CHAR(36) NOT NULL, revision BIGINT NOT NULL,
 content_json LONGTEXT NOT NULL, changed_by VARCHAR(255) NOT NULL, changed_at TIMESTAMP(6) NOT NULL,
 PRIMARY KEY (tenant_id,draft_id,revision),
 CONSTRAINT fk_revision_draft FOREIGN KEY (tenant_id,draft_id) REFERENCES policy_draft (tenant_id,draft_id)
) ENGINE=InnoDB;
CREATE TABLE evidence_metadata (
 tenant_id VARCHAR(128) NOT NULL, evidence_id CHAR(36) NOT NULL, storage_id CHAR(36) NOT NULL,
 classification VARCHAR(80) NOT NULL, content_type VARCHAR(80) NOT NULL, byte_size BIGINT NOT NULL,
 content_sha256 CHAR(64) NOT NULL, state VARCHAR(24) NOT NULL, uploaded_by VARCHAR(255) NOT NULL,
 uploaded_at TIMESTAMP(6) NOT NULL, replaces_id CHAR(36),
 PRIMARY KEY (tenant_id,evidence_id), UNIQUE KEY uq_evidence_storage (tenant_id,storage_id),
 KEY idx_evidence_state (tenant_id,state,uploaded_at),
 CONSTRAINT fk_evidence_replaces FOREIGN KEY (tenant_id,replaces_id) REFERENCES evidence_metadata (tenant_id,evidence_id)
) ENGINE=InnoDB;
CREATE TABLE evidence_content (
 tenant_id VARCHAR(128) NOT NULL, evidence_id CHAR(36) NOT NULL, content LONGBLOB NOT NULL,
 PRIMARY KEY (tenant_id,evidence_id),
 CONSTRAINT fk_evidence_content FOREIGN KEY (tenant_id,evidence_id) REFERENCES evidence_metadata (tenant_id,evidence_id)
) ENGINE=InnoDB;
CREATE TABLE evidence_reference (
 tenant_id VARCHAR(128) NOT NULL, reference_id CHAR(36) NOT NULL, evidence_id CHAR(36) NOT NULL,
 domain_code VARCHAR(40) NOT NULL, resource_id VARCHAR(128) NOT NULL, reference_kind VARCHAR(40) NOT NULL,
 attached_by VARCHAR(255) NOT NULL, attached_at TIMESTAMP(6) NOT NULL, detached_by VARCHAR(255), detached_at TIMESTAMP(6),
 PRIMARY KEY (tenant_id,reference_id),
 UNIQUE KEY uq_evidence_reference (tenant_id,evidence_id,domain_code,resource_id,reference_kind),
 KEY idx_evidence_resource (tenant_id,domain_code,resource_id),
 CONSTRAINT fk_reference_evidence FOREIGN KEY (tenant_id,evidence_id) REFERENCES evidence_metadata (tenant_id,evidence_id)
) ENGINE=InnoDB;
CREATE TABLE control_idempotency (
 tenant_id VARCHAR(128) NOT NULL, operation_code VARCHAR(80) NOT NULL, client_key VARCHAR(128) NOT NULL,
 request_sha256 CHAR(64) NOT NULL, result_id VARCHAR(128) NOT NULL, created_at TIMESTAMP(6) NOT NULL,
 PRIMARY KEY (tenant_id,operation_code,client_key)
) ENGINE=InnoDB;
CREATE TABLE correction_link (
 tenant_id VARCHAR(128) NOT NULL, correction_id CHAR(36) NOT NULL, domain_code VARCHAR(40) NOT NULL,
 original_action_id VARCHAR(128) NOT NULL, correcting_action_id VARCHAR(128) NOT NULL,
 action_kind VARCHAR(24) NOT NULL, actor_id VARCHAR(255) NOT NULL, approver_id VARCHAR(255) NOT NULL,
 reason_code VARCHAR(80) NOT NULL, occurred_at TIMESTAMP(6) NOT NULL, original_snapshot_ref VARCHAR(128) NOT NULL, policy_version_id CHAR(36),
 PRIMARY KEY (tenant_id,correction_id),
 UNIQUE KEY uq_correction_action (tenant_id,domain_code,correcting_action_id),
 KEY idx_correction_original (tenant_id,domain_code,original_action_id),
 CONSTRAINT fk_correction_policy FOREIGN KEY (tenant_id,policy_version_id) REFERENCES policy_version (tenant_id,version_id)
) ENGINE=InnoDB;
CREATE TABLE correction_reversal_guard (
 tenant_id VARCHAR(128) NOT NULL, domain_code VARCHAR(40) NOT NULL, original_action_id VARCHAR(128) NOT NULL,
 correction_id CHAR(36) NOT NULL,
 PRIMARY KEY (tenant_id,domain_code,original_action_id),
 CONSTRAINT fk_reversal_correction FOREIGN KEY (tenant_id,correction_id) REFERENCES correction_link (tenant_id,correction_id)
) ENGINE=InnoDB;
