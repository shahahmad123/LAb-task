package com.ahmad.notesbackup;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.work.Constraints;
import androidx.work.OneTimeWorkRequest;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnBackup = findViewById(R.id.btnBackup);
        TextView status = findViewById(R.id.txtStatus);

        Constraints c = new Constraints.Builder()
                .setRequiresCharging(true)
                .build();

        PeriodicWorkRequest periodicBackup =
                new PeriodicWorkRequest.Builder(BackupWorker.class, 1, TimeUnit.DAYS)
                        .setConstraints(c)
                        .build();

        WorkManager wm = WorkManager.getInstance(this);
        wm.enqueue(periodicBackup);

        btnBackup.setOnClickListener(v -> {
            OneTimeWorkRequest backup =
                    new OneTimeWorkRequest.Builder(BackupWorker.class)
                            .setConstraints(c)
                            .build();

            wm.enqueue(backup);

            wm.getWorkInfoByIdLiveData(backup.getId())
                    .observe(this, info -> {
                        if (info != null) {
                            status.setText(info.getState().name());
                        }
                    });
        });
    }
}
