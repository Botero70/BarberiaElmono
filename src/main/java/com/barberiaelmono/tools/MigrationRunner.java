package com.barberiaelmono.tools;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Component
@Profile("migrate")
public class MigrationRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        String mysqlUrl = System.getenv().getOrDefault("MYSQL_URL",
                "jdbc:mysql://localhost:3307/barberialemono?useSSL=false&serverTimezone=America/Bogota");
        String mysqlUser = System.getenv().getOrDefault("MYSQL_USER", "root");
        String mysqlPass = System.getenv().getOrDefault("MYSQL_PASS", "");

        String mongoUri = System.getenv().getOrDefault("MONGO_URI", "mongodb://localhost:27017");
        String mongoDb = System.getenv().getOrDefault("MONGO_DB", "barberiaelmono");

        System.out.println("[Migración] Conectando a MySQL: " + mysqlUrl);
        try (Connection conn = DriverManager.getConnection(mysqlUrl, mysqlUser, mysqlPass)) {
            String sql = "SELECT nombre, telefono, correo, contraseña FROM cliente";
            try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
                List<Document> documentos = new ArrayList<>();
                while (rs.next()) {
                    Document doc = new Document()
                            .append("nombre", rs.getString("nombre"))
                            .append("telefono", rs.getString("telefono"))
                            .append("correo", rs.getString("correo"))
                            .append("contraseña", rs.getString("contraseña"));
                    documentos.add(doc);
                }

                System.out.println("[Migración] Registros leídos de MySQL: " + documentos.size());

                try (MongoClient mongoClient = MongoClients.create(mongoUri)) {
                    MongoDatabase database = mongoClient.getDatabase(mongoDb);
                    MongoCollection<Document> collection = database.getCollection("clientes");
                    if (!documentos.isEmpty()) {
                        collection.insertMany(documentos);
                    }
                    long count = collection.countDocuments();
                    System.out.println("[Migración] Total documentos en MongoDB (clientes): " + count);
                }
            }
        }

        System.out.println("[Migración] Finalizada.");
    }
}








