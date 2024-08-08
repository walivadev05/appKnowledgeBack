SELECT 
ECJLOGTIEN [C�digo Tienda],PA_STR_RTL.DE_STR_RT [Nombre Tienda],(CONVERT(varchar,ECJLOGFECR,106))fecha_registro,ECJLOGIDES,ecjlogccon,
(case when ECJLOGIDES='INT_157' THEN SUBSTRING(ECJLOGcont, 
CHARINDEX('<tip_operacion>',ECJLOGcont)+15, 
CHARINDEX('</tip_operacion>',ECJLOGcont)-CHARINDEX('<tip_operacion>',ECJLOGcont)-15)
WHEN (ECJLOGIDES='INT_64' OR ECJLOGIDES='INT_62') THEN SUBSTRING(ECJLOGcont, 
CHARINDEX('<key_operacion>',ECJLOGcont)+15, 
CHARINDEX('</key_operacion>',ECJLOGcont)-CHARINDEX('<key_operacion>',ECJLOGcont)-15)
ELSE ''  END ) [Tipo operaci�n],
CONVERT( DECIMAL(10,2),
(case when ECJLOGIDES='INT_157' THEN SUBSTRING(ECJLOGcont, 
CHARINDEX('<importe>',ECJLOGcont)+9, 
CHARINDEX('</importe>',ECJLOGcont)-CHARINDEX('<importe>',ECJLOGcont)-9)
WHEN (ECJLOGIDES='INT_64' OR ECJLOGIDES='INT_62') THEN SUBSTRING(ECJLOGcont, 
CHARINDEX('<mon_importe>',ECJLOGcont)+13, 
CHARINDEX('</mon_importe>',ECJLOGcont)-CHARINDEX('<mon_importe>',ECJLOGcont)-13)
 ELSE '' END ),2) [Importe operaci�n],
 ( 
SELECT LO_EXTDST.NM_RPSTY_EXTRN  FROM LO_EXTDST WHERE LO_EXTDST.CD_RPSTY_EXTRN=ecjlogccon AND LO_EXTDST.CD_RPSTY_EXTRN<>'CUEXORPA'
)
 [Tipo remesa],
(CASE ECJLOGESTA WHEN 1 THEN 'Exitoso'
					WHEN 9 THEN 'Procesado SAP con error'
					ELSE CONVERT( CHAR(2),ECJLOGESTA)
END 
) [Estado de Operaci�n], ecjlogtrxs [Nro transaccion],gea_ecjlog.ecjlogcont trama
FROM gea_ecjlog
INNER JOIN PA_STR_RTL ON  gea_ecjlog.ECJLOGTIEN=PA_STR_RTL.CD_STR_RT
WHERE 
ECJLOGFECR BETWEEN DATETIMEFROMPARTS(YEAR(GETDATE()-1),6,1,0,0,0,0) AND DATETIMEFROMPARTS(YEAR(GETDATE()-1),7,15,23,59,59,0)
--AND 
--(
--	(ECJLOGIDES IN ('INT_62') AND ecjlogccon IN (173,174,295,296,353,355,356) )
--	OR 
--	(ECJLOGIDES IN ('INT_64') AND ecjlogccon IN (173,174,295,296) 
  
--	)
--) 

--AND ECJLOGESTA<>1;
 
AND ECJLOGTIEN IN ('E095')
--AND ECJLOGCCON in (363) 
order by [Nro transaccion];

--int 64 egreso
--int 62 liquidacion

--SELECT * FROM GEA_ECJLOG WHERE ECJLOGTIEN IN ('L060') AND ECJLOGFECR BETWEEN '2024-05-01' AND '2024-06-12' ORDER BY ECJLOGTRXS;