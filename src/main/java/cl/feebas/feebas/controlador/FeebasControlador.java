package cl.feebas.feebas.controlador;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FeebasControlador {
    @GetMapping ("/hola")
    public  String Feebas() {
        return "¡HOLANDA NDEAH!";
    }
}
