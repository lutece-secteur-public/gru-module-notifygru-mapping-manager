-- liquibase formatted sql
-- changeset modulenotifygrumappingmanager:update_db_modulenotifygrumappingmanager-3.0.1-3.1.0.sql
-- preconditions onFail:MARK_RAN onError:WARN
ALTER TABLE workflow_task_notify_gru_mapping_manager MODIFY COLUMN demandetype varchar(255) default '' NOT NULL;
