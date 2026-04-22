package com.google.firebase.crashlytics;

import defpackage.q81;
import defpackage.t01;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseCrashlyticsKt {
    public static final FirebaseCrashlytics getCrashlytics(t01 t01Var) {
        t01Var.getClass();
        FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
        firebaseCrashlytics.getClass();
        return firebaseCrashlytics;
    }

    public static final void recordException(FirebaseCrashlytics firebaseCrashlytics, Throwable th, q81 q81Var) {
        firebaseCrashlytics.getClass();
        th.getClass();
        q81Var.getClass();
        KeyValueBuilder keyValueBuilder = new KeyValueBuilder();
        q81Var.invoke(keyValueBuilder);
        firebaseCrashlytics.recordException(th, keyValueBuilder.build$com_google_firebase_firebase_crashlytics());
    }

    public static final void setCustomKeys(FirebaseCrashlytics firebaseCrashlytics, q81 q81Var) {
        firebaseCrashlytics.getClass();
        q81Var.getClass();
        KeyValueBuilder keyValueBuilder = new KeyValueBuilder();
        q81Var.invoke(keyValueBuilder);
        firebaseCrashlytics.setCustomKeys(keyValueBuilder.build$com_google_firebase_firebase_crashlytics());
    }
}
