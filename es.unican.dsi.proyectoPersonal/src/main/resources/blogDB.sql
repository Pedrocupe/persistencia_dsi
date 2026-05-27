use ProyectoPersonal
go

-- Insertar datos maestros en las tablas catálogo (Ejecutar en SQL Server)
INSERT INTO "Schema"."CATEGORIA" (ID_CATEGORIA, NOMBRE) VALUES 
('cat_001', 'Mobiliario Urb.'),
('cat_002', 'Limpieza'),
('cat_003', 'Alumbrado');

INSERT INTO "Schema"."CLASIFICACION" (ID_CLASIFICACION, TIPO_CLASIFIACION) VALUES 
('clas_001', 'Leve'),
('clas_002', 'Moderada'),
('clas_003', 'Grave');

-- Insertamos un ciudadano de prueba con una incidencia para que el App.java tenga datos que leer
INSERT INTO "Schema"."CIUDADANO" (ID_CIUDADANO, NOMBRE, APELLIDO1, DNI_CIUDADANO, TELEFÓNO, EMAIL, CONTRASEÑA) 
VALUES ('ciu000000000001', 'Marta', 'Gonzalez', '98765432X', '655555555', 'marta@test.com', 'clave123');

INSERT INTO "Schema"."INCIDENCIA" (ID_INCIDENCIA, FECHA_HORA, DESCRIPCION, ID_CIUDADANO, ID_CATEGORIA, ID_CLASIFICACION, LONGITUD, LATITUD, DIRECCION_MANUAL) 
VALUES ('inc_001', GETDATE(), 'Hay un bache enorme en la acera', 'ciu000000000001', 'cat_001', 'clas_002', 43.349, -4.048, 'Calle Mayor 12');