package com.josemanuelriu.pedidos.pedido;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;
import com.josemanuelriu.pedidos.cliente.Cliente;
import com.josemanuelriu.pedidos.seguridad.SecurityConfig;


@WebMvcTest(controllers = PedidoController.class, properties = "JWT_SECRET=clave-de-prueba-de-32-caracteres-o-mas")
@Import(SecurityConfig.class)
@WithMockUser(roles = "EMPLEADO")
public class PedidoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PedidoService pedidoService;

    @Test
    void devuelve404SiElPedidoNoExiste() throws Exception {
        when(pedidoService.ver(99L))
                .thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el pedido 99"));

        mockMvc.perform(get("/pedidos/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void devuelve400SiNoTieneLineas() throws Exception {
        String json = """
                {
                    "clienteId": 1,
                    "lineas": []
                }
                """;
        mockMvc.perform(post("/pedidos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    void devuelve201AlCrearUnPedido() throws Exception {
        Cliente cliente = new Cliente(1L, "Ana", "ana@example.com", "600000001");
        when(pedidoService.crear(any())).thenReturn(new Pedido(cliente));
        mockMvc.perform(post("/pedidos")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"clienteId\":1,\"lineas\":[{\"productoId\":1,\"cantidad\":5}]}"))
                .andExpect(status().isCreated());
    }

    @Test
    @WithAnonymousUser
    void devuelve401SinUsuario() throws Exception {
        mockMvc.perform(get("/pedidos"))
                .andExpect(status().isUnauthorized());
    }
}
