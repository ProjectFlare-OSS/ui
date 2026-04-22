package com.google.android.gms.measurement.api;

import android.app.Activity;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import defpackage.a85;
import defpackage.ea5;
import defpackage.fa5;
import defpackage.gb5;
import defpackage.gc5;
import defpackage.jb5;
import defpackage.kb5;
import defpackage.n95;
import defpackage.oa5;
import defpackage.ob5;
import defpackage.qb5;
import defpackage.u95;
import defpackage.uk;
import defpackage.vk;
import defpackage.w95;
import defpackage.x95;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementSdk {
    public final gc5 a;

    public AppMeasurementSdk(gc5 gc5Var) {
        this.a = gc5Var;
    }

    public static AppMeasurementSdk getInstance(Context context) {
        return gc5.e(context, null).b;
    }

    public void beginAdUnitExposure(String str) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new fa5(gc5Var, str, 0));
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new w95(gc5Var, str, str2, bundle));
    }

    public void endAdUnitExposure(String str) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new fa5(gc5Var, str, 1));
    }

    public long generateEventId() {
        return this.a.g();
    }

    public String getAppIdOrigin() {
        return this.a.f;
    }

    public String getAppInstanceId() {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        a85 a85Var = new a85();
        gc5Var.c(new oa5(gc5Var, a85Var, 1));
        return (String) a85.G(a85Var.F(50L), String.class);
    }

    public List<Bundle> getConditionalUserProperties(String str, String str2) {
        return this.a.f(str, str2);
    }

    public String getCurrentScreenClass() {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        a85 a85Var = new a85();
        gc5Var.c(new oa5(gc5Var, a85Var, 4));
        return (String) a85.G(a85Var.F(500L), String.class);
    }

    public String getCurrentScreenName() {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        a85 a85Var = new a85();
        gc5Var.c(new oa5(gc5Var, a85Var, 3));
        return (String) a85.G(a85Var.F(500L), String.class);
    }

    public String getGmpAppId() {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        a85 a85Var = new a85();
        gc5Var.c(new oa5(gc5Var, a85Var, 0));
        return (String) a85.G(a85Var.F(500L), String.class);
    }

    public int getMaxUserProperties(String str) {
        return this.a.b(str);
    }

    public Map<String, Object> getUserProperties(String str, String str2, boolean z) {
        return this.a.a(str, str2, z);
    }

    public void logEvent(String str, String str2, Bundle bundle) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new kb5(gc5Var, null, str, str2, bundle, true, true));
    }

    public void logEventNoInterceptor(String str, String str2, Bundle bundle, long j) {
        Long lValueOf = Long.valueOf(j);
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new kb5(gc5Var, lValueOf, str, str2, bundle, true, false));
    }

    public void performAction(Bundle bundle) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new ea5(gc5Var, bundle, new a85()));
    }

    public Bundle performActionWithResponse(Bundle bundle) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        a85 a85Var = new a85();
        gc5Var.c(new ea5(gc5Var, bundle, a85Var));
        return a85Var.F(5000L);
    }

    public void registerOnMeasurementEventListener(vk vkVar) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        n95.j(vkVar);
        ArrayList arrayList = gc5Var.c;
        synchronized (arrayList) {
            for (int i = 0; i < arrayList.size(); i++) {
                try {
                    if (vkVar.equals(((Pair) arrayList.get(i)).first)) {
                        Log.w("FA", "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            qb5 qb5Var = new qb5(vkVar);
            arrayList.add(new Pair(vkVar, qb5Var));
            if (gc5Var.g != null) {
                try {
                    gc5Var.g.registerOnMeasurementEventListener(qb5Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            gc5Var.c(new jb5(gc5Var, qb5Var, 0));
        }
    }

    public void setConditionalUserProperty(Bundle bundle) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new x95(gc5Var, bundle));
    }

    @Deprecated
    public void setConsent(Bundle bundle) {
    }

    public void setCurrentScreen(Activity activity, String str, String str2) {
        u95 u95VarA = u95.a(activity);
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new w95(gc5Var, u95VarA, str, str2));
    }

    public void setEventInterceptor(uk ukVar) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        ob5 ob5Var = new ob5(ukVar);
        if (gc5Var.g != null) {
            try {
                gc5Var.g.setEventInterceptor(ob5Var);
                return;
            } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                Log.w("FA", "Failed to set event interceptor on calling thread. Trying again on the dynamite thread.");
            }
        }
        gc5Var.c(new x95(gc5Var, ob5Var));
    }

    @Deprecated
    public void setMeasurementEnabled(Boolean bool) {
    }

    public void setUserProperty(String str, String str2, Object obj) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new w95(gc5Var, str, str2, obj));
    }

    public void unregisterOnMeasurementEventListener(vk vkVar) {
        Pair pair;
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        n95.j(vkVar);
        ArrayList arrayList = gc5Var.c;
        synchronized (arrayList) {
            int i = 0;
            while (true) {
                try {
                    if (i >= arrayList.size()) {
                        pair = null;
                        break;
                    } else {
                        if (vkVar.equals(((Pair) arrayList.get(i)).first)) {
                            pair = (Pair) arrayList.get(i);
                            break;
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pair == null) {
                Log.w("FA", "OnEventListener had not been registered.");
                return;
            }
            arrayList.remove(pair);
            qb5 qb5Var = (qb5) pair.second;
            if (gc5Var.g != null) {
                try {
                    gc5Var.g.unregisterOnMeasurementEventListener(qb5Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to unregister event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            gc5Var.c(new jb5(gc5Var, qb5Var, 1));
        }
    }

    public final void zza(boolean z) {
        gc5 gc5Var = this.a;
        gc5Var.getClass();
        gc5Var.c(new gb5(gc5Var, z));
    }

    @Deprecated
    public void setMeasurementEnabled(boolean z) {
    }

    @Deprecated
    public static AppMeasurementSdk getInstance(Context context, String str, String str2, String str3, Bundle bundle) {
        return gc5.e(context, bundle).b;
    }
}
