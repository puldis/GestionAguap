
package co.edu.udc.gestionaguap.domain.model;


import co.edu.udec.gestionaguap.domain.valueobjects.ClienteId;
import co.edu.udec.gestionaguap.domain.model.Cliente;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;



/**
 *
 * @author carlo
 */
public class ClienteTest {
    var cliente = new Cliente(
                new ClienteId("C1"),
                "carlos molano ",
                "3126294535",
                "1235962335",
                "cmolano@gmail.com",
                "callenuevaelespinal ",
                TipoCliente.RESIDENCIAL,
                "M700"
    );
    asserThat(cliente.getNombre()).isEqualTo("carlos molano ");
    }
void debeFallarSiNombreEsVacio() {
        assertThatThrownBy(() -> new Cliente(
                new ClienteId("C2"),
                "",
                "987654321",
                "3109876543",
                "nancim.v@gmail.com",
                "Clle65",
                TipoCliente.COMERCIAL,
                "M123"


 )).isInstanceOf(ClienteException.class)
          .hasMessageContaining("debe de haber un nombre ");
    }

    
    void debeFallarSiNumeroDeMedidorEsVacio() {
        assertThatThrownBy(() -> new Cliente(
                new ClienteId("C3"),
                "Empresa ivercomerdecaribe",
                "3103693693",
                "3213568963",
                "comercio@mail.com",
                "Zona Industrial",
                TipoCliente.INDUSTRIAL,
                ""
        )).isInstanceOf(ClienteException.class)
          .hasMessageContaining("El digito de medidor es obligatorio");
    }

