
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Ejemplo Formulario JSP</title>
        <link rel="stylesheet" href="estilos/estilo.css">
    </head>
    <body>
        <h1> Formulario Registro Financiero </h1>  
        
        <form name="ingreso"  method = "">          
            <label for="fecha">  Fecha Realizacion </label>
            <input type="text" id="fecha" name="fecha" value=""> <br><br> 
            <label for="cantidad">  Cantidad Monetaria </label>
            <input type="text" id="cantidad" name="cantidad" value=""> <br><br>
            <label for="tipoRe">  Tipo Registro </label>
            <input type="text" id="tipoRe" name="tipoRe" value=""> <br><br> 
            <label for="categoria">  Categoria </label>
            <input type="text" id="categoria" name="categoria" value=""> <br><br> 
            <label for="responsable">  Responsable </label>
            <input type="text" id="responsable" name="responsable" value=""> <br><br> 
            <input type = "submit" value="Registrar">        
        </form>
       
<% 
    String mensaje = "¡ Hacer registro monetario !";
    
    if(request.getParameter("responsable") != null) {
        mensaje = "El Registro monetario se guardó exitosamente";
    }
%>
    <!-- Mostrar mensaje utilizando JSP-->
    <p> <%= mensaje %> </p>
    </body>
</html>
