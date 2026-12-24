package kargox.platform.configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "KargoX API",
                version = "1.0.0",
                description = """
                        REST API documentation for KargoX.

                        Customers request goods deliveries, drivers register vehicles and accept bookings,
                        and the platform estimates fares and tracks each booking through its lifecycle.

                        The backend is a modular monolith with identity, fleet, booking, location and media modules.
                        """,
                contact = @Contact(
                        name = "KargoX Development Team",
                        url = "https://github.com/MukhubaM/KargoX"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Local Development Server")
        }
)
public class OpenApiConfig {
}
