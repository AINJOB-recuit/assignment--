INSERT INTO employee (name, position) VALUES ('김기안', '사원');
INSERT INTO employee (name, position) VALUES ('이팀장', '팀장');
INSERT INTO employee (name, position) VALUES ('박부서장', '부서장');
INSERT INTO employee (name, position) VALUES ('최대표', '대표');

INSERT INTO approval_document (title, drafter_id, status, current_step) VALUES ('연차 사용 신청', 1, 0, 1);

INSERT INTO approval_line (document_id, step_order, approver_id, status) VALUES (1, 1, 2, 0);
INSERT INTO approval_line (document_id, step_order, approver_id, status) VALUES (1, 2, 3, 0);
INSERT INTO approval_line (document_id, step_order, approver_id, status) VALUES (1, 3, 4, 0);
