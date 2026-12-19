package com.example.blooddonor;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import java.util.List;

// VIEWMODEL: keeps the data alive when the screen rotates
public class BloodViewModel extends AndroidViewModel {
    private final AppDao dao;
    private final LiveData<List<BloodRequest>> requests;

    public BloodViewModel(@NonNull Application app) {
        super(app);
        dao = AppDatabase.get(app).dao();
        requests = dao.getAllRequests();
    }

    public LiveData<List<BloodRequest>> getRequests() { return requests; }

    public void insert(BloodRequest r) { dao.insertRequest(r); }

    public void updateStatus(int id, String status, int donorId, String donorName) {
        dao.updateStatus(id, status, donorId, donorName);
    }
}
