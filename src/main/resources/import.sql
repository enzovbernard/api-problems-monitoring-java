INSERT INTO T_PM_FUNCIONARIO (nm_funcionario, email_funcionario, tel_funcionario, cargo_funcionario, senha) VALUES ('Carlos Silva', 'carlos@dc.com', '11999990001', 'Tecnico', '$2a$12$Cf7THKVNZLkfvOZTtzNBduxAiYN4UnYLOymVKf8Vug1Ny9tupahhW');
INSERT INTO T_PM_FUNCIONARIO (nm_funcionario, email_funcionario, tel_funcionario, cargo_funcionario, senha) VALUES ('Mariana Souza', 'mariana@dc.com', '11999990002', 'Analista', '$2a$12$Cf7THKVNZLkfvOZTtzNBduxAiYN4UnYLOymVKf8Vug1Ny9tupahhW');
INSERT INTO T_PM_FUNCIONARIO (nm_funcionario, email_funcionario, tel_funcionario, cargo_funcionario, senha) VALUES ('Pedro Lima', 'pedro@dc.com', '11999990003', 'Supervisor', '$2a$12$Cf7THKVNZLkfvOZTtzNBduxAiYN4UnYLOymVKf8Vug1Ny9tupahhW');

INSERT INTO T_PM_TIPO_ALERTA (tipo, nivel_alerta, descricao) VALUES ('Superaquecimento', 'ALTO', 'Temperatura acima do limite permitido');
INSERT INTO T_PM_TIPO_ALERTA (tipo, nivel_alerta, descricao) VALUES ('Umidade Alta', 'MEDIO', 'Umidade acima do ideal');
INSERT INTO T_PM_TIPO_ALERTA (tipo, nivel_alerta, descricao) VALUES ('Falha Sensor', 'CRITICO', 'Sensor sem resposta');

INSERT INTO T_PM_DATACENTER (setor, status_datacenter) VALUES ('Rack A1', 'A');
INSERT INTO T_PM_DATACENTER (setor, status_datacenter) VALUES ('Rack A2', 'I');
INSERT INTO T_PM_DATACENTER (setor, status_datacenter) VALUES ('Rack B1', 'A');

INSERT INTO T_PM_SENSOR (tipo_sensor, unidade_medida, atividade_sensor, fk_id_datacenter) VALUES ('Temperatura', 'Celsius', 'A', 1);
INSERT INTO T_PM_SENSOR (tipo_sensor, unidade_medida, atividade_sensor, fk_id_datacenter) VALUES ('Umidade', 'Percentual', 'I', 1);
INSERT INTO T_PM_SENSOR (tipo_sensor, unidade_medida, atividade_sensor, fk_id_datacenter) VALUES ('Fluxo de Ar', 'm3/min', 'A', 2);

INSERT INTO T_PM_ALERTA (dt_alerta, fk_id_tipo, fk_id_sensor) VALUES ('2026-05-01', 1, 1);
INSERT INTO T_PM_ALERTA (dt_alerta, fk_id_tipo, fk_id_sensor) VALUES ('2026-05-02', 2, 2);
INSERT INTO T_PM_ALERTA (dt_alerta, fk_id_tipo, fk_id_sensor) VALUES ('2026-05-03', 3, 3);

INSERT INTO T_PM_MANUTENCAO (dt_manutencao, tipo_manutencao, status_manutencao, fk_id_funcionario, fk_id_alerta) VALUES ('2026-05-16', 'Superaquecimento', 'PENDENTE', 1, 1);
INSERT INTO T_PM_MANUTENCAO (dt_manutencao, tipo_manutencao, status_manutencao, fk_id_funcionario, fk_id_alerta) VALUES ('2026-05-17', 'Umidade Alta', 'CONCLUIDO', 2, 2);
INSERT INTO T_PM_MANUTENCAO (dt_manutencao, tipo_manutencao, status_manutencao, fk_id_funcionario, fk_id_alerta) VALUES ('2026-05-18', 'Falha Sensor', 'EM ANDAMENTO', 3, 3);