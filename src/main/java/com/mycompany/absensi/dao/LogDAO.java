package com.mycompany.absensi.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Sorts;
import com.mycompany.absensi.LogAbsensi;
import com.mycompany.absensi.MongoConnection;
import org.bson.Document;

public class LogDAO {

    private MongoCollection<Document> collection;

    public LogDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        collection = db.getCollection("log_absensi");
    }

    public void insertLog(LogAbsensi log) {
        Document doc = new Document("uidRfid", log.getUidRfid())
                .append("waktu", log.getWaktuTap().toString())
                .append("status", log.getStatus());

        collection.insertOne(doc);
    }

    public String getLastStatus(String uid) {
        Document doc = collection.find(new Document("uidRfid", uid))
                .sort(Sorts.descending("waktu"))
                .first();

        if (doc != null) {
            return doc.getString("status");
        }
        return null;
    }
}