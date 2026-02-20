package com.backend.foodapp.config;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = SecurityConfigTest.TestController.class)
@Import(SecurityConfig.class)
@EnableMethodSecurity
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @RestController
    static class TestController {
        @GetMapping({"/api/restaurants", "/api/menu-items", "/api/users"})
        public String publicGetEndpoints() { return "ok"; }

        @PostMapping({"/restaurants", "/menu-items"})
        public String protectedPostEndpoints() { return "created"; }

        @PutMapping({"/restaurants", "/menu-items"})
        public String protectedPutEndpoints() { return "updated"; }

        @DeleteMapping({"/restaurants", "/menu-items"})
        public String protectedDeleteEndpoints() { return "deleted"; }

        @GetMapping("/admin")
        public String admin() { return "admin"; }
    }

    @Nested
    @DisplayName("Anonymous access")
    class AnonymousAccess {
        @Test
        @DisplayName("Should allow anonymous GET /api/restaurants")
        void shouldAllowAnonymousGetRestaurants() throws Exception {
            mockMvc.perform(get("/api/restaurants"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("ok"));
        }

        @Test
        @DisplayName("Should allow anonymous GET /api/menu-items and /api/users")
        void shouldAllowAnonymousGetMenuItemsAndUsers() throws Exception {
            mockMvc.perform(get("/api/menu-items")).andExpect(status().isOk());
            mockMvc.perform(get("/api/users")).andExpect(status().isOk());
        }

        @Test
        @DisplayName("Should reject anonymous POST /restaurants with 401")
        void shouldRejectAnonymousPostRestaurants() throws Exception {
            mockMvc.perform(post("/restaurants")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{}"))
                    .andExpect(status().isUnauthorized());
        }

        @Test
        @DisplayName("Should reject anonymous PUT /menu-items with 401")
        void shouldRejectAnonymousPutMenuItems() throws Exception {
            mockMvc.perform(put("/menu-items")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{}"))
                    .andExpect(status().isUnauthorized());
        }

        @Test
        @DisplayName("Should require auth for non-matching endpoint GET /admin -> 401")
        void shouldRequireAuthForOtherEndpoints() throws Exception {
            mockMvc.perform(get("/admin"))
                    .andExpect(status().isUnauthorized());
        }

        @Test
        @DisplayName("CSRF disabled: anonymous POST still blocked by auth, not CSRF")
        void csrfDisabledAnonymousPostStillUnauthorized() throws Exception {
            mockMvc.perform(post("/menu-items").content("{}"))
                    .andExpect(status().isUnauthorized());
        }
    }

    @Nested
    @DisplayName("Authenticated access")
    class AuthenticatedAccess {
        @Test
        @WithMockUser(username = "user", roles = {"USER"})
        @DisplayName("Should allow authenticated POST /restaurants")
        void shouldAllowAuthenticatedPostRestaurants() throws Exception {
            mockMvc.perform(post("/restaurants")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{}"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("created"));
        }

        @Test
        @WithMockUser(username = "user", roles = {"USER"})
        @DisplayName("Should allow authenticated PUT /menu-items")
        void shouldAllowAuthenticatedPutMenuItems() throws Exception {
            mockMvc.perform(put("/menu-items")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{}"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("updated"));
        }
    }
}
