-- liquibase formatted sql
-- changeset modulenotifygrumappingmanager:update_db_modulenotifygrumappingmanager-2.0.3-2.1.0.sql
-- preconditions onFail:MARK_RAN onError:WARN
ALTER TABLE workflow_task_notify_gru_mapping_manager MODIFY COLUMN demandetype varchar(255) default '' NOT NULL;
