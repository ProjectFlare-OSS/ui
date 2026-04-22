package defpackage;

import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class do5 extends vd5 {
    public ec5 d;
    public bl5 e;
    public final CopyOnWriteArraySet f;
    public boolean g;
    public final AtomicReference h;
    public final Object i;
    public boolean j;
    public int k;
    public ml5 l;
    public ml5 m;
    public PriorityQueue n;
    public boolean o;
    public tk5 p;
    public final AtomicLong q;
    public long r;
    public final gl5 s;
    public boolean t;
    public ml5 u;
    public yn5 v;
    public ml5 w;
    public final c65 x;

    public do5(ji5 ji5Var) {
        super(ji5Var);
        this.f = new CopyOnWriteArraySet();
        this.i = new Object();
        this.j = false;
        this.k = 1;
        this.t = true;
        this.x = new c65(4, this);
        this.h = new AtomicReference();
        this.p = tk5.c;
        this.r = -1L;
        this.q = new AtomicLong(0L);
        this.s = new gl5(ji5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(long r14, java.lang.Object r16, java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do5.A(long, java.lang.Object, java.lang.String, java.lang.String):void");
    }

    public final void B() {
        p();
        q();
        ji5 ji5Var = (ji5) this.b;
        if (ji5Var.h()) {
            u35 u35Var = ji5Var.d;
            ((ji5) u35Var.b).getClass();
            Boolean boolB = u35Var.B("google_analytics_deferred_deep_link_enabled");
            if (boolB != null && boolB.booleanValue()) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.n.b("Deferred Deep Link feature enabled.");
                ci5 ci5Var = ji5Var.g;
                ji5.l(ci5Var);
                ci5Var.y(new kl5(this, 2));
            }
            yq5 yq5VarO = ji5Var.o();
            yq5VarO.p();
            yq5VarO.q();
            aw5 aw5VarF = yq5VarO.F(true);
            yq5VarO.B();
            ji5 ji5Var2 = (ji5) yq5VarO.b;
            ji5Var2.d.z(null, nd5.b1);
            ji5Var2.n().w(3, new byte[0]);
            yq5VarO.D(new tp5(yq5VarO, aw5VarF, 0));
            this.t = false;
            ug5 ug5Var = ji5Var.e;
            ji5.j(ug5Var);
            ug5Var.p();
            String string = ug5Var.t().getString("previous_os_version", null);
            ((ji5) ug5Var.b).p().r();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = ug5Var.t().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            ji5Var.p().r();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            w("auto", "_ou", bundle);
        }
    }

    public final void C(Bundle bundle, long j) {
        ji5 ji5Var = (ji5) this.b;
        n95.j(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.j.b("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        k85.I(bundle2, "app_id", String.class, null);
        k85.I(bundle2, "origin", String.class, null);
        k85.I(bundle2, "name", String.class, null);
        k85.I(bundle2, "value", Object.class, null);
        k85.I(bundle2, "trigger_event_name", String.class, null);
        k85.I(bundle2, "trigger_timeout", Long.class, 0L);
        k85.I(bundle2, "timed_out_event_name", String.class, null);
        k85.I(bundle2, "timed_out_event_params", Bundle.class, null);
        k85.I(bundle2, "triggered_event_name", String.class, null);
        k85.I(bundle2, "triggered_event_params", Bundle.class, null);
        k85.I(bundle2, "time_to_live", Long.class, 0L);
        k85.I(bundle2, "expired_event_name", String.class, null);
        k85.I(bundle2, "expired_event_params", Bundle.class, null);
        n95.g(bundle2.getString("name"));
        n95.g(bundle2.getString("origin"));
        n95.j(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        iu5 iu5Var = ji5Var.i;
        we5 we5Var = ji5Var.j;
        if5 if5Var2 = ji5Var.f;
        ji5.j(iu5Var);
        if (iu5Var.u0(string) != 0) {
            ji5.l(if5Var2);
            if5Var2.g.c(we5Var.c(string), "Invalid conditional user property name");
            return;
        }
        ji5.j(iu5Var);
        if (iu5Var.C(obj, string) != 0) {
            ji5.l(if5Var2);
            if5Var2.g.d(we5Var.c(string), obj, "Invalid conditional user property value");
            return;
        }
        Object objD = iu5Var.D(obj, string);
        if (objD == null) {
            ji5.l(if5Var2);
            if5Var2.g.d(we5Var.c(string), obj, "Unable to normalize conditional user property value");
            return;
        }
        k85.H(bundle2, objD);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
            ji5.l(if5Var2);
            if5Var2.g.d(we5Var.c(string), Long.valueOf(j2), "Invalid conditional user property timeout");
            return;
        }
        long j3 = bundle2.getLong("time_to_live");
        if (j3 > 15552000000L || j3 < 1) {
            ji5.l(if5Var2);
            if5Var2.g.d(we5Var.c(string), Long.valueOf(j3), "Invalid conditional user property time to live");
        } else {
            ci5 ci5Var = ji5Var.g;
            ji5.l(ci5Var);
            ci5Var.y(new rm5(this, bundle2, 0));
        }
    }

    public final void D(String str, String str2, Bundle bundle) {
        ji5 ji5Var = (ji5) this.b;
        ji5Var.k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        n95.g(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        ci5Var.y(new q85(24, this, bundle2, false));
    }

    public final String E() {
        ji5 ji5Var = (ji5) this.b;
        try {
            return vk5.G(ji5Var.a, ji5Var.p);
        } catch (IllegalStateException e) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.c(e, "getGoogleAppId failed with exception");
            return null;
        }
    }

    public final void F(tk5 tk5Var, long j, boolean z) {
        int i = tk5Var.b;
        p();
        q();
        ji5 ji5Var = (ji5) this.b;
        ug5 ug5Var = ji5Var.e;
        if5 if5Var = ji5Var.f;
        ji5.j(ug5Var);
        tk5 tk5VarW = ug5Var.w();
        if (j <= this.r && tk5.l(tk5VarW.b, i)) {
            ji5.l(if5Var);
            if5Var.m.c(tk5Var, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        ug5 ug5Var2 = ji5Var.e;
        ji5.j(ug5Var2);
        ug5Var2.p();
        if (!tk5.l(i, ug5Var2.t().getInt("consent_source", 100))) {
            ji5.l(if5Var);
            if5Var.m.c(Integer.valueOf(i), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = ug5Var2.t().edit();
        editorEdit.putString("consent_settings", tk5Var.g());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        ji5.l(if5Var);
        if5Var.o.c(tk5Var, "Setting storage consent(FE)");
        this.r = j;
        if (ji5Var.o().z()) {
            yq5 yq5VarO = ji5Var.o();
            yq5VarO.p();
            yq5VarO.q();
            yq5VarO.D(new rq5(yq5VarO, 2));
        } else {
            yq5 yq5VarO2 = ji5Var.o();
            yq5VarO2.p();
            yq5VarO2.q();
            if (yq5VarO2.y()) {
                yq5VarO2.D(new tp5(yq5VarO2, yq5VarO2.F(false), 1));
            }
        }
        if (z) {
            ji5Var.o().t(new AtomicReference());
        }
    }

    public final void G(Boolean bool, boolean z) {
        p();
        q();
        ji5 ji5Var = (ji5) this.b;
        if5 if5Var = ji5Var.f;
        ji5.l(if5Var);
        if5Var.n.c(bool, "Setting app measurement enabled (FE)");
        ug5 ug5Var = ji5Var.e;
        ji5.j(ug5Var);
        ug5Var.p();
        SharedPreferences.Editor editorEdit = ug5Var.t().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z) {
            ug5Var.p();
            SharedPreferences.Editor editorEdit2 = ug5Var.t().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        ci5Var.p();
        if (ji5Var.z || !(bool == null || bool.booleanValue())) {
            H();
        }
    }

    public final void H() {
        p();
        ji5 ji5Var = (ji5) this.b;
        ug5 ug5Var = ji5Var.e;
        if5 if5Var = ji5Var.f;
        ke1 ke1Var = ji5Var.k;
        ji5.j(ug5Var);
        String strB = ug5Var.n.b();
        int i = 1;
        if (strB != null) {
            if ("unset".equals(strB)) {
                ke1Var.getClass();
                A(System.currentTimeMillis(), null, "app", "_npa");
            } else {
                Long lValueOf = Long.valueOf(true != "true".equals(strB) ? 0L : 1L);
                ke1Var.getClass();
                A(System.currentTimeMillis(), lValueOf, "app", "_npa");
            }
        }
        if (!ji5Var.d() || !this.t) {
            ji5.l(if5Var);
            if5Var.n.b("Updating Scion state (FE)");
            yq5 yq5VarO = ji5Var.o();
            yq5VarO.p();
            yq5VarO.q();
            yq5VarO.D(new qp5(yq5VarO, yq5VarO.F(true), 2));
            return;
        }
        ji5.l(if5Var);
        if5Var.n.b("Recording app launch after enabling measurement for the first time (FE)");
        B();
        cs5 cs5Var = ji5Var.h;
        ji5.k(cs5Var);
        cs5Var.f.b();
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        ci5Var.y(new kl5(this, i));
    }

    public final void I() {
        ji5 ji5Var = (ji5) this.b;
        if (!(ji5Var.a.getApplicationContext() instanceof Application) || this.d == null) {
            return;
        }
        ((Application) ji5Var.a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.d);
    }

    public final void J(Bundle bundle, int i, long j) throws Throwable {
        Boolean bool;
        String string;
        ok5 ok5Var;
        ji5 ji5Var = (ji5) this.b;
        q();
        tk5 tk5Var = tk5.c;
        sk5[] sk5VarArr = pk5.STORAGE.a;
        int length = sk5VarArr.length;
        int i2 = 0;
        while (true) {
            bool = null;
            if (i2 >= length) {
                string = null;
                break;
            }
            String str = sk5VarArr[i2].a;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if ((string.equals("granted") ? Boolean.TRUE : string.equals("denied") ? Boolean.FALSE : null) == null) {
                    break;
                }
            }
            i2++;
        }
        if (string != null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.l.c(string, "Ignoring invalid consent setting");
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.l.b("Valid consent values are 'granted', 'denied'");
        }
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        boolean zV = ci5Var.v();
        tk5 tk5VarB = tk5.b(i, bundle);
        Iterator it = tk5VarB.a.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ok5Var = ok5.b;
            if (!zHasNext) {
                break;
            } else if (((ok5) it.next()) != ok5Var) {
                L(tk5VarB, zV);
                break;
            }
        }
        y45 y45VarC = y45.c(i, bundle);
        Iterator it2 = y45VarC.e.values().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (((ok5) it2.next()) != ok5Var) {
                K(y45VarC, zV);
                break;
            }
        }
        if (bundle != null) {
            int iOrdinal = tk5.d(bundle.getString("ad_personalization")).ordinal();
            if (iOrdinal == 2) {
                bool = Boolean.FALSE;
            } else if (iOrdinal == 3) {
                bool = Boolean.TRUE;
            }
        }
        if (bool != null) {
            String str2 = i == -30 ? "tcf" : "app";
            if (zV) {
                A(j, bool.toString(), str2, "allow_personalized_ads");
            } else {
                z(str2, "allow_personalized_ads", bool.toString(), false, j);
            }
        }
    }

    public final void K(y45 y45Var, boolean z) throws Throwable {
        t91 t91Var = new t91(25, this, y45Var, false);
        if (z) {
            p();
            t91Var.run();
        } else {
            ci5 ci5Var = ((ji5) this.b).g;
            ji5.l(ci5Var);
            ci5Var.y(t91Var);
        }
    }

    public final void L(tk5 tk5Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        tk5 tk5Var2;
        q();
        int i = tk5Var.b;
        if (i != -10) {
            ok5 ok5Var = (ok5) tk5Var.a.get(sk5.b);
            if (ok5Var == null) {
                ok5Var = ok5.b;
            }
            ok5 ok5Var2 = ok5.b;
            if (ok5Var == ok5Var2) {
                ok5 ok5Var3 = (ok5) tk5Var.a.get(sk5.c);
                if (ok5Var3 == null) {
                    ok5Var3 = ok5Var2;
                }
                if (ok5Var3 == ok5Var2) {
                    if5 if5Var = ((ji5) this.b).f;
                    ji5.l(if5Var);
                    if5Var.l.b("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.i) {
            try {
                z2 = false;
                if (tk5.l(i, this.p.b)) {
                    tk5 tk5Var3 = this.p;
                    EnumMap enumMap = tk5Var.a;
                    sk5[] sk5VarArr = (sk5[]) enumMap.keySet().toArray(new sk5[0]);
                    int length = sk5VarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z3 = false;
                            break;
                        }
                        sk5 sk5Var = sk5VarArr[i2];
                        ok5 ok5Var4 = (ok5) enumMap.get(sk5Var);
                        ok5 ok5Var5 = (ok5) tk5Var3.a.get(sk5Var);
                        ok5 ok5Var6 = ok5.d;
                        if (ok5Var4 == ok5Var6 && ok5Var5 != ok5Var6) {
                            z3 = true;
                            break;
                        }
                        i2++;
                    }
                    sk5 sk5Var2 = sk5.c;
                    if (tk5Var.i(sk5Var2) && !this.p.i(sk5Var2)) {
                        z2 = true;
                    }
                    tk5Var = tk5Var.k(this.p);
                    this.p = tk5Var;
                    z4 = z2;
                    z2 = true;
                } else {
                    z3 = false;
                    z4 = false;
                }
                tk5Var2 = tk5Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            if5 if5Var2 = ((ji5) this.b).f;
            ji5.l(if5Var2);
            if5Var2.m.c(tk5Var2, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.q.getAndIncrement();
        if (z3) {
            this.h.set(null);
            kn5 kn5Var = new kn5(this, tk5Var2, andIncrement, z4, 0);
            if (z) {
                p();
                kn5Var.run();
                return;
            } else {
                ci5 ci5Var = ((ji5) this.b).g;
                ji5.l(ci5Var);
                ci5Var.A(kn5Var);
                return;
            }
        }
        kn5 kn5Var2 = new kn5(this, tk5Var2, andIncrement, z4, 1);
        if (z) {
            p();
            kn5Var2.run();
        } else if (i == 30 || i == -10) {
            ci5 ci5Var2 = ((ji5) this.b).g;
            ji5.l(ci5Var2);
            ci5Var2.A(kn5Var2);
        } else {
            ci5 ci5Var3 = ((ji5) this.b).g;
            ji5.l(ci5Var3);
            ci5Var3.y(kn5Var2);
        }
    }

    public final void M() {
        ov5.a();
        ji5 ji5Var = (ji5) this.b;
        u35 u35Var = ji5Var.d;
        ci5 ci5Var = ji5Var.g;
        if5 if5Var = ji5Var.f;
        if (u35Var.z(null, nd5.Q0)) {
            ji5.l(ci5Var);
            if (ci5Var.v()) {
                ji5.l(if5Var);
                if5Var.g.b("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (p14.c()) {
                ji5.l(if5Var);
                if5Var.g.b("Cannot get trigger URIs from main thread");
                return;
            }
            q();
            ji5.l(if5Var);
            if5Var.o.b("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            ji5.l(ci5Var);
            ci5Var.z(atomicReference, 10000L, "get trigger URIs", new an5(this, atomicReference, 2, false));
            List list = (List) atomicReference.get();
            if (list == null) {
                ji5.l(if5Var);
                if5Var.i.b("Timed out waiting for get trigger URIs");
            } else {
                ji5.l(ci5Var);
                ci5Var.y(new q85(27, this, list));
            }
        }
    }

    public final PriorityQueue N() {
        if (this.n == null) {
            this.n = new PriorityQueue(Comparator.comparing(xn5.a, w41.i));
        }
        return this.n;
    }

    public final void O() {
        is5 is5Var;
        p();
        int i = 0;
        this.o = false;
        if (N().isEmpty() || this.j || (is5Var = (is5) N().poll()) == null) {
            return;
        }
        ji5 ji5Var = (ji5) this.b;
        iu5 iu5Var = ji5Var.i;
        ji5.j(iu5Var);
        x52 x52VarJ = iu5Var.J();
        if (x52VarJ != null) {
            this.j = true;
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            sb0 sb0Var = if5Var.o;
            String str = is5Var.f;
            sb0Var.c(str, "Registering trigger URI");
            my1 my1VarE = x52VarJ.e(Uri.parse(str));
            if (my1VarE != null) {
                my1VarE.a(new t91(i, my1VarE, new ol5(this, is5Var)), new jg4(1, this));
            } else {
                this.j = false;
                N().add(is5Var);
            }
        }
    }

    @Override // defpackage.vd5
    public final boolean s() {
        return false;
    }

    public final void t(tk5 tk5Var) {
        p();
        boolean z = (tk5Var.i(sk5.c) && tk5Var.i(sk5.b)) || ((ji5) this.b).o().y();
        ji5 ji5Var = (ji5) this.b;
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        ci5Var.p();
        if (z != ji5Var.z) {
            ci5 ci5Var2 = ji5Var.g;
            ji5.l(ci5Var2);
            ci5Var2.p();
            ji5Var.z = z;
            ug5 ug5Var = ((ji5) this.b).e;
            ji5.j(ug5Var);
            ug5Var.p();
            Boolean boolValueOf = ug5Var.t().contains("measurement_enabled_from_api") ? Boolean.valueOf(ug5Var.t().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                G(Boolean.valueOf(z), false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (r14 > 500) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
    
        if (r3 > 500) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(java.lang.String r13, java.lang.String r14, android.os.Bundle r15, boolean r16, boolean r17, long r18) {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do5.u(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    public final void v() throws Throwable {
        if5 if5Var;
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        ds5 ds5Var;
        ds5 ds5Var2;
        do5 do5Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        String str2;
        bn5 bn5Var;
        t43 t43VarB;
        p();
        ji5 ji5Var = (ji5) this.b;
        if5 if5Var2 = ji5Var.f;
        ke1 ke1Var = ji5Var.k;
        ji5.l(if5Var2);
        if5Var2.n.b("Handle tcf update.");
        ug5 ug5Var = ji5Var.e;
        ji5.j(ug5Var);
        SharedPreferences sharedPreferencesU = ug5Var.u();
        HashMap map = new HashMap();
        ld5 ld5Var = nd5.Z0;
        int i12 = 2;
        int i13 = 1;
        if (((Boolean) ld5Var.a(null)).booleanValue()) {
            o43 o43Var = gs5.a;
            zm5 zm5Var = zm5.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            if5Var = if5Var2;
            fs5 fs5Var = fs5.a;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(zm5Var, fs5Var);
            zm5 zm5Var2 = zm5.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
            fs5 fs5Var2 = fs5.b;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry2 = new AbstractMap.SimpleImmutableEntry(zm5Var2, fs5Var2);
            zm5 zm5Var3 = zm5.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry3 = new AbstractMap.SimpleImmutableEntry(zm5Var3, fs5Var);
            zm5 zm5Var4 = zm5.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry4 = new AbstractMap.SimpleImmutableEntry(zm5Var4, fs5Var);
            zm5 zm5Var5 = zm5.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
            List listAsList = Arrays.asList(simpleImmutableEntry, simpleImmutableEntry2, simpleImmutableEntry3, simpleImmutableEntry4, new AbstractMap.SimpleImmutableEntry(zm5Var5, fs5Var2), new AbstractMap.SimpleImmutableEntry(zm5.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, fs5Var2), new AbstractMap.SimpleImmutableEntry(zm5.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, fs5Var2));
            ve veVar = new ve(listAsList instanceof Collection ? listAsList.size() : 4);
            veVar.n(listAsList);
            t43 t43VarB2 = veVar.b();
            int i14 = uj1.c;
            vj1 vj1Var = new vj1("CH");
            char[] cArr = new char[5];
            boolean zContains = sharedPreferencesU.contains("IABTCF_TCString");
            try {
                i5 = sharedPreferencesU.getInt("IABTCF_CmpSdkID", -1);
            } catch (ClassCastException unused) {
                i5 = -1;
            }
            try {
                i6 = sharedPreferencesU.getInt("IABTCF_PolicyVersion", -1);
            } catch (ClassCastException unused2) {
                i6 = -1;
            }
            try {
                i7 = sharedPreferencesU.getInt("IABTCF_gdprApplies", -1);
            } catch (ClassCastException unused3) {
                i7 = -1;
            }
            int i15 = i6;
            try {
                i8 = sharedPreferencesU.getInt("IABTCF_PurposeOneTreatment", -1);
            } catch (ClassCastException unused4) {
                i8 = -1;
            }
            try {
                i9 = sharedPreferencesU.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
            } catch (ClassCastException unused5) {
                i9 = -1;
            }
            String strA = gs5.a(sharedPreferencesU, "IABTCF_PublisherCC");
            int i16 = i5;
            ve veVar2 = new ve(4);
            r43 r43Var = t43VarB2.b;
            if (r43Var == null) {
                str2 = strA;
                i10 = i8;
                i11 = i9;
                r43 r43Var2 = new r43(t43VarB2, new s43(t43VarB2.e, 0, t43VarB2.f));
                t43VarB2.b = r43Var2;
                r43Var = r43Var2;
            } else {
                i10 = i8;
                i11 = i9;
                str2 = strA;
            }
            g54 it = r43Var.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                bn5Var = bn5.PURPOSE_RESTRICTION_UNDEFINED;
                if (!zHasNext) {
                    break;
                }
                zm5 zm5Var6 = (zm5) it.next();
                int iF = zm5Var6.f();
                g54 g54Var = it;
                t43 t43Var = t43VarB2;
                StringBuilder sb = new StringBuilder(String.valueOf(iF).length() + 28);
                sb.append("IABTCF_PublisherRestrictions");
                sb.append(iF);
                String strA2 = gs5.a(sharedPreferencesU, sb.toString());
                if (!TextUtils.isEmpty(strA2) && strA2.length() >= 755) {
                    int iDigit = Character.digit(strA2.charAt(754), 10);
                    bn5 bn5Var2 = bn5.PURPOSE_RESTRICTION_NOT_ALLOWED;
                    if (iDigit < 0 || iDigit > bn5.values().length || iDigit == 0) {
                        bn5Var = bn5Var2;
                    } else if (iDigit == i13) {
                        bn5Var = bn5.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    } else if (iDigit == i12) {
                        bn5Var = bn5.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                    }
                }
                veVar2.m(zm5Var6, bn5Var);
                it = g54Var;
                t43VarB2 = t43Var;
                i12 = 2;
                i13 = 1;
            }
            t43 t43Var2 = t43VarB2;
            t43 t43VarB3 = veVar2.b();
            String strA3 = gs5.a(sharedPreferencesU, "IABTCF_PurposeConsents");
            String strA4 = gs5.a(sharedPreferencesU, "IABTCF_VendorConsents");
            boolean z = !TextUtils.isEmpty(strA4) && strA4.length() >= 755 && strA4.charAt(754) == '1';
            String strA5 = gs5.a(sharedPreferencesU, "IABTCF_PurposeLegitimateInterests");
            String strA6 = gs5.a(sharedPreferencesU, "IABTCF_VendorLegitimateInterests");
            boolean z2 = !TextUtils.isEmpty(strA6) && strA6.length() >= 755 && strA6.charAt(754) == '1';
            cArr[0] = '2';
            if (zContains) {
                bn5 bn5Var3 = (bn5) t43VarB3.get(zm5Var);
                bn5 bn5Var4 = (bn5) t43VarB3.get(zm5Var3);
                bn5 bn5Var5 = (bn5) t43VarB3.get(zm5Var4);
                bn5 bn5Var6 = (bn5) t43VarB3.get(zm5Var5);
                ve veVar3 = new ve(4);
                veVar3.m("Version", "2");
                boolean z3 = z;
                veVar3.m("VendorConsent", true != z ? "0" : "1");
                boolean z4 = z2;
                veVar3.m("VendorLegitimateInterest", true != z2 ? "0" : "1");
                veVar3.m("gdprApplies", i7 != 1 ? "0" : "1");
                int i17 = i11;
                veVar3.m("EnableAdvertiserConsentMode", i17 != 1 ? "0" : "1");
                veVar3.m("PolicyVersion", String.valueOf(i15));
                veVar3.m("CmpSdkID", String.valueOf(i16));
                int i18 = i10;
                veVar3.m("PurposeOneTreatment", i18 != 1 ? "0" : "1");
                String str3 = str2;
                veVar3.m("PublisherCC", str3);
                veVar3.m("PublisherRestrictions1", String.valueOf(bn5Var3 != null ? bn5Var3.f() : bn5Var.f()));
                veVar3.m("PublisherRestrictions3", String.valueOf(bn5Var4 != null ? bn5Var4.f() : bn5Var.f()));
                veVar3.m("PublisherRestrictions4", String.valueOf(bn5Var5 != null ? bn5Var5.f() : bn5Var.f()));
                veVar3.m("PublisherRestrictions7", String.valueOf(bn5Var6 != null ? bn5Var6.f() : bn5Var.f()));
                veVar3.n(t43.b(4, new Object[]{"Purpose1", gs5.d(zm5Var, strA3, strA5), "Purpose3", gs5.d(zm5Var3, strA3, strA5), "Purpose4", gs5.d(zm5Var4, strA3, strA5), "Purpose7", gs5.d(zm5Var5, strA3, strA5)}, null).entrySet());
                int i19 = i7;
                veVar3.n(t43.b(5, new Object[]{"AuthorizePurpose1", true != gs5.b(zm5Var, t43Var2, t43VarB3, vj1Var, cArr, i17, i19, i18, str3, strA3, strA5, z3, z4) ? "0" : "1", "AuthorizePurpose3", true != gs5.b(zm5Var3, t43Var2, t43VarB3, vj1Var, cArr, i17, i19, i18, str3, strA3, strA5, z3, z4) ? "0" : "1", "AuthorizePurpose4", true != gs5.b(zm5Var4, t43Var2, t43VarB3, vj1Var, cArr, i17, i19, i18, str3, strA3, strA5, z3, z4) ? "0" : "1", "AuthorizePurpose7", true != gs5.b(zm5Var5, t43Var2, t43VarB3, vj1Var, cArr, i17, i19, i18, str3, strA3, strA5, z3, z4) ? "0" : "1", "PurposeDiagnostics", new String(cArr)}, null).entrySet());
                t43VarB = veVar3.b();
            } else {
                t43VarB = t43.g;
            }
            ds5Var = new ds5(t43VarB);
            str = "";
        } else {
            if5Var = if5Var2;
            String strA7 = gs5.a(sharedPreferencesU, "IABTCF_VendorConsents");
            str = "";
            if (!str.equals(strA7) && strA7.length() > 754) {
                map.put("GoogleConsent", String.valueOf(strA7.charAt(754)));
            }
            try {
                i = sharedPreferencesU.getInt("IABTCF_gdprApplies", -1);
            } catch (ClassCastException unused6) {
                i = -1;
            }
            if (i != -1) {
                map.put("gdprApplies", String.valueOf(i));
            }
            try {
                i2 = sharedPreferencesU.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
            } catch (ClassCastException unused7) {
                i2 = -1;
            }
            if (i2 != -1) {
                map.put("EnableAdvertiserConsentMode", String.valueOf(i2));
            }
            try {
                i3 = sharedPreferencesU.getInt("IABTCF_PolicyVersion", -1);
            } catch (ClassCastException unused8) {
                i3 = -1;
            }
            if (i3 != -1) {
                map.put("PolicyVersion", String.valueOf(i3));
            }
            String strA8 = gs5.a(sharedPreferencesU, "IABTCF_PurposeConsents");
            if (!str.equals(strA8)) {
                map.put("PurposeConsents", strA8);
            }
            try {
                i4 = sharedPreferencesU.getInt("IABTCF_CmpSdkID", -1);
            } catch (ClassCastException unused9) {
                i4 = -1;
            }
            if (i4 != -1) {
                map.put("CmpSdkID", String.valueOf(i4));
            }
            ds5Var = new ds5(map);
        }
        ji5.l(if5Var);
        if5 if5Var3 = if5Var;
        sb0 sb0Var = if5Var3.o;
        sb0Var.c(ds5Var, "Tcf preferences read");
        if (!ji5Var.d.z(null, ld5Var)) {
            if (ug5Var.x(ds5Var)) {
                Bundle bundleB = ds5Var.b();
                ji5.l(if5Var3);
                sb0Var.c(bundleB, "Consent generated from Tcf");
                if (bundleB != Bundle.EMPTY) {
                    ke1Var.getClass();
                    J(bundleB, -30, System.currentTimeMillis());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", ds5Var.c());
                w("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        ug5Var.p();
        String string = ug5Var.t().getString("stored_tcf_param", str);
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            ds5Var2 = new ds5(map2);
        } else {
            for (String str4 : string.split(";")) {
                String[] strArrSplit = str4.split("=");
                if (strArrSplit.length >= 2 && gs5.a.contains(strArrSplit[0])) {
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            ds5Var2 = new ds5(map2);
        }
        if (ug5Var.x(ds5Var)) {
            Bundle bundleB2 = ds5Var.b();
            ji5.l(if5Var3);
            sb0Var.c(bundleB2, "Consent generated from Tcf");
            if (bundleB2 != Bundle.EMPTY) {
                ke1Var.getClass();
                do5Var = this;
                do5Var.J(bundleB2, -30, System.currentTimeMillis());
            } else {
                do5Var = this;
            }
            Bundle bundle2 = new Bundle();
            HashMap map3 = ds5Var2.a;
            String str5 = (map3.isEmpty() || ((String) map3.get("Version")) != null) ? "0" : "1";
            Bundle bundleB3 = ds5Var.b();
            Bundle bundleB4 = ds5Var2.b();
            bundle2.putString("_tcfm", str5.concat((bundleB3.size() == bundleB4.size() && Objects.equals(bundleB3.getString("ad_storage"), bundleB4.getString("ad_storage")) && Objects.equals(bundleB3.getString("ad_personalization"), bundleB4.getString("ad_personalization")) && Objects.equals(bundleB3.getString("ad_user_data"), bundleB4.getString("ad_user_data"))) ? "0" : "1"));
            String str6 = (String) ds5Var.a.get("PurposeDiagnostics");
            if (TextUtils.isEmpty(str6)) {
                str6 = "200000";
            }
            bundle2.putString("_tcfd2", str6);
            bundle2.putString("_tcfd", ds5Var.c());
            do5Var.w("auto", "_tcf", bundle2);
        }
    }

    public final void w(String str, String str2, Bundle bundle) {
        p();
        ((ji5) this.b).k.getClass();
        x(str, str2, bundle, System.currentTimeMillis());
    }

    public final void x(String str, String str2, Bundle bundle, long j) {
        p();
        boolean z = true;
        if (this.e != null && !iu5.N(str2)) {
            z = false;
        }
        y(str, str2, j, bundle, true, z, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(java.lang.String r29, java.lang.String r30, long r31, android.os.Bundle r33, boolean r34, boolean r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 1235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do5.y(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(java.lang.String r12, java.lang.String r13, java.lang.Object r14, boolean r15, long r16) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do5.z(java.lang.String, java.lang.String, java.lang.Object, boolean, long):void");
    }
}
