package com.example.myapplication;

import android.app.DownloadManager;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editText;
    Button btnDownload;
    TextView tvFileName, tvPercentage;
    ProgressBar progressBar;

    long downloadId;
    DownloadManager downloadManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);
        btnDownload = findViewById(R.id.btnDownload);
        tvFileName = findViewById(R.id.tvFileName);
        tvPercentage = findViewById(R.id.tvPercentage);
        progressBar = findViewById(R.id.progressBar);

        downloadManager = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);

        btnDownload.setOnClickListener(view -> {
            String url = editText.getText().toString().trim();
            if (!url.isEmpty()) {
                startDownload(url);
            } else {
                Toast.makeText(this, "Please enter a valid URL", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startDownload(String fileUrl) {
        Uri uri = Uri.parse(fileUrl);
        String fileName = fileUrl.substring(fileUrl.lastIndexOf('/') + 1);

        DownloadManager.Request request = new DownloadManager.Request(uri);
        request.setTitle(fileName);
        request.setDescription("Downloading...");
        request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName);

        downloadId = downloadManager.enqueue(request);

        tvFileName.setText("Downloading: " + fileName);
        tvFileName.setVisibility(TextView.VISIBLE);
        progressBar.setProgress(0);
        progressBar.setMax(100);
        tvPercentage.setText("0%");

        trackDownloadProgress();
    }

    private void trackDownloadProgress() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(downloadId);
                Cursor cursor = downloadManager.query(query);

                if (cursor != null && cursor.moveToFirst()) {
                    int bytesDownloaded = cursor.getInt(cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR));
                    int bytesTotal = cursor.getInt(cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_TOTAL_SIZE_BYTES));

                    if (bytesTotal > 0) {
                        int progress = (int) ((bytesDownloaded * 100L) / bytesTotal);
                        progressBar.setProgress(progress);
                        tvPercentage.setText(progress + "%");
                    }

                    int status = cursor.getInt(cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_STATUS));
                    if (status == DownloadManager.STATUS_SUCCESSFUL || status == DownloadManager.STATUS_FAILED) {
                        cursor.close();
                        return; // Stop when done
                    }

                    cursor.close();
                }

                handler.postDelayed(this, 500);
            }
        }, 500);
    }
}
