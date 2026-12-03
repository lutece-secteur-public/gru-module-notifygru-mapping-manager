-- liquibase formatted sql
-- changeset modulenotifygrumappingmanager:update_db_modulenotifygrumappingmanager-3.0.1-3.1.0.sql dbms:mariadb,mysql
-- preconditions onFail:MARK_RAN onError:WARN
ALTER TABLE workflow_task_notify_gru_mapping_manager MODIFY COLUMN demandetype varchar(255) default '' NOT NULL;

-- changeset modulenotifygrumappingmanager:update_db_modulenotifygrumappingmanager-3.0.1-3.1.0-postgresql.sql dbms:postgresql
-- preconditions onFail:MARK_RAN onError:WARN
-- precondition-sql-check expectedResult:1 SELECT COUNT(1) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=current_schema() AND TABLE_NAME='workflow_task_notify_gru_mapping_manager' AND COLUMN_NAME='demandetype' AND DATA_TYPE<>'character varying';
ALTER TABLE workflow_task_notify_gru_mapping_manager ALTER COLUMN demandetype DROP DEFAULT;
ALTER TABLE workflow_task_notify_gru_mapping_manager ALTER COLUMN demandetype TYPE varchar(255);
ALTER TABLE workflow_task_notify_gru_mapping_manager ALTER COLUMN demandetype SET DEFAULT '';
ALTER TABLE workflow_task_notify_gru_mapping_manager ALTER COLUMN demandetype SET NOT NULL;

-- changeset modulenotifygrumappingmanager:update_db_modulenotifygrumappingmanager-3.0.1-3.1.0-hsqldb.sql dbms:hsqldb
-- preconditions onFail:MARK_RAN onError:WARN
-- precondition-sql-check expectedResult:1 SELECT COUNT(1) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=CURRENT_SCHEMA AND TABLE_NAME='WORKFLOW_TASK_NOTIFY_GRU_MAPPING_MANAGER' AND COLUMN_NAME='DEMANDETYPE' AND DATA_TYPE<>'CHARACTER VARYING';
ALTER TABLE workflow_task_notify_gru_mapping_manager ALTER COLUMN demandetype DROP DEFAULT;
ALTER TABLE workflow_task_notify_gru_mapping_manager ALTER COLUMN demandetype SET DATA TYPE varchar(255);
ALTER TABLE workflow_task_notify_gru_mapping_manager ALTER COLUMN demandetype SET DEFAULT '';
ALTER TABLE workflow_task_notify_gru_mapping_manager ALTER COLUMN demandetype SET NOT NULL;
