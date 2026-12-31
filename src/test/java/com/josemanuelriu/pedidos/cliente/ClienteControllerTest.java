package com.josemanuelriu.pedidos.cliente;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.josemanuelriu.pedidos.seguridad.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = ClienteController.class, properties = "JWT_SECRET=clave-de-prueba-de-32-caracteres-o-mas")
@Import(SecurityConfig.class)
class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClienteService clienteService;

    @Test
    @WithMockUser(roles = "EMPLEADO")
    void unEmpleadoNoPuedeBorrarClientes() throws Exception {
        mockMvc.perform(delete("/clientes/1"))
                .andExpect(status().isForbidden());

        verify(clienteService, never()).borrar(any());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void unAdminPuedeBorrarClientes() throws Exception {
        mockMvc.perform(delete("/clientes/1"))
                .andExpect(status().isNoContent());

        verify(clienteService).borrar(1L);
    }
}