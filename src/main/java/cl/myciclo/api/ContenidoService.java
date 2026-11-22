package cl.myciclo.api;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Contenido educativo en memoria (basado en la guía oficial de EVA).
 * No guarda ningún dato de las usuarias: la bitácora vive solo en el teléfono.
 */
@Service
public class ContenidoService {

    private final List<Guia> guias = List.of(
        new Guia(1,
            "¿Qué es EVA? (desde el servidor)\"",
            "Test de ovulación en saliva, reutilizable, con microscopio 50x.",
            "EVA es un test de ovulación en saliva reutilizable. Integra un microscopio de aumento 50x "
                + "para observar los patrones que se forman al secarse una muestra de saliva. Su propósito "
                + "es entregar una señal visual que ayude a reconocer el inicio de la ventana fértil. "
                + "Es un dispositivo de autoconocimiento y educación: no es una evaluación clínica, "
                + "un tratamiento ni un método anticonceptivo.",
            "Dispositivo"),
        new Guia(2,
            "El ciclo menstrual y el estrógeno",
            "Qué cambia a lo largo del mes y por qué el estrógeno es la señal clave.",
            "El ciclo menstrual es una secuencia coordinada por hormonas. Se cuenta desde el primer día de "
                + "sangrado hasta el día anterior al siguiente sangrado. No todas las mujeres tienen ciclos de "
                + "28 días: la duración y el momento de la ovulación pueden variar.\n\n"
                + "Durante la fase folicular, varios folículos se desarrollan en el ovario y uno se vuelve "
                + "dominante, produciendo cantidades crecientes de estrógeno (principalmente estradiol). "
                + "Cuando el estrógeno se mantiene elevado, el cerebro desencadena el aumento de la hormona "
                + "luteinizante (LH), que conduce a la ovulación. Después de ovular predomina la progesterona.\n\n"
                + "EVA no mide hormonas directamente: observa los efectos que el estrógeno tiene en la saliva.",
            "Ciclo"),
        new Guia(3,
            "Saliva y patrones de cristalización",
            "Cómo el estrógeno modifica la saliva y forma patrones al secarse.",
            "Antes de la ovulación los estrógenos aumentan. Ese cambio puede modificar la concentración de "
                + "sales de los fluidos corporales femeninos, incluida la saliva. Cuando una muestra se seca, "
                + "pueden aparecer patrones de cristalización que se observan con aumento.\n\n"
                + "• Sin helechos visibles: puntos, burbujas o estructuras desorganizadas.\n"
                + "• Patrón de helechos: aparecen estructuras ramificadas similares a hojas de helecho.\n"
                + "• Patrón de helechos marcado: estructuras densas y bien definidas.\n\n"
                + "Los patrones no son idénticos entre sí: varían en densidad y forma. La lectura se hace "
                + "observando la presencia de estructuras similares a helechos.",
            "Biomarcador"),
        new Guia(4,
            "Uso de EVA en cuatro pasos",
            "Tomar, secar, observar y registrar.",
            "1. Tomar: deposita una pequeña muestra de saliva, tomada desde una lengua limpia, en el portaobjeto.\n"
                + "2. Secar: espera a que la muestra se seque por completo (aproximadamente una hora).\n"
                + "3. Observar: enciende EVA y mira el patrón con el aumento 50x.\n"
                + "4. Registrar: anota el resultado en la bitácora y relaciónalo con el seguimiento de tu ciclo.",
            "Dispositivo"),
        new Guia(5,
            "La ventana fértil de 8 días",
            "El seguimiento comienza con el primer helecho y dura ocho días.",
            "La fertilidad no ocurre solo el día de la ovulación. En EVA, el seguimiento de la ventana fértil "
                + "comienza cuando aparece el primer patrón de helechos y se mantiene durante los ocho días "
                + "siguientes.\n\n"
                + "Un patrón de helechos indica un cambio compatible con la cercanía de la ventana fértil; no "
                + "predice con exactitud un día único de ovulación, pero da el tiempo suficiente para poder "
                + "gestionar la fertilidad. EVA identifica el inicio de la ventana fértil, pero no confirma "
                + "por sí sola que la ovulación ya ocurrió.",
            "Ciclo"),
        new Guia(6,
            "Cuidado del dispositivo",
            "Limpieza, batería y recomendaciones de mantención.",
            "El lente y el portaobjeto son de vidrio: límpialos con un paño, no con agua. EVA es reutilizable "
                + "y funciona con batería de litio, con carga por USB C.",
            "Dispositivo"),
        new Guia(7,
            "Alcances y límites de EVA",
            "Qué puede y qué no puede hacer el dispositivo.",
            "EVA es una herramienta de autoconocimiento y educación. No es un método anticonceptivo, no "
                + "constituye una evaluación clínica ni un tratamiento, y no reemplaza la consulta con un "
                + "profesional de la salud ante dudas sobre tu salud o fertilidad.",
            "Importante")
    );

    private final List<Faq> faqs = List.of(
        new Faq(1, "¿EVA mide mis hormonas?",
            "No. EVA no mide hormonas directamente; permite observar los efectos que el estrógeno tiene en la saliva."),
        new Faq(2, "¿EVA sirve como método anticonceptivo?",
            "No. EVA es una herramienta de autoconocimiento y educación, y no es un método anticonceptivo."),
        new Faq(3, "¿Cuánto debo esperar para observar la muestra?",
            "La muestra se deja secar por completo, aproximadamente una hora, antes de mirarla con el microscopio."),
        new Faq(4, "¿Qué muestra debo usar?",
            "Saliva tomada desde una lengua limpia, depositada en el portaobjeto de vidrio."),
        new Faq(5, "¿Cuánto dura la ventana fértil que registra EVA?",
            "El seguimiento comienza con el primer patrón de helechos y se mantiene durante los ocho días siguientes."),
        new Faq(6, "¿Un patrón de helechos significa que ya ovulé?",
            "No necesariamente. Indica un cambio compatible con la cercanía de la ventana fértil, pero no confirma "
                + "por sí solo que la ovulación ya ocurrió ni predice un día exacto."),
        new Faq(7, "¿Todos los ciclos duran 28 días?",
            "No. La duración del ciclo y el momento de la ovulación pueden variar entre personas y entre ciclos."),
        new Faq(8, "¿Cómo limpio el dispositivo?",
            "Con un paño. El lente y el portaobjeto son de vidrio y no se limpian con agua.")
    );

    public List<Guia> listarGuias() {
        return guias;
    }

    public Optional<Guia> buscarGuia(int id) {
        return guias.stream().filter(g -> g.id() == id).findFirst();
    }

    public List<Faq> listarFaqs() {
        return faqs;
    }
}
