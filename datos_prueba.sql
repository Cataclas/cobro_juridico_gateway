-- =====================================================
-- SCRIPT DE DATOS DE PRUEBA - SISTEMA ABOGADOS EXTERNOS
-- =====================================================
-- Comentario agregado para verificar cambios en el archivo
-- Este script contiene datos de prueba para el sistema de gestión de casos legales
-- Cambio de prueba para verificar que VSCode muestre los diffs correctamente

-- Insertar usuarios adicionales
INSERT INTO usuarios (id_usuario, nombres, apellidos, correo_electronico, hash_contrasenia, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440031', 'María', 'González', 'maria.gonzalez@abogados.com', '$2a$10$hash1', SYSDATE, 'SYSTEM', 'S');

INSERT INTO usuarios (id_usuario, nombres, apellidos, correo_electronico, hash_contrasenia, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440032', 'Carlos', 'Rodríguez', 'carlos.rodriguez@abogados.com', '$2a$10$hash2', SYSDATE, 'SYSTEM', 'S');

-- Insertar abogados externos
INSERT INTO abogados_externos (id_abogado_externo, tipo_identificacion, num_identificacion, id_usuario, genero, num_tarjeta_profesional, telefono, direccion, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440030', 'CC', '12345678', '550e8400-e29b-41d4-a716-446655440031', 'F', 'TP123456', '3001234567', 'Calle 123 #45-67', SYSDATE, 'SYSTEM', 'S');

INSERT INTO abogados_externos (id_abogado_externo, tipo_identificacion, num_identificacion, id_usuario, genero, num_tarjeta_profesional, telefono, direccion, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440033', 'CC', '87654321', '550e8400-e29b-41d4-a716-446655440032', 'M', 'TP654321', '3009876543', 'Carrera 45 #12-34', SYSDATE, 'SYSTEM', 'S');

-- Insertar contrapartes adicionales
INSERT INTO contrapartes (id_contraparte, tipo_identificacion, num_identificacion, razon_social, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440011', 'NIT', '800123456-2', 'CONSTRUCTORA ABC S.A.S.', SYSDATE, 'SYSTEM', 'S');

INSERT INTO contrapartes (id_contraparte, tipo_identificacion, num_identificacion, nombre_completo, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440012', 'CC', '98765432', 'Juan Carlos Pérez López', SYSDATE, 'SYSTEM', 'S');

INSERT INTO contrapartes (id_contraparte, tipo_identificacion, num_identificacion, razon_social, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440013', 'NIT', '900987654-3', 'COMERCIALIZADORA XYZ LTDA', SYSDATE, 'SYSTEM', 'S');

-- Insertar avalistas
INSERT INTO avalistas (id_avalista, tipo_identificacion, num_identificacion, nombre_completo, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440020', 'CC', '11223344', 'Ana María Rodríguez Silva', SYSDATE, 'SYSTEM', 'S');

INSERT INTO avalistas (id_avalista, tipo_identificacion, num_identificacion, razon_social, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440021', 'NIT', '700111222-1', 'FIDUCIARIA GARANTÍAS S.A.', SYSDATE, 'SYSTEM', 'S');

INSERT INTO avalistas (id_avalista, tipo_identificacion, num_identificacion, nombre_completo, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440022', 'CC', '55667788', 'Pedro Antonio Martínez Gómez', SYSDATE, 'SYSTEM', 'S');

-- Insertar contratos
INSERT INTO contratos (id_contrato, clase_contrato, num_contrato, descripcion, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440040', 'CREDITO_HIPOTECARIO', 'CH-2024-001', 'Crédito hipotecario para vivienda', SYSDATE, 'SYSTEM', 'S');

INSERT INTO contratos (id_contrato, clase_contrato, num_contrato, descripcion, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440041', 'CREDITO_COMERCIAL', 'CC-2024-002', 'Crédito comercial para capital de trabajo', SYSDATE, 'SYSTEM', 'S');

INSERT INTO contratos (id_contrato, clase_contrato, num_contrato, descripcion, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440042', 'LEASING_VEHICULAR', 'LV-2024-003', 'Leasing para vehículo comercial', SYSDATE, 'SYSTEM', 'S');

INSERT INTO contratos (id_contrato, clase_contrato, num_contrato, descripcion, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440043', 'CREDITO_LIBRE_INVERSION', 'CLI-2024-004', 'Crédito de libre inversión', SYSDATE, 'SYSTEM', 'S');

-- Insertar FNG
INSERT INTO FNG (id_FNG, estado_FNG, fec_vencimiento, porcentaje_garantia, valor_garantia, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440050', 'VIGENTE', DATE '2025-12-31', 70.00, 50000000, SYSDATE, 'SYSTEM', 'S');

INSERT INTO FNG (id_FNG, estado_FNG, fec_vencimiento, porcentaje_garantia, valor_garantia, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440051', 'VIGENTE', DATE '2026-06-30', 80.00, 75000000, SYSDATE, 'SYSTEM', 'S');

-- Insertar casos adicionales con relaciones
INSERT INTO casos (id_caso, id_tipo_proceso, grupo, jurisdiccion, accion, id_contraparte, descripcion_activo, id_FNG, id_abogado_externo, fec_radicacion_interna, fec_envio_abogado_externo, estado, val_pretensiones, val_provision, val_contingencia, castigado, calificacion_riesgo, indice, id_ciudad, observaciones, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440060', '550e8400-e29b-41d4-a716-446655440001', 'GRUPO_B', 'MEDELLIN', 'COBRO_EJECUTIVO', '550e8400-e29b-41d4-a716-446655440011', 'Crédito comercial construcción', '550e8400-e29b-41d4-a716-446655440050', '550e8400-e29b-41d4-a716-446655440030', DATE '2025-09-05', DATE '2025-09-06', 'EN_PROCESO', 250000000, 125000000, 62500000, 'N', 'ALTO', 2, '05', 'Caso con garantía FNG', SYSDATE, 'SYSTEM', 'S');

INSERT INTO casos (id_caso, id_tipo_proceso, grupo, jurisdiccion, accion, id_contraparte, descripcion_activo, id_FNG, id_abogado_externo, fec_radicacion_interna, fec_envio_abogado_externo, estado, val_pretensiones, val_provision, val_contingencia, castigado, calificacion_riesgo, indice, id_ciudad, observaciones, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440061', '550e8400-e29b-41d4-a716-446655440001', 'GRUPO_A', 'CALI', 'COBRO_ORDINARIO', '550e8400-e29b-41d4-a716-446655440012', 'Crédito personal', NULL, '550e8400-e29b-41d4-a716-446655440033', DATE '2025-09-07', DATE '2025-09-08', 'NUEVO', 50000000, 25000000, 12500000, 'N', 'BAJO', 3, '76', 'Caso persona natural', SYSDATE, 'SYSTEM', 'S');

INSERT INTO casos (id_caso, id_tipo_proceso, grupo, jurisdiccion, accion, id_contraparte, descripcion_activo, id_FNG, id_abogado_externo, fec_radicacion_interna, fec_envio_abogado_externo, estado, val_pretensiones, val_provision, val_contingencia, castigado, calificacion_riesgo, indice, id_ciudad, observaciones, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440062', '550e8400-e29b-41d4-a716-446655440001', 'GRUPO_C', 'BARRANQUILLA', 'COBRO_EJECUTIVO', '550e8400-e29b-41d4-a716-446655440013', 'Leasing vehículos', '550e8400-e29b-41d4-a716-446655440051', '550e8400-e29b-41d4-a716-446655440030', DATE '2025-09-09', DATE '2025-09-10', 'EN_PROCESO', 180000000, 90000000, 45000000, 'N', 'MEDIO', 4, '08', 'Caso leasing con FNG', SYSDATE, 'SYSTEM', 'S');

-- Insertar relaciones avalistas-caso
INSERT INTO avalistas_caso (id_avalistas_caso, id_avalista, id_caso, porcentaje_aval, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440070', '550e8400-e29b-41d4-a716-446655440020', '550e8400-e29b-41d4-a716-446655440060', 60.00, SYSDATE, 'SYSTEM', 'S');

INSERT INTO avalistas_caso (id_avalistas_caso, id_avalista, id_caso, porcentaje_aval, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440071', '550e8400-e29b-41d4-a716-446655440021', '550e8400-e29b-41d4-a716-446655440060', 40.00, SYSDATE, 'SYSTEM', 'S');

INSERT INTO avalistas_caso (id_avalistas_caso, id_avalista, id_caso, porcentaje_aval, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440072', '550e8400-e29b-41d4-a716-446655440022', '550e8400-e29b-41d4-a716-446655440061', 100.00, SYSDATE, 'SYSTEM', 'S');

INSERT INTO avalistas_caso (id_avalistas_caso, id_avalista, id_caso, porcentaje_aval, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440073', '550e8400-e29b-41d4-a716-446655440020', '550e8400-e29b-41d4-a716-446655440062', 50.00, SYSDATE, 'SYSTEM', 'S');

INSERT INTO avalistas_caso (id_avalistas_caso, id_avalista, id_caso, porcentaje_aval, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440074', '550e8400-e29b-41d4-a716-446655440021', '550e8400-e29b-41d4-a716-446655440062', 50.00, SYSDATE, 'SYSTEM', 'S');

-- Insertar relaciones contratos-caso
INSERT INTO contratos_caso (id_contrato_caso, id_contrato, id_caso, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440080', '550e8400-e29b-41d4-a716-446655440040', '550e8400-e29b-41d4-a716-446655440060', SYSDATE, 'SYSTEM', 'S');

INSERT INTO contratos_caso (id_contrato_caso, id_contrato, id_caso, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440081', '550e8400-e29b-41d4-a716-446655440041', '550e8400-e29b-41d4-a716-446655440060', SYSDATE, 'SYSTEM', 'S');

INSERT INTO contratos_caso (id_contrato_caso, id_contrato, id_caso, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440082', '550e8400-e29b-41d4-a716-446655440043', '550e8400-e29b-41d4-a716-446655440061', SYSDATE, 'SYSTEM', 'S');

INSERT INTO contratos_caso (id_contrato_caso, id_contrato, id_caso, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440083', '550e8400-e29b-41d4-a716-446655440042', '550e8400-e29b-41d4-a716-446655440062', SYSDATE, 'SYSTEM', 'S');

INSERT INTO contratos_caso (id_contrato_caso, id_contrato, id_caso, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440084', '550e8400-e29b-41d4-a716-446655440041', '550e8400-e29b-41d4-a716-446655440062', SYSDATE, 'SYSTEM', 'S');

-- Agregar avalistas y contratos a los casos existentes
INSERT INTO avalistas_caso (id_avalistas_caso, id_avalista, id_caso, porcentaje_aval, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440075', '550e8400-e29b-41d4-a716-446655440020', '9c6277a4-605c-4200-9ed1-22b452186a27', 75.00, SYSDATE, 'SYSTEM', 'S');

INSERT INTO avalistas_caso (id_avalistas_caso, id_avalista, id_caso, porcentaje_aval, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440076', '550e8400-e29b-41d4-a716-446655440021', '83c87353-e0d7-4f80-aff3-4d0b8e7c6722', 80.00, SYSDATE, 'SYSTEM', 'S');

INSERT INTO contratos_caso (id_contrato_caso, id_contrato, id_caso, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440085', '550e8400-e29b-41d4-a716-446655440040', '9c6277a4-605c-4200-9ed1-22b452186a27', SYSDATE, 'SYSTEM', 'S');

INSERT INTO contratos_caso (id_contrato_caso, id_contrato, id_caso, fec_creacion, usuario_creacion, activo)
VALUES ('550e8400-e29b-41d4-a716-446655440086', '550e8400-e29b-41d4-a716-446655440041', '83c87353-e0d7-4f80-aff3-4d0b8e7c6722', SYSDATE, 'SYSTEM', 'S');

COMMIT;