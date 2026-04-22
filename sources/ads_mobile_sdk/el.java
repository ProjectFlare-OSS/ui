package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import defpackage.a44;
import defpackage.bs3;
import defpackage.cx4;
import defpackage.dm4;
import defpackage.dw0;
import defpackage.fo4;
import defpackage.hv4;
import defpackage.q81;
import defpackage.tu4;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class el implements cx4 {
    public final Context b;
    public final ll0 c;
    public final en2 d;
    public final pg e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public defpackage.fq1 h;
    public final AtomicReference i;
    public final AtomicReference j;
    public final AtomicReference k;
    public final AtomicReference l;
    public final AtomicBoolean m;
    public boolean n;
    public boolean o;
    public boolean p;

    public el(Context context, ll0 ll0Var, en2 en2Var, pg pgVar) {
        context.getClass();
        ll0Var.getClass();
        en2Var.getClass();
        pgVar.getClass();
        this.b = context;
        this.c = ll0Var;
        this.d = en2Var;
        this.e = pgVar;
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        fo4 fo4VarV = jw.v();
        fo4VarV.getClass();
        this.i = new AtomicReference(new lw(fo4VarV).a());
        hv4 hv4VarR = u22.r();
        hv4VarR.getClass();
        this.j = new AtomicReference(new w22(hv4VarR).a());
        dm4 dm4VarR = g52.r();
        dm4VarR.getClass();
        this.k = new AtomicReference(new i52(dm4VarR).a());
        this.l = new AtomicReference(dw0.a);
        this.m = new AtomicBoolean(false);
    }

    public final void a() {
        jw jwVar = (jw) this.i.get();
        if (jwVar.t().p() > 0 && jwVar.u().p() > 0) {
            Map mapO = jwVar.o();
            mapO.getClass();
            if (!mapO.isEmpty()) {
                this.j.set(jwVar.t());
                this.k.set(jwVar.u());
                this.l.set(jwVar.o());
                this.m.set(true);
                return;
            }
        }
        String str = (String) b("test_pattern_matching_flag", al.a);
        if (str == null) {
            str = "";
        }
        String str2 = (String) b("test_preprocessing_flag", bl.a);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) b("test_concatenated_signals_flag", zk.a);
        String str4 = str3 != null ? str3 : "";
        if (bs3.U(str) || bs3.U(str2) || bs3.U(str4)) {
            return;
        }
        this.j.set(u22.a(Base64.decode(str, 0)));
        this.k.set(g52.a(Base64.decode(str2, 0)));
        AtomicReference atomicReference = this.l;
        defpackage.jx1 jx1Var = ((defpackage.fq1) new com.google.gson.a().d(str4, new a44(defpackage.fq1.class))).a;
        jx1Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(defpackage.y32.L(jx1Var.d));
        for (Map.Entry entry : jx1Var.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((defpackage.xp1) entry.getValue()).p().s());
        }
        atomicReference.set(linkedHashMap);
        this.m.set(true);
    }

    public final void b() {
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("GoogleMobileAds", 0);
        if (!defpackage.um1.d(b("gads:initialize_webview_before_dagger", cl.a), Boolean.TRUE)) {
            sharedPreferences.getClass();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove("early_webview_init_count");
            editorEdit.apply();
            return;
        }
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        Integer num = (Integer) b("gads:initialize_webview_before_dagger:count", dl.a);
        editorEdit2.putInt("early_webview_init_count", num != null ? num.intValue() : 5);
        editorEdit2.apply();
    }

    public final Object b(String str, q81 q81Var) {
        str.getClass();
        q81Var.getClass();
        try {
            defpackage.fq1 fq1Var = this.h;
            if (fq1Var != null) {
                defpackage.xp1 xp1VarA = fq1Var.A(str);
                xp1VarA.getClass();
                return q81Var.invoke(xp1VarA);
            }
            defpackage.um1.w("flagJson");
            throw null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c7 A[EDGE_INSN: B:26:0x00c7->B:19:0x00c7 BREAK  A[LOOP:0: B:3:0x0086->B:28:0x0086], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(ads_mobile_sdk.el r13, android.app.ActivityManager r14, defpackage.fq1 r15) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.el.a(ads_mobile_sdk.el, android.app.ActivityManager, fq1):boolean");
    }

    public final Object a(String str, q81 q81Var) {
        tu4 tu4Var;
        str.getClass();
        q81Var.getClass();
        if (!this.f.get()) {
            fp0.b("Flags have not been initialized!", null);
            IllegalStateException illegalStateException = new IllegalStateException("Flags have not been initialized!");
            illegalStateException.printStackTrace();
            vn vnVar = un.a;
            if (vnVar != vn.DEVELOPMENT && vnVar != vn.INTEGRATION_TEST) {
                if (vnVar == vn.PRODUCTION && (tu4Var = q23.a) != null) {
                    ((w23) tu4Var).a("Flags have not been initialized!", illegalStateException);
                }
            } else {
                throw illegalStateException;
            }
        }
        return b(str, q81Var);
    }

    public static Object a(defpackage.fq1 fq1Var, String str, Object obj, q81 q81Var) {
        try {
            defpackage.xp1 xp1VarA = fq1Var.A(str);
            xp1VarA.getClass();
            return q81Var.invoke(xp1VarA);
        } catch (Exception unused) {
            return obj;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x009a, code lost:
    
        if (r8 != r7) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.el r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof ads_mobile_sdk.uk
            if (r0 == 0) goto L16
            r0 = r9
            ads_mobile_sdk.uk r0 = (ads_mobile_sdk.uk) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.d = r1
            goto L1b
        L16:
            ads_mobile_sdk.uk r0 = new ads_mobile_sdk.uk
            r0.<init>(r8, r9)
        L1b:
            java.lang.Object r9 = r0.b
            int r1 = r0.d
            r2 = 3
            r3 = 2
            y44 r4 = defpackage.y44.a
            r5 = 0
            r6 = 1
            lf0 r7 = defpackage.lf0.a
            if (r1 == 0) goto L46
            if (r1 == r6) goto L40
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L34
            defpackage.wx4.L(r9)
            goto L9d
        L34:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r5
        L3a:
            ads_mobile_sdk.el r8 = r0.a
            defpackage.wx4.L(r9)
            goto L71
        L40:
            ads_mobile_sdk.el r8 = r0.a
            defpackage.wx4.L(r9)
            goto L5f
        L46:
            defpackage.wx4.L(r9)
            r8.o = r6
            fq1 r9 = new fq1
            r9.<init>()
            r8.h = r9
            ads_mobile_sdk.ll0 r9 = r8.c
            r0.a = r8
            r0.d = r6
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r7) goto L5f
            goto L9c
        L5f:
            ads_mobile_sdk.en2 r9 = r8.d
            r0.a = r8
            r0.d = r3
            r9.getClass()
            java.lang.String r1 = ""
            java.lang.Object r9 = ads_mobile_sdk.en2.a(r9, r1, r0)
            if (r9 != r7) goto L71
            goto L9c
        L71:
            ads_mobile_sdk.pg r8 = r8.e
            r0.a = r5
            r0.d = r2
            r8.getClass()
            ads_mobile_sdk.mg r9 = ads_mobile_sdk.mg.x()
            r9.getClass()
            xk4 r8 = r8.a
            java.lang.Object r8 = r8.get()
            kk0 r8 = (defpackage.kk0) r8
            ads_mobile_sdk.og r1 = new ads_mobile_sdk.og
            r1.<init>(r9, r5)
            java.lang.Object r8 = r8.a(r1, r0)
            if (r8 != r7) goto L95
            goto L96
        L95:
            r8 = r4
        L96:
            if (r8 != r7) goto L99
            goto L9a
        L99:
            r8 = r4
        L9a:
            if (r8 != r7) goto L9d
        L9c:
            return r7
        L9d:
            java.lang.String r8 = "Flags were reset because too many sessions have passed without updating flags"
            r9 = 6
            ads_mobile_sdk.r33.a(r8, r5, r9)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.el.a(ads_mobile_sdk.el, ee0):java.lang.Object");
    }
}
