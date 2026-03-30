package SistemaUniversidad;

import java.sql.*;


public class Conexion_BD {
    
    // Variables para conexión y ejecución de consultas
    private Connection conn;
    private Statement st;
    private ResultSet rs;

    // Datos de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/universidad";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    /**
     * Constructor que establece la conexión con la base de datos.
     */
    public Conexion_BD() {
        try {
            // Cargar el driver JDBC de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer la conexión
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa con la BD 'universidad'.");

        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver JDBC.");
        } catch (SQLException e) {
            System.err.println("Error al conectar con la BD: " + e.getMessage());
        }
    }
    
    /*IMPLEMENTAREMOS EL METODO NECESARIO PARA MOSTRAR LAS ESCUELAS PROFESIONALES*/
    public ResultSet listarEscuelasProfecionales () throws SQLException{
        String sql="SELECT * FROM view_escuelas_profecionales";
        st =conn.createStatement(); // Creamos el statements
        rs=st.executeQuery(sql); // Ejecutamos la consulta
        return rs; // Devolvemos los resultados
    }
    
    public ResultSet listarCursos () throws SQLException{
        String sql="SELECT * FROM view_Cursos";
        st =conn.createStatement(); // Creamos el statements
        rs=st.executeQuery(sql); // Ejecutamos la consulta
        return rs; // Devolvemos los resultados
    }
    
    public ResultSet listarUsuarios () throws SQLException{
        String sql="SELECT * FROM view_Usuarios";
        st =conn.createStatement(); // Creamos el statements
        rs=st.executeQuery(sql); // Ejecutamos la consulta
        return rs; // Devolvemos los resultados
    }
    
    
    
    
    
    
     /**
     * Método: cierra todos los objetos abiertos (buena práctica)
     */
    public void cerrarConexion() {
        try {
            if (rs != null) {
                rs.close();   // Cierra resultados
            }
            if (st != null) {
                st.close();   // Cierra sentencia
            }
            if (conn != null) {
                conn.close(); // Cierra conexión
            }
            System.out.println("Conexión cerrada correctamente.");
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión.");
        }
    }

    
    
    /**
     * Método opcional: permite obtener el objeto Connection si se requiere
     *
     * @return conexión actual
     */
    public Connection getConexion() {
        return conn;
    }
    
}
