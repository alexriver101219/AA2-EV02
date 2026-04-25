<%@ page import="java.util.*,co.empresa.model.Documento" %>

<html>
<body class="container">
<h2>Lista</h2>

<a href="index.jsp">Nuevo</a>

<table border="1">
<tr><th>Nombre</th><th>Tipo</th><th>Acciones</th></tr>

<%
List<Documento> lista = (List<Documento>) request.getAttribute("documentos");

for (Documento d : lista) {
%>
<tr>
<td><%= d.getNombre() %></td>
<td><%= d.getTipo() %></td>
<td>
<a href="documento?accion=editar&id=<%=d.getId()%>">Editar</a>
<a href="documento?accion=eliminar&id=<%=d.getId()%>">Eliminar</a>
</td>
</tr>
<% } %>

</table>
</body>
</html>