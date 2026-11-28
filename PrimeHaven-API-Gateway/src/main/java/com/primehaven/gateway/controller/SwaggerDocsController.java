package com.primehaven.gateway.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SwaggerDocsController {

    @GetMapping(value = "/v3/api-docs", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getOpenApiSpec() {
        String spec = """
        {
          "openapi": "3.0.1",
          "info": {
            "title": "PrimeHaven Real Estate Management Platform API",
            "description": "Comprehensive API Gateway Documentation with JWT Bearer Authentication for PrimeHaven Microservices Platform.",
            "version": "1.0.0",
            "contact": {
              "name": "PrimeHaven Architecture Team"
            }
          },
          "servers": [
            {
              "url": "http://localhost:8080",
              "description": "PrimeHaven API Gateway (Port 8080)"
            }
          ],
          "tags": [
            { "name": "Auth Service", "description": "User registration, authentication, and JWT validation (Port 8082)" },
            { "name": "Property Service", "description": "Luxury real estate property catalog and management (Port 8081)" },
            { "name": "Inquiry Service", "description": "Customer inquiry management and dispatching (Port 8083)" },
            { "name": "Visit Service", "description": "Private property visit scheduling (Port 8084)" }
          ],
          "paths": {
            "/auth/register": {
              "post": {
                "tags": ["Auth Service"],
                "summary": "Register a new user",
                "requestBody": {
                  "required": true,
                  "content": {
                    "application/json": {
                      "schema": {
                        "type": "object",
                        "properties": {
                          "username": { "type": "string", "example": "elena_vance" },
                          "password": { "type": "string", "example": "secret123" },
                          "role": { "type": "string", "example": "ROLE_USER" }
                        },
                        "required": ["username", "password"]
                      }
                    }
                  }
                },
                "responses": {
                  "201": { "description": "User created successfully" },
                  "400": { "description": "Username already exists or invalid data" }
                }
              }
            },
            "/auth/login": {
              "post": {
                "tags": ["Auth Service"],
                "summary": "Authenticate user and receive JWT Bearer token",
                "requestBody": {
                  "required": true,
                  "content": {
                    "application/json": {
                      "schema": {
                        "type": "object",
                        "properties": {
                          "username": { "type": "string", "example": "admin" },
                          "password": { "type": "string", "example": "admin123" }
                        },
                        "required": ["username", "password"]
                      }
                    }
                  }
                },
                "responses": {
                  "200": { "description": "Authenticated successfully with JWT token" },
                  "401": { "description": "Invalid credentials" }
                }
              }
            },
            "/auth/validate": {
              "get": {
                "tags": ["Auth Service"],
                "summary": "Validate an existing JWT token",
                "parameters": [
                  {
                    "name": "token",
                    "in": "query",
                    "required": false,
                    "description": "JWT token to validate (or provide via Authorization header)",
                    "schema": { "type": "string" }
                  }
                ],
                "responses": {
                  "200": { "description": "Token is valid" },
                  "401": { "description": "Token is invalid or expired" }
                }
              }
            },
            "/properties": {
              "get": {
                "tags": ["Property Service"],
                "summary": "Browse all luxury properties (Public endpoint)",
                "responses": {
                  "200": { "description": "List of luxury real estate properties" }
                }
              },
              "post": {
                "tags": ["Property Service"],
                "summary": "Create a new luxury property (Requires Bearer Auth)",
                "security": [{ "bearerAuth": [] }],
                "requestBody": {
                  "required": true,
                  "content": {
                    "application/json": {
                      "schema": {
                        "type": "object",
                        "properties": {
                          "title": { "type": "string", "example": "Bel Air Modern Sanctuary" },
                          "description": { "type": "string", "example": "Panoramic city-to-ocean views, infinity pool, 12-car garage." },
                          "price": { "type": "number", "example": 25000000.0 },
                          "location": { "type": "string", "example": "Bel Air, Los Angeles, CA" },
                          "propertyType": { "type": "string", "example": "Estate" },
                          "bedrooms": { "type": "integer", "example": 8 },
                          "bathrooms": { "type": "integer", "example": 11 },
                          "areaSqFt": { "type": "number", "example": 14500.0 },
                          "featured": { "type": "boolean", "example": true }
                        },
                        "required": ["title", "price", "location", "propertyType"]
                      }
                    }
                  }
                },
                "responses": {
                  "201": { "description": "Property created successfully" },
                  "401": { "description": "Unauthorized - Missing or invalid JWT" }
                }
              }
            },
            "/properties/{id}": {
              "get": {
                "tags": ["Property Service"],
                "summary": "Get property details by ID (Public endpoint)",
                "parameters": [
                  { "name": "id", "in": "path", "required": true, "schema": { "type": "integer" }, "example": 1 }
                ],
                "responses": {
                  "200": { "description": "Property details" },
                  "404": { "description": "Property not found" }
                }
              },
              "put": {
                "tags": ["Property Service"],
                "summary": "Update property by ID (Requires Bearer Auth)",
                "security": [{ "bearerAuth": [] }],
                "parameters": [
                  { "name": "id", "in": "path", "required": true, "schema": { "type": "integer" }, "example": 1 }
                ],
                "requestBody": {
                  "required": true,
                  "content": {
                    "application/json": {
                      "schema": {
                        "type": "object",
                        "properties": {
                          "title": { "type": "string" },
                          "description": { "type": "string" },
                          "price": { "type": "number" },
                          "location": { "type": "string" },
                          "propertyType": { "type": "string" },
                          "bedrooms": { "type": "integer" },
                          "bathrooms": { "type": "integer" },
                          "areaSqFt": { "type": "number" },
                          "featured": { "type": "boolean" }
                        }
                      }
                    }
                  }
                },
                "responses": {
                  "200": { "description": "Property updated successfully" },
                  "401": { "description": "Unauthorized - Missing or invalid JWT" },
                  "404": { "description": "Property not found" }
                }
              },
              "delete": {
                "tags": ["Property Service"],
                "summary": "Delete property by ID (Requires Bearer Auth)",
                "security": [{ "bearerAuth": [] }],
                "parameters": [
                  { "name": "id", "in": "path", "required": true, "schema": { "type": "integer" }, "example": 1 }
                ],
                "responses": {
                  "200": { "description": "Property deleted successfully" },
                  "401": { "description": "Unauthorized - Missing or invalid JWT" },
                  "404": { "description": "Property not found" }
                }
              }
            },
            "/properties/featured": {
              "get": {
                "tags": ["Property Service"],
                "summary": "Browse featured luxury properties (Public endpoint)",
                "responses": {
                  "200": { "description": "List of featured properties" }
                }
              }
            },
            "/properties/instance-info": {
              "get": {
                "tags": ["Property Service"],
                "summary": "Inspect Eureka load-balanced instance metadata",
                "responses": {
                  "200": { "description": "Instance info metadata" }
                }
              }
            },
            "/inquiries": {
              "get": {
                "tags": ["Inquiry Service"],
                "summary": "List all customer inquiries (Requires Bearer Auth)",
                "security": [{ "bearerAuth": [] }],
                "responses": {
                  "200": { "description": "List of inquiries" },
                  "401": { "description": "Unauthorized - Missing or invalid JWT" }
                }
              },
              "post": {
                "tags": ["Inquiry Service"],
                "summary": "Submit a new property inquiry (Requires Bearer Auth)",
                "security": [{ "bearerAuth": [] }],
                "requestBody": {
                  "required": true,
                  "content": {
                    "application/json": {
                      "schema": {
                        "type": "object",
                        "properties": {
                          "propertyId": { "type": "integer", "example": 1 },
                          "userId": { "type": "integer", "example": 1 },
                          "message": { "type": "string", "example": "Inquiring about escrow requirements and private showing." }
                        },
                        "required": ["propertyId", "userId", "message"]
                      }
                    }
                  }
                },
                "responses": {
                  "201": { "description": "Inquiry recorded successfully" },
                  "401": { "description": "Unauthorized - Missing or invalid JWT" }
                }
              }
            },
            "/inquiries/user/{userId}": {
              "get": {
                "tags": ["Inquiry Service"],
                "summary": "Get inquiries by User ID (Requires Bearer Auth)",
                "security": [{ "bearerAuth": [] }],
                "parameters": [
                  { "name": "userId", "in": "path", "required": true, "schema": { "type": "integer" }, "example": 1 }
                ],
                "responses": {
                  "200": { "description": "List of inquiries for specified user" },
                  "401": { "description": "Unauthorized - Missing or invalid JWT" }
                }
              }
            },
            "/visits": {
              "get": {
                "tags": ["Visit Service"],
                "summary": "List all scheduled property visits (Requires Bearer Auth)",
                "security": [{ "bearerAuth": [] }],
                "responses": {
                  "200": { "description": "List of scheduled visits" },
                  "401": { "description": "Unauthorized - Missing or invalid JWT" }
                }
              },
              "post": {
                "tags": ["Visit Service"],
                "summary": "Schedule a new property visit (Requires Bearer Auth)",
                "security": [{ "bearerAuth": [] }],
                "requestBody": {
                  "required": true,
                  "content": {
                    "application/json": {
                      "schema": {
                        "type": "object",
                        "properties": {
                          "propertyId": { "type": "integer", "example": 1 },
                          "userId": { "type": "integer", "example": 1 },
                          "visitDate": { "type": "string", "format": "date-time", "example": "2026-11-20T14:30:00" },
                          "notes": { "type": "string", "example": "Client requires private gate access and security clearance." }
                        },
                        "required": ["propertyId", "userId"]
                      }
                    }
                  }
                },
                "responses": {
                  "201": { "description": "Visit scheduled successfully" },
                  "401": { "description": "Unauthorized - Missing or invalid JWT" }
                }
              }
            },
            "/visits/user/{userId}": {
              "get": {
                "tags": ["Visit Service"],
                "summary": "Get scheduled visits by User ID (Requires Bearer Auth)",
                "security": [{ "bearerAuth": [] }],
                "parameters": [
                  { "name": "userId", "in": "path", "required": true, "schema": { "type": "integer" }, "example": 1 }
                ],
                "responses": {
                  "200": { "description": "List of visits for specified user" },
                  "401": { "description": "Unauthorized - Missing or invalid JWT" }
                }
              }
            }
          },
          "components": {
            "securitySchemes": {
              "bearerAuth": {
                "type": "http",
                "scheme": "bearer",
                "bearerFormat": "JWT",
                "description": "Enter your JWT token obtained from POST /auth/login. Format: Bearer <token>"
              }
            }
          }
        }
        """;
        return ResponseEntity.ok(spec);
    }

    @GetMapping(value = {"/swagger-ui.html", "/swagger-ui", "/swagger-ui/index.html"}, produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> getSwaggerUi() {
        String html = """
        <!DOCTYPE html>
        <html lang="en">
        <head>
          <meta charset="UTF-8">
          <title>PrimeHaven Real Estate - API Documentation</title>
          <link rel="stylesheet" type="text/css" href="https://unpkg.com/swagger-ui-dist@5.17.14/swagger-ui.css" />
          <link rel="icon" type="image/png" href="https://unpkg.com/swagger-ui-dist@5.17.14/favicon-32x32.png" sizes="32x32" />
          <style>
            html { box-sizing: border-box; overflow: -moz-scrollbars-vertical; overflow-y: scroll; }
            *, *:before, *:after { box-sizing: inherit; }
            body { margin:0; background: #fafafa; font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif; }
            .topbar { background-color: #1e293b !important; padding: 10px 0; }
            .topbar .download-url-wrapper { display: none !important; }
            .topbar-wrapper img { content: url('https://img.icons8.com/isometric/50/mansion.png'); height: 38px; }
            .primehaven-header {
              background: linear-gradient(135deg, #0f172a 0%, #1e3a8a 100%);
              color: white;
              padding: 24px 40px;
              display: flex;
              align-items: center;
              justify-content: space-between;
              box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1);
            }
            .primehaven-header h1 { margin: 0; font-size: 24px; font-weight: 700; letter-spacing: -0.5px; }
            .primehaven-header p { margin: 4px 0 0 0; opacity: 0.85; font-size: 14px; }
            .badge-container { display: flex; gap: 8px; flex-wrap: wrap; }
            .badge {
              background: rgba(255, 255, 255, 0.15);
              border: 1px solid rgba(255, 255, 255, 0.25);
              border-radius: 9999px;
              padding: 4px 12px;
              font-size: 12px;
              font-weight: 600;
            }
          </style>
        </head>
        <body>
          <div class="primehaven-header">
            <div>
              <h1>PrimeHaven Real Estate Management Platform</h1>
              <p>Unified Reactive API Gateway (Port 8080) &middot; Microservices Architecture</p>
            </div>
            <div class="badge-container">
              <span class="badge">Eureka (8761)</span>
              <span class="badge">Auth (8082)</span>
              <span class="badge">Property (8081)</span>
              <span class="badge">Inquiry (8083)</span>
              <span class="badge">Visit (8084)</span>
              <span class="badge">Gateway (8080)</span>
            </div>
          </div>
          <div id="swagger-ui"></div>
          <script src="https://unpkg.com/swagger-ui-dist@5.17.14/swagger-ui-bundle.js" charset="UTF-8"></script>
          <script src="https://unpkg.com/swagger-ui-dist@5.17.14/swagger-ui-standalone-preset.js" charset="UTF-8"></script>
          <script>
          window.onload = function() {
            window.ui = SwaggerUIBundle({
              url: "/v3/api-docs",
              dom_id: '#swagger-ui',
              deepLinking: true,
              presets: [
                SwaggerUIBundle.presets.apis,
                SwaggerUIStandalonePreset
              ],
              plugins: [
                SwaggerUIBundle.plugins.DownloadUrl
              ],
              layout: "StandaloneLayout",
              defaultModelsExpandDepth: -1,
              persistAuthorization: true
            });
          };
          </script>
        </body>
        </html>
        """;
        return ResponseEntity.ok(html);
    }
}
