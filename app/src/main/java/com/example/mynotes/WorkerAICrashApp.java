package com.example.mynotes;

import android.app.Application;
import android.content.Intent;
import android.os.Process;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;

public class WorkerAICrashApp extends Application {
    private static volatile boolean handlingCrash = false;

    @Override
    public void onCreate() {
        super.onCreate();
        final Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable throwable) {
                if (handlingCrash) {
                    if (previous != null) previous.uncaughtException(thread, throwable);
                    return;
                }
                handlingCrash = true;
                try {
                    StringWriter sw = new StringWriter();
                    PrintWriter pw = new PrintWriter(sw);
                    throwable.printStackTrace(pw);
                    String trace = sw.toString();
                    if (trace.length() > 24000) {
                        trace = trace.substring(0, 24000) + "\n... (truncated)";
                    }
                    try {
                        File out = new File(getFilesDir(), "last_crash.txt");
                        FileOutputStream fos = new FileOutputStream(out);
                        fos.write(trace.getBytes("UTF-8"));
                        fos.close();
                    } catch (Throwable ignored) {
                    }
                    Intent intent = new Intent(WorkerAICrashApp.this, WorkerAICrashActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    intent.putExtra("stack", trace);
                    intent.putExtra("pkg", getPackageName());
                    startActivity(intent);
                    Process.killProcess(Process.myPid());
                    System.exit(10);
                } catch (Throwable ignored) {
                    if (previous != null) {
                        previous.uncaughtException(thread, throwable);
                    }
                }
            }
        });
    }
}