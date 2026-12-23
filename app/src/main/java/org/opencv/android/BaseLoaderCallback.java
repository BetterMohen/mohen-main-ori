package org.opencv.android;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseLoaderCallback implements LoaderCallbackInterface {
    private static final String TAG = "OpenCVLoader/BaseLoaderCallback";
    protected Context mAppContext;

    public BaseLoaderCallback(Context context) {
        this.mAppContext = context;
    }

    @Override // org.opencv.android.LoaderCallbackInterface
    public void onManagerConnected(int i) {
        if (i != 0) {
            if (i == 2) {
                Log.e(TAG, "Package installation failed!");
                AlertDialog alertDialogCreate = new AlertDialog.Builder(this.mAppContext).create();
                alertDialogCreate.setTitle("OpenCV Manager");
                alertDialogCreate.setMessage("Package installation failed!");
                alertDialogCreate.setCancelable(false);
                alertDialogCreate.setButton(-1, "OK", new DialogInterface.OnClickListener() { // from class: org.opencv.android.BaseLoaderCallback.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        BaseLoaderCallback.this.finish();
                    }
                });
                alertDialogCreate.show();
                return;
            }
            if (i == 3) {
                Log.d(TAG, "OpenCV library instalation was canceled by user");
                finish();
                return;
            }
            if (i == 4) {
                Log.d(TAG, "OpenCV Manager Service is uncompatible with this app!");
                AlertDialog alertDialogCreate2 = new AlertDialog.Builder(this.mAppContext).create();
                alertDialogCreate2.setTitle("OpenCV Manager");
                alertDialogCreate2.setMessage("OpenCV Manager service is incompatible with this app. Try to update it via Google Play.");
                alertDialogCreate2.setCancelable(false);
                alertDialogCreate2.setButton(-1, "OK", new DialogInterface.OnClickListener() { // from class: org.opencv.android.BaseLoaderCallback.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        BaseLoaderCallback.this.finish();
                    }
                });
                alertDialogCreate2.show();
                return;
            }
            Log.e(TAG, "OpenCV loading failed!");
            AlertDialog alertDialogCreate3 = new AlertDialog.Builder(this.mAppContext).create();
            alertDialogCreate3.setTitle("OpenCV error");
            alertDialogCreate3.setMessage("OpenCV was not initialised correctly. Application will be shut down");
            alertDialogCreate3.setCancelable(false);
            alertDialogCreate3.setButton(-1, "OK", new DialogInterface.OnClickListener() { // from class: org.opencv.android.BaseLoaderCallback.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    BaseLoaderCallback.this.finish();
                }
            });
            alertDialogCreate3.show();
        }
    }

    @Override // org.opencv.android.LoaderCallbackInterface
    public void onPackageInstall(int i, final InstallCallbackInterface installCallbackInterface) {
        if (i == 0) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this.mAppContext).create();
            alertDialogCreate.setTitle("Package not found");
            alertDialogCreate.setMessage(installCallbackInterface.getPackageName() + " package was not found! Try to install it?");
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setButton(-1, "Yes", new DialogInterface.OnClickListener() { // from class: org.opencv.android.BaseLoaderCallback.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    installCallbackInterface.install();
                }
            });
            alertDialogCreate.setButton(-2, "No", new DialogInterface.OnClickListener() { // from class: org.opencv.android.BaseLoaderCallback.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    installCallbackInterface.cancel();
                }
            });
            alertDialogCreate.show();
            return;
        }
        if (i != 1) {
            return;
        }
        AlertDialog alertDialogCreate2 = new AlertDialog.Builder(this.mAppContext).create();
        alertDialogCreate2.setTitle("OpenCV is not ready");
        alertDialogCreate2.setMessage("Installation is in progress. Wait or exit?");
        alertDialogCreate2.setCancelable(false);
        alertDialogCreate2.setButton(-1, "Wait", new DialogInterface.OnClickListener() { // from class: org.opencv.android.BaseLoaderCallback.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                installCallbackInterface.wait_install();
            }
        });
        alertDialogCreate2.setButton(-2, "Exit", new DialogInterface.OnClickListener() { // from class: org.opencv.android.BaseLoaderCallback.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                installCallbackInterface.cancel();
            }
        });
        alertDialogCreate2.show();
    }

    void finish() {
        ((Activity) this.mAppContext).finish();
    }
}
