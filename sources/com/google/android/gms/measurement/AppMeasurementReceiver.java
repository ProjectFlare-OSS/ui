package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import defpackage.c65;
import defpackage.if5;
import defpackage.ji5;
import defpackage.nc4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends nc4 {
    public c65 c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.c == null) {
            this.c = new c65(3, this);
        }
        c65 c65Var = this.c;
        c65Var.getClass();
        if5 if5Var = ji5.r(context, null, null).f;
        ji5.l(if5Var);
        if (intent == null) {
            if5Var.j.b("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if5Var.o.c(action, "Local receiver got");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                if5Var.j.b("Install Referrer Broadcasts are deprecated");
                return;
            }
            return;
        }
        Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        if5Var.o.b("Starting wakeful intent.");
        ((AppMeasurementReceiver) c65Var.b).getClass();
        SparseArray sparseArray = nc4.a;
        synchronized (sparseArray) {
            try {
                int i = nc4.b;
                int i2 = i + 1;
                nc4.b = i2;
                if (i2 <= 0) {
                    nc4.b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i);
                ComponentName componentNameStartService = context.startService(className);
                if (componentNameStartService == null) {
                    return;
                }
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire(60000L);
                sparseArray.put(i, wakeLockNewWakeLock);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
