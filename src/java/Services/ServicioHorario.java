/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/WebService.java to edit this template
 */
package Services;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.Locale;
import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonObjectBuilder;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

/**
 *
 * @author adria
 */
@WebService(serviceName = "ServicioHorario")
public class ServicioHorario {

    @WebMethod(operationName = "hello")
    public String hello(@WebParam(name = "name") String txt) {
        Date currentDate = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        SimpleDateFormat dayFormat = new SimpleDateFormat("EEEE", new Locale("es", "ES"));
        TimeZone timeZone = TimeZone.getTimeZone("America/Regina");
        dateFormat.setTimeZone(timeZone);
        dayFormat.setTimeZone(timeZone);
        
        JsonObjectBuilder builder = Json.createObjectBuilder();
        builder.add("greeting", "Hello " + txt);
        builder.add("currentDate", dateFormat.format(currentDate));
        builder.add("dayOfWeek", dayFormat.format(currentDate));
        builder.add("timeZone", timeZone.getID());
        
        return builder.build().toString();
    }

    @WebMethod(operationName = "getFecha")
    public String getFecha() {
        // En este espacio vamos a definir el método creado
        // Vamos a tener que importar la librería Date de java.util.Date
        Date date = new Date();
        return date.toString();
    }

    @WebMethod(operationName = "getEmpleadoInfo")
    public String getEmpleadoInfo(@WebParam(name = "codigo") String codigo) {
        JsonObjectBuilder builder = Json.createObjectBuilder();
        builder.add("nombre", codigo);
        builder.add("codigo", codigo);
        builder.add("area", "Desarrollo de Software");
        builder.add("sueldo", 1500.0);
        return builder.build().toString();
    }

    @WebMethod(operationName = "esBisiesto")
    public String esBisiesto(@WebParam(name = "anio") int anio) {
        boolean esBisiesto = (anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0));
        JsonObjectBuilder builder = Json.createObjectBuilder();
        builder.add("anio", anio);
        builder.add("esBisiesto", esBisiesto);
        return builder.build().toString();
    }

    @WebMethod(operationName = "calculoPago")
    public String calculoPago(@WebParam(name = "sueldo") double sueldo) {
        double isss = sueldo * 0.03;
        double afp = sueldo * 0.07;
        double totalDescuentos = isss + afp;
        double totalPagar = sueldo - totalDescuentos;
        
        JsonObjectBuilder builder = Json.createObjectBuilder();
        builder.add("sueldo", sueldo);
        builder.add("isss", isss);
        builder.add("afp", afp);
        builder.add("totalDescuentos", totalDescuentos);
        builder.add("totalPagar", totalPagar);
        return builder.build().toString();
    }
}
