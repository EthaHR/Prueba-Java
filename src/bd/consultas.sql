
CREATE OR REPLACE VIEW view_escuelas_profecionales AS
SELECT 
    e.CodigoEscuela AS Codigo_Escuela,
    e.NombreEscuela AS Nombre_Escuela,
    f.NombreFacultad AS Nombre_Facultad
FROM EscuelaProfesional AS e
INNER JOIN Facultad AS f ON e.CodigoFacultad = f.CodigoFacultad
WHERE e.EstadoEscuelaProfesional = 1 
  AND f.EstadoFacultad = 1
ORDER BY e.CodigoEscuela;

/*Cursos*/
CREATE OR REPLACE VIEW view_cursos AS
SELECT 
    c.CodigoCurso AS ID, 
    c.NombreCurso AS Curso, 
    e.NombreEscuela AS Escuela
FROM Curso c
INNER JOIN EscuelaProfesional e ON c.CodigoEscuela = e.CodigoEscuela
ORDER BY c.CodigoCurso ASC;

/*Usuario*/
CREATE OR REPLACE VIEW view_Usuarios AS
SELECT 
    u.IdUsuario AS ID,
    u.Codigo AS Login,
    u.Password AS Clave,
    c.NombreCargo AS Cargo
FROM 
    Usuario u
INNER JOIN 
    Cargo c ON u.CodigoCargo = c.CodigoCargo
ORDER BY 
    u.IdUsuario ASC;
