package com.ahmad.notesbackup;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class BackupWorker extends Worker {

    public BackupWorker(@NonNull Context c,
                        @NonNull WorkerParameters p) {
        super(c, p);
    }

    @NonNull
    @Override
    public Result doWork() {
        try {
            String notes = "These are my notes.";

            File file = new File(getApplicationContext().getFilesDir(), "backup.txt");
            FileWriter writer = new FileWriter(file);
            writer.write(notes);
            writer.close();

            return Result.success();
        } catch (IOException e) {
            return Result.retry();
        }
    }
}
