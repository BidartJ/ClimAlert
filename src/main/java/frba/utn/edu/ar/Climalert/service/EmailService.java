package frba.utn.edu.ar.Climalert.service;

import frba.utn.edu.ar.Climalert.models.RegistroClimatico;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void enviarAlerta(RegistroClimatico clima) {
        SimpleMailMessage mensaje = new SimpleMailMessage();

        String[] destinatarios = {
                "admin@clima.com",
                "emergencias@clima.com",
                "meteorologia@clima.com"
        };

        mensaje.setTo(destinatarios);
        mensaje.setSubject("ALERTA CLIMATICA: Condiciones peligrosas detectadas");

        String cuerpoMensaje = String.format(
                "Se han detectado condiciones climáticas inusuales:\n\n" +
                        "- Temperatura: %s °C\n" +
                        "- Humedad: %s %%\n" +
                        "- Fecha y Hora: %s\n\n",
                clima.getTemperatura(),
                clima.getHumedad(),
                clima.getFechaConsulta()
        );

        mensaje.setText(cuerpoMensaje);

        try {
            mailSender.send(mensaje);
            System.out.println("Correos de alerta enviados");
        } catch (Exception e) {
            System.err.println("Error al enviar el correo de alerta: " + e.getMessage());
        }
    }
}