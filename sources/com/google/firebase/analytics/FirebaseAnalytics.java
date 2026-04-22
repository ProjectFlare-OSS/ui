package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import defpackage.c95;
import defpackage.f11;
import defpackage.gc5;
import defpackage.go5;
import defpackage.n95;
import defpackage.u95;
import defpackage.w95;
import defpackage.wx4;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {
    public static volatile FirebaseAnalytics b;
    public final gc5 a;

    public FirebaseAnalytics(gc5 gc5Var) {
        n95.j(gc5Var);
        this.a = gc5Var;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (b == null) {
                        b = new FirebaseAnalytics(gc5.e(context, null));
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static go5 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        gc5 gc5VarE = gc5.e(context, bundle);
        if (gc5VarE == null) {
            return null;
        }
        return new c95(gc5VarE);
    }

    public String getFirebaseInstanceId() {
        try {
            return (String) wx4.o(f11.d().c(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        u95 u95VarA = u95.a(activity);
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new w95(gc5Var, u95VarA, str, str2));
    }
}
