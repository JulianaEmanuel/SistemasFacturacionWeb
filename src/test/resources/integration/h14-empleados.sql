INSERT INTO dbo.TipoUsuario (id_tipo_usuario,tipo_usuario,descripcion)
VALUES (14001,'EMPLEADO_H14','Tipo ficticio de integración');

INSERT INTO dbo.Persona (id_persona,cedula_persona,nombres_persona,apellidos_persona)
VALUES (14001,'0000014001','Elena','Integración'), (14002,'0000014002','Mario','Integración');

INSERT INTO dbo.Usuario (id_usuario,id_tipo_usuario,nombre_usuario,contrasenia,activo)
VALUES (14001,14001,'elena-h14',decode('00','hex'),true), (14002,14001,'mario-h14',decode('00','hex'),true);

INSERT INTO dbo.Empleado (id_empleado,id_usuario,id_persona_empleado)
VALUES (14001,14001,14001), (14002,14002,14002);
