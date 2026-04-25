<%@ page import="co.empresa.model.Documento" %>

<%
Documento d = (Documento) request.getAttribute("doc");
%>

<html>
<body class="container">

<h2>Editar</h2>

<form action="documento" method="post">
<input type="hidden" name="id" value="<%=d.getId()%>">

<input name="nombre" value="<%=d.getNombre()%>"><br>
<input name="tipo" value="<%=d.getTipo()%>"><br>

<button>Actualizar</button>
</form>

</body>
</html>