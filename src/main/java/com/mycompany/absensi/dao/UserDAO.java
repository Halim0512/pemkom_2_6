package com.mycompany.absensi.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mycompany.absensi.User;
import com.mycompany.absensi.MongoConnection;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private MongoCollection<Document> collection;

    public UserDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        collection = db.getCollection("users");
    }

    public void insertUser(User user) {
        Document doc = new Document("uidRfid", user.getUidRfid())
                .append("nama", user.getNamaLengkap())
                .append("nim", user.getNim())
                .append("prodi", user.getProgramStudi())
                .append("username", user.getUsername())
                .append("password", user.getPassword())
                .append("role", user.getRole());

        collection.insertOne(doc);
    }

    public List<Document> getAllUsers() {
        List<Document> list = new ArrayList<>();
        for (Document d : collection.find()) {
            list.add(d);
        }
        return list;
    }

    public Document login(String username, String password) {
        return collection.find(
                Filters.and(
                        Filters.eq("username", username),
                        Filters.eq("password", password)
                )
        ).first();
    }

    public void deleteUser(String uidRfid) {
        collection.deleteOne(Filters.eq("uidRfid", uidRfid));
    }

    public boolean isUserExist(String uidRfid) {
        return collection.find(Filters.eq("uidRfid", uidRfid)).first() != null;
    }

    public long countMahasiswa() {
        return collection.countDocuments(Filters.eq("role", "mahasiswa"));
    }

    public long countRFID() {
        return collection.countDocuments(
                Filters.and(
                        Filters.ne("uidRfid", null),
                        Filters.ne("uidRfid", "")
                )
        );
    }
}