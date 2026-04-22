package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import defpackage.am5;
import defpackage.an5;
import defpackage.bl5;
import defpackage.ci5;
import defpackage.dl5;
import defpackage.do5;
import defpackage.e85;
import defpackage.ec5;
import defpackage.em5;
import defpackage.g00;
import defpackage.hp5;
import defpackage.if5;
import defpackage.iu5;
import defpackage.ji5;
import defpackage.l95;
import defpackage.le5;
import defpackage.lo5;
import defpackage.m85;
import defpackage.mm5;
import defpackage.n55;
import defpackage.n95;
import defpackage.ol5;
import defpackage.p14;
import defpackage.p55;
import defpackage.p95;
import defpackage.po5;
import defpackage.q85;
import defpackage.rm5;
import defpackage.rs5;
import defpackage.s85;
import defpackage.s95;
import defpackage.sb0;
import defpackage.t91;
import defpackage.tf5;
import defpackage.tl5;
import defpackage.to5;
import defpackage.tu5;
import defpackage.u95;
import defpackage.wh1;
import defpackage.ws5;
import defpackage.x24;
import defpackage.xl;
import defpackage.xw;
import defpackage.z85;
import defpackage.zg2;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementDynamiteService extends e85 {
    public ji5 a;
    public final xl b;

    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        this.a = null;
        this.b = new xl(0);
    }

    public final void F() {
        if (this.a != null) {
            return;
        }
        xw.p("Attempting to perform action before initialize.");
    }

    public final void G(String str, m85 m85Var) {
        F();
        iu5 iu5Var = this.a.i;
        ji5.j(iu5Var);
        iu5Var.X(str, m85Var);
    }

    @Override // defpackage.g85
    public void beginAdUnitExposure(String str, long j) {
        F();
        z85 z85Var = this.a.n;
        ji5.i(z85Var);
        z85Var.q(j, str);
    }

    @Override // defpackage.g85
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.D(str, str2, bundle);
    }

    @Override // defpackage.g85
    public void clearMeasurementEnabled(long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.q();
        ci5 ci5Var = ((ji5) do5Var.b).g;
        ji5.l(ci5Var);
        ci5Var.y(new q85(25, do5Var, null, false));
    }

    @Override // defpackage.g85
    public void endAdUnitExposure(String str, long j) {
        F();
        z85 z85Var = this.a.n;
        ji5.i(z85Var);
        z85Var.r(j, str);
    }

    @Override // defpackage.g85
    public void generateEventId(m85 m85Var) {
        F();
        iu5 iu5Var = this.a.i;
        ji5.j(iu5Var);
        long jL0 = iu5Var.l0();
        F();
        iu5 iu5Var2 = this.a.i;
        ji5.j(iu5Var2);
        iu5Var2.Y(m85Var, jL0);
    }

    @Override // defpackage.g85
    public void getAppInstanceId(m85 m85Var) {
        F();
        ci5 ci5Var = this.a.g;
        ji5.l(ci5Var);
        ci5Var.y(new q85(22, this, m85Var, false));
    }

    @Override // defpackage.g85
    public void getCachedAppInstanceId(m85 m85Var) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        G((String) do5Var.h.get(), m85Var);
    }

    @Override // defpackage.g85
    public void getConditionalUserProperties(String str, String str2, m85 m85Var) {
        F();
        ci5 ci5Var = this.a.g;
        ji5.l(ci5Var);
        ci5Var.y(new g00(this, m85Var, str, str2, 6));
    }

    @Override // defpackage.g85
    public void getCurrentScreenClass(m85 m85Var) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        hp5 hp5Var = ((ji5) do5Var.b).l;
        ji5.k(hp5Var);
        to5 to5Var = hp5Var.d;
        G(to5Var != null ? to5Var.b : null, m85Var);
    }

    @Override // defpackage.g85
    public void getCurrentScreenName(m85 m85Var) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        hp5 hp5Var = ((ji5) do5Var.b).l;
        ji5.k(hp5Var);
        to5 to5Var = hp5Var.d;
        G(to5Var != null ? to5Var.a : null, m85Var);
    }

    @Override // defpackage.g85
    public void getGmpAppId(m85 m85Var) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        G(do5Var.E(), m85Var);
    }

    @Override // defpackage.g85
    public void getMaxUserProperties(String str, m85 m85Var) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        n95.g(str);
        ((ji5) do5Var.b).getClass();
        F();
        iu5 iu5Var = this.a.i;
        ji5.j(iu5Var);
        iu5Var.Z(m85Var, 25);
    }

    @Override // defpackage.g85
    public void getSessionId(m85 m85Var) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        ci5 ci5Var = ((ji5) do5Var.b).g;
        ji5.l(ci5Var);
        ci5Var.y(new t91(do5Var, m85Var));
    }

    @Override // defpackage.g85
    public void getTestFlag(m85 m85Var, int i) {
        F();
        if (i == 0) {
            iu5 iu5Var = this.a.i;
            ji5.j(iu5Var);
            do5 do5Var = this.a.m;
            ji5.k(do5Var);
            AtomicReference atomicReference = new AtomicReference();
            ci5 ci5Var = ((ji5) do5Var.b).g;
            ji5.l(ci5Var);
            iu5Var.X((String) ci5Var.z(atomicReference, 15000L, "String test flag value", new mm5(do5Var, atomicReference, 1)), m85Var);
            return;
        }
        if (i == 1) {
            iu5 iu5Var2 = this.a.i;
            ji5.j(iu5Var2);
            do5 do5Var2 = this.a.m;
            ji5.k(do5Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            ci5 ci5Var2 = ((ji5) do5Var2.b).g;
            ji5.l(ci5Var2);
            iu5Var2.Y(m85Var, ((Long) ci5Var2.z(atomicReference2, 15000L, "long test flag value", new an5(do5Var2, atomicReference2, 0))).longValue());
            return;
        }
        if (i == 2) {
            iu5 iu5Var3 = this.a.i;
            ji5.j(iu5Var3);
            do5 do5Var3 = this.a.m;
            ji5.k(do5Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            ci5 ci5Var3 = ((ji5) do5Var3.b).g;
            ji5.l(ci5Var3);
            double dDoubleValue = ((Double) ci5Var3.z(atomicReference3, 15000L, "double test flag value", new an5(do5Var3, atomicReference3, 1))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                m85Var.s(bundle);
                return;
            } catch (RemoteException e) {
                if5 if5Var = ((ji5) iu5Var3.b).f;
                ji5.l(if5Var);
                if5Var.j.c(e, "Error returning double value to wrapper");
                return;
            }
        }
        if (i == 3) {
            iu5 iu5Var4 = this.a.i;
            ji5.j(iu5Var4);
            do5 do5Var4 = this.a.m;
            ji5.k(do5Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            ci5 ci5Var4 = ((ji5) do5Var4.b).g;
            ji5.l(ci5Var4);
            iu5Var4.Z(m85Var, ((Integer) ci5Var4.z(atomicReference4, 15000L, "int test flag value", new mm5(do5Var4, atomicReference4, 2))).intValue());
            return;
        }
        if (i != 4) {
            return;
        }
        iu5 iu5Var5 = this.a.i;
        ji5.j(iu5Var5);
        do5 do5Var5 = this.a.m;
        ji5.k(do5Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        ci5 ci5Var5 = ((ji5) do5Var5.b).g;
        ji5.l(ci5Var5);
        iu5Var5.b0(m85Var, ((Boolean) ci5Var5.z(atomicReference5, 15000L, "boolean test flag value", new mm5(do5Var5, atomicReference5, 0))).booleanValue());
    }

    @Override // defpackage.g85
    public void getUserProperties(String str, String str2, boolean z, m85 m85Var) {
        F();
        ci5 ci5Var = this.a.g;
        ji5.l(ci5Var);
        ci5Var.y(new am5(this, m85Var, str, str2, z));
    }

    @Override // defpackage.g85
    public void initForTests(Map map) {
        F();
    }

    @Override // defpackage.g85
    public void initialize(wh1 wh1Var, s95 s95Var, long j) {
        ji5 ji5Var = this.a;
        if (ji5Var == null) {
            Context context = (Context) zg2.I(wh1Var);
            n95.j(context);
            this.a = ji5.r(context, s95Var, Long.valueOf(j));
        } else {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.j.b("Attempting to initialize multiple times");
        }
    }

    @Override // defpackage.g85
    public void isDataCollectionEnabled(m85 m85Var) {
        F();
        ci5 ci5Var = this.a.g;
        ji5.l(ci5Var);
        ci5Var.y(new t91(27, this, m85Var, false));
    }

    @Override // defpackage.g85
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.u(str, str2, bundle, z, z2, j);
    }

    @Override // defpackage.g85
    public void logEventAndBundle(String str, String str2, Bundle bundle, m85 m85Var, long j) {
        F();
        n95.g(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        p55 p55Var = new p55(str2, new n55(bundle), "app", j);
        ci5 ci5Var = this.a.g;
        ji5.l(ci5Var);
        ci5Var.y(new g00(this, m85Var, p55Var, str, 3));
    }

    @Override // defpackage.g85
    public void logHealthData(int i, String str, wh1 wh1Var, wh1 wh1Var2, wh1 wh1Var3) {
        F();
        Object objI = wh1Var == null ? null : zg2.I(wh1Var);
        Object objI2 = wh1Var2 == null ? null : zg2.I(wh1Var2);
        Object objI3 = wh1Var3 != null ? zg2.I(wh1Var3) : null;
        if5 if5Var = this.a.f;
        ji5.l(if5Var);
        if5Var.y(i, true, false, str, objI, objI2, objI3);
    }

    @Override // defpackage.g85
    public void onActivityCreated(wh1 wh1Var, Bundle bundle, long j) {
        F();
        Activity activity = (Activity) zg2.I(wh1Var);
        n95.j(activity);
        onActivityCreatedByScionActivityInfo(u95.a(activity), bundle, j);
    }

    @Override // defpackage.g85
    public void onActivityCreatedByScionActivityInfo(u95 u95Var, Bundle bundle, long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        ec5 ec5Var = do5Var.d;
        if (ec5Var != null) {
            do5 do5Var2 = this.a.m;
            ji5.k(do5Var2);
            do5Var2.I();
            ec5Var.c(u95Var, bundle);
        }
    }

    @Override // defpackage.g85
    public void onActivityDestroyed(wh1 wh1Var, long j) {
        F();
        Activity activity = (Activity) zg2.I(wh1Var);
        n95.j(activity);
        onActivityDestroyedByScionActivityInfo(u95.a(activity), j);
    }

    @Override // defpackage.g85
    public void onActivityDestroyedByScionActivityInfo(u95 u95Var, long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        ec5 ec5Var = do5Var.d;
        if (ec5Var != null) {
            do5 do5Var2 = this.a.m;
            ji5.k(do5Var2);
            do5Var2.I();
            ec5Var.d(u95Var);
        }
    }

    @Override // defpackage.g85
    public void onActivityPaused(wh1 wh1Var, long j) {
        F();
        Activity activity = (Activity) zg2.I(wh1Var);
        n95.j(activity);
        onActivityPausedByScionActivityInfo(u95.a(activity), j);
    }

    @Override // defpackage.g85
    public void onActivityPausedByScionActivityInfo(u95 u95Var, long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        ec5 ec5Var = do5Var.d;
        if (ec5Var != null) {
            do5 do5Var2 = this.a.m;
            ji5.k(do5Var2);
            do5Var2.I();
            ec5Var.e(u95Var);
        }
    }

    @Override // defpackage.g85
    public void onActivityResumed(wh1 wh1Var, long j) {
        F();
        Activity activity = (Activity) zg2.I(wh1Var);
        n95.j(activity);
        onActivityResumedByScionActivityInfo(u95.a(activity), j);
    }

    @Override // defpackage.g85
    public void onActivityResumedByScionActivityInfo(u95 u95Var, long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        ec5 ec5Var = do5Var.d;
        if (ec5Var != null) {
            do5 do5Var2 = this.a.m;
            ji5.k(do5Var2);
            do5Var2.I();
            ec5Var.f(u95Var);
        }
    }

    @Override // defpackage.g85
    public void onActivitySaveInstanceState(wh1 wh1Var, m85 m85Var, long j) {
        F();
        Activity activity = (Activity) zg2.I(wh1Var);
        n95.j(activity);
        onActivitySaveInstanceStateByScionActivityInfo(u95.a(activity), m85Var, j);
    }

    @Override // defpackage.g85
    public void onActivitySaveInstanceStateByScionActivityInfo(u95 u95Var, m85 m85Var, long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        ec5 ec5Var = do5Var.d;
        Bundle bundle = new Bundle();
        if (ec5Var != null) {
            do5 do5Var2 = this.a.m;
            ji5.k(do5Var2);
            do5Var2.I();
            ec5Var.g(u95Var, bundle);
        }
        try {
            m85Var.s(bundle);
        } catch (RemoteException e) {
            if5 if5Var = this.a.f;
            ji5.l(if5Var);
            if5Var.j.c(e, "Error returning bundle value to wrapper");
        }
    }

    @Override // defpackage.g85
    public void onActivityStarted(wh1 wh1Var, long j) {
        F();
        Activity activity = (Activity) zg2.I(wh1Var);
        n95.j(activity);
        onActivityStartedByScionActivityInfo(u95.a(activity), j);
    }

    @Override // defpackage.g85
    public void onActivityStartedByScionActivityInfo(u95 u95Var, long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        if (do5Var.d != null) {
            do5 do5Var2 = this.a.m;
            ji5.k(do5Var2);
            do5Var2.I();
        }
    }

    @Override // defpackage.g85
    public void onActivityStopped(wh1 wh1Var, long j) {
        F();
        Activity activity = (Activity) zg2.I(wh1Var);
        n95.j(activity);
        onActivityStoppedByScionActivityInfo(u95.a(activity), j);
    }

    @Override // defpackage.g85
    public void onActivityStoppedByScionActivityInfo(u95 u95Var, long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        if (do5Var.d != null) {
            do5 do5Var2 = this.a.m;
            ji5.k(do5Var2);
            do5Var2.I();
        }
    }

    @Override // defpackage.g85
    public void performAction(Bundle bundle, m85 m85Var, long j) {
        F();
        m85Var.s(null);
    }

    @Override // defpackage.g85
    public void registerOnMeasurementEventListener(l95 l95Var) {
        Object tu5Var;
        F();
        xl xlVar = this.b;
        synchronized (xlVar) {
            try {
                tu5Var = (dl5) xlVar.get(Integer.valueOf(l95Var.k()));
                if (tu5Var == null) {
                    tu5Var = new tu5(this, l95Var);
                    xlVar.put(Integer.valueOf(l95Var.k()), tu5Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.q();
        if (do5Var.f.add(tu5Var)) {
            return;
        }
        if5 if5Var = ((ji5) do5Var.b).f;
        ji5.l(if5Var);
        if5Var.j.b("OnEventListener already registered");
    }

    @Override // defpackage.g85
    public void resetAnalyticsData(long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.h.set(null);
        ci5 ci5Var = ((ji5) do5Var.b).g;
        ji5.l(ci5Var);
        ci5Var.y(new em5(do5Var, j, 1));
    }

    @Override // defpackage.g85
    public void retrieveAndUploadBatches(s85 s85Var) {
        po5 po5Var;
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.q();
        ji5 ji5Var = (ji5) do5Var.b;
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        if (ci5Var.v()) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.b("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        ci5 ci5Var2 = ji5Var.g;
        ji5.l(ci5Var2);
        if (Thread.currentThread() == ci5Var2.e) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.g.b("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        boolean zC = p14.c();
        if5 if5Var3 = ji5Var.f;
        if (zC) {
            ji5.l(if5Var3);
            if5Var3.g.b("Cannot retrieve and upload batches from main thread");
            return;
        }
        ji5.l(if5Var3);
        if5Var3.o.b("[sgtm] Started client-side batch upload work.");
        boolean z = false;
        boolean z2 = false;
        int size = 0;
        int i = 0;
        while (!z2) {
            if5 if5Var4 = ji5Var.f;
            ji5.l(if5Var4);
            if5Var4.o.b("[sgtm] Getting upload batches from service (FE)");
            AtomicReference atomicReference = new AtomicReference();
            ci5 ci5Var3 = ji5Var.g;
            ji5.l(ci5Var3);
            ci5Var3.z(atomicReference, 10000L, "[sgtm] Getting upload batches", new an5(do5Var, atomicReference, 3, z));
            ws5 ws5Var = (ws5) atomicReference.get();
            if (ws5Var == null) {
                break;
            }
            List list = ws5Var.f;
            if (list.isEmpty()) {
                break;
            }
            if5 if5Var5 = ji5Var.f;
            ji5.l(if5Var5);
            if5Var5.o.c(Integer.valueOf(list.size()), "[sgtm] Retrieved upload batches. count");
            size += list.size();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                rs5 rs5Var = (rs5) it.next();
                try {
                    URL url = new URI(rs5Var.h).toURL();
                    AtomicReference atomicReference2 = new AtomicReference();
                    le5 le5VarQ = ((ji5) do5Var.b).q();
                    le5VarQ.q();
                    n95.j(le5VarQ.h);
                    String str = le5VarQ.h;
                    ji5 ji5Var2 = (ji5) do5Var.b;
                    if5 if5Var6 = ji5Var2.f;
                    ji5.l(if5Var6);
                    sb0 sb0Var = if5Var6.o;
                    Long lValueOf = Long.valueOf(rs5Var.f);
                    sb0Var.e("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, rs5Var.h, Integer.valueOf(rs5Var.g.length));
                    if (!TextUtils.isEmpty(rs5Var.l)) {
                        if5 if5Var7 = ji5Var2.f;
                        ji5.l(if5Var7);
                        if5Var7.o.d(lValueOf, rs5Var.l, "[sgtm] Uploading data from app. row_id");
                    }
                    HashMap map = new HashMap();
                    Bundle bundle = rs5Var.i;
                    for (String str2 : bundle.keySet()) {
                        String string = bundle.getString(str2);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(str2, string);
                        }
                    }
                    lo5 lo5Var = ji5Var2.o;
                    ji5.l(lo5Var);
                    byte[] bArr = rs5Var.g;
                    x24 x24Var = new x24(do5Var, atomicReference2, rs5Var, 13);
                    lo5Var.r();
                    n95.j(url);
                    n95.j(bArr);
                    ci5 ci5Var4 = ((ji5) lo5Var.b).g;
                    ji5.l(ci5Var4);
                    ci5Var4.B(new tf5(lo5Var, str, url, bArr, map, x24Var));
                    try {
                        iu5 iu5Var = ji5Var2.i;
                        ji5.j(iu5Var);
                        ji5 ji5Var3 = (ji5) iu5Var.b;
                        ji5Var3.k.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis() + 60000;
                        synchronized (atomicReference2) {
                            for (long jCurrentTimeMillis2 = 60000; atomicReference2.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis()) {
                                try {
                                    atomicReference2.wait(jCurrentTimeMillis2);
                                    ji5Var3.k.getClass();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } catch (InterruptedException unused) {
                        if5 if5Var8 = ((ji5) do5Var.b).f;
                        ji5.l(if5Var8);
                        if5Var8.j.b("[sgtm] Interrupted waiting for uploading batch");
                    }
                    po5Var = atomicReference2.get() == null ? po5.UNKNOWN : (po5) atomicReference2.get();
                } catch (MalformedURLException | URISyntaxException e) {
                    if5 if5Var9 = ((ji5) do5Var.b).f;
                    ji5.l(if5Var9);
                    if5Var9.g.e("[sgtm] Bad upload url for row_id", rs5Var.h, Long.valueOf(rs5Var.f), e);
                    po5Var = po5.FAILURE;
                }
                if (po5Var != po5.SUCCESS) {
                    if (po5Var == po5.BACKOFF) {
                        z2 = true;
                        break;
                    }
                } else {
                    i++;
                }
            }
            z = false;
        }
        if5 if5Var10 = ji5Var.f;
        ji5.l(if5Var10);
        if5Var10.o.d(Integer.valueOf(size), Integer.valueOf(i), "[sgtm] Completed client-side batch upload work. total, success");
        try {
            s85Var.a();
        } catch (RemoteException e2) {
            ji5 ji5Var4 = this.a;
            n95.j(ji5Var4);
            if5 if5Var11 = ji5Var4.f;
            ji5.l(if5Var11);
            if5Var11.j.c(e2, "Failed to call IDynamiteUploadBatchesCallback");
        }
    }

    @Override // defpackage.g85
    public void setConditionalUserProperty(Bundle bundle, long j) {
        F();
        ji5 ji5Var = this.a;
        if (bundle == null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.b("Conditional user property must not be null");
        } else {
            do5 do5Var = ji5Var.m;
            ji5.k(do5Var);
            do5Var.C(bundle, j);
        }
    }

    @Override // defpackage.g85
    public void setConsent(Bundle bundle, long j) {
    }

    @Override // defpackage.g85
    public void setConsentThirdParty(Bundle bundle, long j) throws Throwable {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.J(bundle, -20, j);
    }

    @Override // defpackage.g85
    public void setCurrentScreen(wh1 wh1Var, String str, String str2, long j) {
        F();
        Activity activity = (Activity) zg2.I(wh1Var);
        n95.j(activity);
        setCurrentScreenByScionActivityInfo(u95.a(activity), str, str2, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r2 <= 500) goto L31;
     */
    @Override // defpackage.g85
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreenByScionActivityInfo(defpackage.u95 r5, java.lang.String r6, java.lang.String r7, long r8) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(u95, java.lang.String, java.lang.String, long):void");
    }

    @Override // defpackage.g85
    public void setDataCollectionEnabled(boolean z) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.q();
        ci5 ci5Var = ((ji5) do5Var.b).g;
        ji5.l(ci5Var);
        ci5Var.y(new tl5(do5Var, z));
    }

    @Override // defpackage.g85
    public void setDefaultEventParameters(Bundle bundle) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        ci5 ci5Var = ((ji5) do5Var.b).g;
        ji5.l(ci5Var);
        ci5Var.y(new rm5(do5Var, bundle2, 1));
    }

    @Override // defpackage.g85
    public void setEventInterceptor(l95 l95Var) {
        F();
        ol5 ol5Var = new ol5(this, l95Var);
        ci5 ci5Var = this.a.g;
        ji5.l(ci5Var);
        boolean zV = ci5Var.v();
        ji5 ji5Var = this.a;
        if (!zV) {
            ci5 ci5Var2 = ji5Var.g;
            ji5.l(ci5Var2);
            ci5Var2.y(new q85(26, this, ol5Var, false));
            return;
        }
        do5 do5Var = ji5Var.m;
        ji5.k(do5Var);
        do5Var.p();
        do5Var.q();
        bl5 bl5Var = do5Var.e;
        if (ol5Var != bl5Var) {
            n95.l("EventInterceptor already set.", bl5Var == null);
        }
        do5Var.e = ol5Var;
    }

    @Override // defpackage.g85
    public void setInstanceIdProvider(p95 p95Var) {
        F();
    }

    @Override // defpackage.g85
    public void setMeasurementEnabled(boolean z, long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        Boolean boolValueOf = Boolean.valueOf(z);
        do5Var.q();
        ci5 ci5Var = ((ji5) do5Var.b).g;
        ji5.l(ci5Var);
        ci5Var.y(new q85(25, do5Var, boolValueOf, false));
    }

    @Override // defpackage.g85
    public void setMinimumSessionDuration(long j) {
        F();
    }

    @Override // defpackage.g85
    public void setSessionTimeoutDuration(long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        ci5 ci5Var = ((ji5) do5Var.b).g;
        ji5.l(ci5Var);
        ci5Var.y(new em5(do5Var, j, 0));
    }

    @Override // defpackage.g85
    public void setSgtmDebugInfo(Intent intent) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        ji5 ji5Var = (ji5) do5Var.b;
        Uri data = intent.getData();
        if (data == null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.m.b("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.m.b("[sgtm] Preview Mode was not enabled.");
            ji5Var.d.d = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        if5 if5Var3 = ji5Var.f;
        ji5.l(if5Var3);
        if5Var3.m.c(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
        ji5Var.d.d = queryParameter2;
    }

    @Override // defpackage.g85
    public void setUserId(String str, long j) {
        F();
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        ji5 ji5Var = (ji5) do5Var.b;
        if (str != null && TextUtils.isEmpty(str)) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.j.b("User ID must be non-empty or null");
        } else {
            ci5 ci5Var = ji5Var.g;
            ji5.l(ci5Var);
            ci5Var.y(new q85(28, do5Var, str));
            do5Var.z(null, "_id", str, true, j);
        }
    }

    @Override // defpackage.g85
    public void setUserProperty(String str, String str2, wh1 wh1Var, boolean z, long j) {
        F();
        Object objI = zg2.I(wh1Var);
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.z(str, str2, objI, z, j);
    }

    @Override // defpackage.g85
    public void unregisterOnMeasurementEventListener(l95 l95Var) {
        Object tu5Var;
        F();
        xl xlVar = this.b;
        synchronized (xlVar) {
            tu5Var = (dl5) xlVar.remove(Integer.valueOf(l95Var.k()));
        }
        if (tu5Var == null) {
            tu5Var = new tu5(this, l95Var);
        }
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.q();
        if (do5Var.f.remove(tu5Var)) {
            return;
        }
        if5 if5Var = ((ji5) do5Var.b).f;
        ji5.l(if5Var);
        if5Var.j.b("OnEventListener had not been registered");
    }
}
