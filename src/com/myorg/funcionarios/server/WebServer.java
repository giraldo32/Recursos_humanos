package com.myorg.funcionarios.server;

import com.myorg.funcionarios.models.Funcionario;
import com.myorg.funcionarios.services.FuncionarioService;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WebServer {
    private static final int PORT = 8080;
    private static final String PUBLIC_DIR = "public";
    private static FuncionarioService funcionarioService;

    public static void main(String[] args) throws IOException {
        funcionarioService = new FuncionarioService();
        
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        
        // Servir archivos estáticos
        server.createContext("/", new StaticFileHandler());
        
        // API REST endpoints
        server.createContext("/api/funcionarios", new FuncionariosHandler());
        
        server.setExecutor(null);
        server.start();
        
        System.out.println("========================================");
        System.out.println("  Servidor Web Iniciado Exitosamente");
        System.out.println("========================================");
        System.out.println();
        System.out.println("  🌐 URL: http://localhost:" + PORT);
        System.out.println();
        System.out.println("  Presiona Ctrl+C para detener el servidor");
        System.out.println("========================================");
    }

    // Handler para archivos estáticos
    static class StaticFileHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            
            if (path.equals("/")) {
                path = "/index.html";
            }
            
            Path filePath = Paths.get(PUBLIC_DIR + path);
            
            if (Files.exists(filePath) && !Files.isDirectory(filePath)) {
                String contentType = getContentType(path);
                byte[] fileContent = Files.readAllBytes(filePath);
                
                exchange.getResponseHeaders().set("Content-Type", contentType);
                exchange.sendResponseHeaders(200, fileContent.length);
                
                OutputStream os = exchange.getResponseBody();
                os.write(fileContent);
                os.close();
            } else {
                String response = "404 - Not Found";
                exchange.sendResponseHeaders(404, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        }
        
        private String getContentType(String path) {
            if (path.endsWith(".html")) return "text/html; charset=UTF-8";
            if (path.endsWith(".css")) return "text/css; charset=UTF-8";
            if (path.endsWith(".js")) return "application/javascript; charset=UTF-8";
            if (path.endsWith(".json")) return "application/json; charset=UTF-8";
            if (path.endsWith(".png")) return "image/png";
            if (path.endsWith(".jpg") || path.endsWith(".jpeg")) return "image/jpeg";
            if (path.endsWith(".ico")) return "image/x-icon";
            return "text/plain; charset=UTF-8";
        }
    }

    // Handler para API de funcionarios
    static class FuncionariosHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();
            
            // Enable CORS
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            
            if (method.equals("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            try {
                if (method.equals("GET") && path.equals("/api/funcionarios")) {
                    handleGetAll(exchange);
                } else if (method.equals("POST") && path.equals("/api/funcionarios")) {
                    handleCreate(exchange);
                } else if (method.equals("PUT") && path.matches("/api/funcionarios/\\d+")) {
                    handleUpdate(exchange);
                } else if (method.equals("DELETE") && path.matches("/api/funcionarios/\\d+")) {
                    handleDelete(exchange);
                } else {
                    sendResponse(exchange, 404, "{\"error\": \"Not Found\"}");
                }
            } catch (Exception e) {
                e.printStackTrace();
                sendResponse(exchange, 500, "{\"error\": \"" + e.getMessage() + "\"}");
            }
        }
        
        private void handleGetAll(HttpExchange exchange) throws IOException {
            List<Funcionario> funcionarios = funcionarioService.listarFuncionarios();
            String json = funcionariosToJson(funcionarios);
            sendResponse(exchange, 200, json);
        }
        
        private void handleCreate(HttpExchange exchange) throws IOException {
            String body = readRequestBody(exchange);
            Funcionario funcionario = jsonToFuncionario(body);
            funcionarioService.crearFuncionario(funcionario);
            sendResponse(exchange, 201, funcionarioToJson(funcionario));
        }
        
        private void handleUpdate(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            int id = Integer.parseInt(path.substring(path.lastIndexOf('/') + 1));
            
            String body = readRequestBody(exchange);
            Funcionario funcionario = jsonToFuncionario(body);
            funcionario.setId(id);
            
            funcionarioService.editarFuncionario(funcionario);
            sendResponse(exchange, 200, funcionarioToJson(funcionario));
        }
        
        private void handleDelete(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            int id = Integer.parseInt(path.substring(path.lastIndexOf('/') + 1));
            
            boolean deleted = funcionarioService.eliminarFuncionario(id);
            if (deleted) {
                sendResponse(exchange, 200, "{\"success\": true}");
            } else {
                sendResponse(exchange, 404, "{\"error\": \"Funcionario not found\"}");
            }
        }
        
        private void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
            byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
            exchange.sendResponseHeaders(statusCode, bytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        }
        
        private String readRequestBody(HttpExchange exchange) throws IOException {
            InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
            BufferedReader br = new BufferedReader(isr);
            return br.lines().collect(Collectors.joining());
        }
        
        private String funcionariosToJson(List<Funcionario> funcionarios) {
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < funcionarios.size(); i++) {
                json.append(funcionarioToJson(funcionarios.get(i)));
                if (i < funcionarios.size() - 1) {
                    json.append(",");
                }
            }
            json.append("]");
            return json.toString();
        }
        
        private String funcionarioToJson(Funcionario f) {
            return String.format(
                "{\"id\":%d,\"tipo_documento_id\":%d,\"numero_documento\":\"%s\",\"nombres\":\"%s\",\"apellidos\":\"%s\",\"estado_civil_id\":%d,\"sexo\":\"%s\",\"direccion\":\"%s\",\"telefono\":\"%s\",\"email\":\"%s\",\"fecha_nacimiento\":\"%s\"}",
                f.getId(),
                f.getTipo_documento_id(),
                escapeJson(f.getNumero_documento()),
                escapeJson(f.getNombres()),
                escapeJson(f.getApellidos()),
                f.getEstado_civil_id(),
                escapeJson(f.getSexo()),
                escapeJson(f.getDireccion() != null ? f.getDireccion() : ""),
                escapeJson(f.getTelefono() != null ? f.getTelefono() : ""),
                escapeJson(f.getEmail() != null ? f.getEmail() : ""),
                f.getFecha_nacimiento() != null ? f.getFecha_nacimiento().toString() : ""
            );
        }
        
        private Funcionario jsonToFuncionario(String json) {
            Funcionario f = new Funcionario();
            Map<String, String> data = parseJson(json);
            
            f.setTipo_documento_id(Integer.parseInt(data.get("tipo_documento_id")));
            f.setNumero_documento(data.get("numero_documento"));
            f.setNombres(data.get("nombres"));
            f.setApellidos(data.get("apellidos"));
            f.setEstado_civil_id(Integer.parseInt(data.get("estado_civil_id")));
            f.setSexo(data.get("sexo"));
            f.setDireccion(data.get("direccion"));
            f.setTelefono(data.get("telefono"));
            f.setEmail(data.get("email"));
            
            String fechaStr = data.get("fecha_nacimiento");
            if (fechaStr != null && !fechaStr.isEmpty()) {
                f.setFecha_nacimiento(LocalDate.parse(fechaStr));
            }
            
            return f;
        }
        
        private Map<String, String> parseJson(String json) {
            Map<String, String> map = new HashMap<>();
            json = json.trim();
            if (json.startsWith("{")) json = json.substring(1);
            if (json.endsWith("}")) json = json.substring(0, json.length() - 1);
            
            String[] pairs = json.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
            for (String pair : pairs) {
                String[] keyValue = pair.split(":", 2);
                if (keyValue.length == 2) {
                    String key = keyValue[0].trim().replaceAll("\"", "");
                    String value = keyValue[1].trim().replaceAll("^\"|\"$", "");
                    map.put(key, value);
                }
            }
            return map;
        }
        
        private String escapeJson(String str) {
            if (str == null) return "";
            return str.replace("\\", "\\\\")
                     .replace("\"", "\\\"")
                     .replace("\n", "\\n")
                     .replace("\r", "\\r")
                     .replace("\t", "\\t");
        }
    }
}
