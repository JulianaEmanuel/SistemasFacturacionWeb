INSERT INTO dbo.Persona (id_persona,cedula_persona,nombres_persona,apellidos_persona)
VALUES (14003,'0000014003','Cliente','Integración'), (14004,'0000014004','Proveedor','Integración');

INSERT INTO dbo.Proveedor (id_proveedor,id_persona_proveedor) VALUES (14001,14004);

INSERT INTO dbo.Producto (id_producto,id_proveedor,nombre_producto,precio_unitario,iva_producto)
VALUES (14001,14001,'Cuaderno H14',10,15), (14002,14001,'Libro H14',5,0);

INSERT INTO dbo.FormaPago (id_forma_pago,codigo,nombre,activa)
VALUES (14001,'EFECTIVO','Efectivo',true), (14002,'TRANSFERENCIA','Transferencia bancaria',true)
ON CONFLICT (codigo) DO NOTHING;

INSERT INTO dbo.Factura (id_factura,id_empleado,id_persona,fecha_factura,subtotal_factura,total_factura)
VALUES (14001,14001,14003,TIMESTAMP '2026-06-10 10:00:00',25,28),
       (14002,14002,14003,TIMESTAMP '2026-06-11 11:00:00',15,15);

INSERT INTO dbo.Detallefactura (id_detalle_factura,id_factura,id_producto,precio_unitario_detalle,
                               subtotal_detalle,total_detalle,iva_detalle,cantidad)
VALUES (14001,14001,14001,10,20,23,15,2), (14002,14001,14002,5,5,5,0,1),
       (14003,14002,14002,5,15,15,0,3);

INSERT INTO dbo.FacturaCliente (id_factura,identificacion,nombres,apellidos)
VALUES (14001,'0000014003','Cliente','Integración'), (14002,'0000014003','Cliente','Integración');

INSERT INTO dbo.FacturaPago (id_factura_pago,id_factura,id_forma_pago,nombre_forma_pago,importe,monto_recibido,cambio)
SELECT 14001,14001,id_forma_pago,nombre,28,28,0 FROM dbo.FormaPago WHERE codigo='EFECTIVO';

INSERT INTO dbo.FacturaPago (id_factura_pago,id_factura,id_forma_pago,nombre_forma_pago,importe,banco,referencia)
SELECT 14002,14002,id_forma_pago,nombre,15,'Banco ficticio','H14-14002' FROM dbo.FormaPago WHERE codigo='TRANSFERENCIA';
