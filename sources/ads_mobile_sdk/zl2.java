package ads_mobile_sdk;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.bj4;
import defpackage.dw0;
import defpackage.dy4;
import defpackage.fi4;
import defpackage.lt4;
import defpackage.rp4;
import defpackage.vl4;
import defpackage.y44;
import defpackage.yc2;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zl2 implements lt4, rp4 {
    public final vl4 a;
    public final rh2 b;
    public final cm0 c;
    public final vl2 d;
    public final yc2 e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;
    public final fi4 i;
    public final LinkedHashMap j;

    public zl2(String str, h1 h1Var, dr0 dr0Var, vl4 vl4Var, rh2 rh2Var, cm0 cm0Var) {
        String str2;
        str.getClass();
        h1Var.getClass();
        dr0Var.getClass();
        vl4Var.getClass();
        rh2Var.getClass();
        cm0Var.getClass();
        this.a = vl4Var;
        this.b = rh2Var;
        this.c = cm0Var;
        vl2 vl2Var = h1Var.l0;
        this.d = vl2Var;
        this.e = defpackage.ll0.a();
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        fi4 fi4VarO = p30.o();
        fi4VarO.b();
        p30 p30Var = (p30) fi4VarO.b;
        p30Var.getClass();
        p30Var.type_ = 8;
        p30Var.bitField0_ |= 1;
        tz0 tz0Var = h1Var.H;
        String str3 = "";
        String str4 = (tz0Var == null || (str4 = tz0Var.b) == null) ? "" : str4;
        fi4VarO.b();
        p30 p30Var2 = (p30) fi4VarO.b;
        p30Var2.getClass();
        p30Var2.bitField0_ |= 4;
        p30Var2.url_ = str4;
        tz0 tz0Var2 = h1Var.H;
        if (tz0Var2 != null && (str2 = tz0Var2.b) != null) {
            str3 = str2;
        }
        fi4VarO.b();
        p30 p30Var3 = (p30) fi4VarO.b;
        p30Var3.getClass();
        p30Var3.bitField0_ |= 8;
        p30Var3.pageUrl_ = str3;
        bj4 bj4VarO = c10.o();
        bj4VarO.getClass();
        jr jrVar = new jr(bj4VarO);
        jrVar.a(vl2Var.a);
        c10 c10VarA = jrVar.a();
        fi4VarO.b();
        p30 p30Var4 = (p30) fi4VarO.b;
        p30Var4.getClass();
        p30Var4.creativeProperties_ = c10VarA;
        p30Var4.bitField0_ |= 32;
        dy4 dy4VarO = y20.o();
        dy4VarO.getClass();
        lr lrVar = new lr(dy4VarO);
        lrVar.a(str);
        lrVar.a(dr0Var.c());
        y20 y20VarA = lrVar.a();
        fi4VarO.b();
        p30 p30Var5 = (p30) fi4VarO.b;
        p30Var5.getClass();
        p30Var5.clientProperties_ = y20VarA;
        p30Var5.bitField0_ |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
        this.i = fi4VarO;
        this.j = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.zl2 r10, java.lang.String r11, ads_mobile_sdk.u20 r12, java.util.Map r13, defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zl2.a(ads_mobile_sdk.zl2, java.lang.String, ads_mobile_sdk.u20, java.util.Map, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zl2.b(ee0):java.lang.Object");
    }

    public final Object b(String str, defpackage.ee0 ee0Var) {
        fp0.b("Blocked click action", null);
        this.h.set(true);
        Object objA = a(this, str, u20.AD_RESOURCE_AUTO_CLICK_DESTINATION, ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    public static Object a(zl2 zl2Var, String str, u20 u20Var, defpackage.ee0 ee0Var) {
        zl2Var.getClass();
        return a(zl2Var, str, u20Var, dw0.a, ee0Var);
    }

    @Override // defpackage.lt4
    public final Object a(defpackage.ee0 ee0Var) throws Throwable {
        Object objB = b(ee0Var);
        return objB == defpackage.lf0.a ? objB : y44.a;
    }

    public final Object a(String str, l02 l02Var) {
        return a(this, str, l02Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.zl2 r4, java.lang.String r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof ads_mobile_sdk.yl2
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.yl2 r0 = (ads_mobile_sdk.yl2) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.yl2 r0 = new ads_mobile_sdk.yl2
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.c
            java.lang.String r5 = r0.b
            ads_mobile_sdk.zl2 r0 = r0.a
            defpackage.wx4.L(r6)
            goto L4a
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r6)
            yc2 r6 = r4.e
            r0.a = r4
            r0.b = r5
            r0.c = r6
            r0.f = r2
            java.lang.Object r0 = r6.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L48
            return r1
        L48:
            r0 = r4
            r4 = r6
        L4a:
            fi4 r6 = r0.i     // Catch: java.lang.Throwable -> L6b
            r6.b()     // Catch: java.lang.Throwable -> L6b
            ads_mobile_sdk.ro0 r6 = r6.b     // Catch: java.lang.Throwable -> L6b
            ads_mobile_sdk.p30 r6 = (ads_mobile_sdk.p30) r6     // Catch: java.lang.Throwable -> L6b
            r6.getClass()     // Catch: java.lang.Throwable -> L6b
            r5.getClass()     // Catch: java.lang.Throwable -> L6b
            int r0 = ads_mobile_sdk.p30.o(r6)     // Catch: java.lang.Throwable -> L6b
            r0 = r0 | 64
            ads_mobile_sdk.p30.q(r6, r0)     // Catch: java.lang.Throwable -> L6b
            ads_mobile_sdk.p30.r(r6, r5)     // Catch: java.lang.Throwable -> L6b
            r4.c(r3)
            y44 r4 = defpackage.y44.a
            return r4
        L6b:
            r5 = move-exception
            r4.c(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zl2.a(ads_mobile_sdk.zl2, java.lang.String, ee0):java.lang.Object");
    }

    public final boolean a() {
        rh2 rh2Var;
        cm0 cm0Var = this.c;
        cm0Var.getClass();
        return (!((Boolean) cm0Var.a("gads:native_click_protection:enabled", Boolean.FALSE, vl.b)).booleanValue() && ((rh2Var = this.b) == rh2.i || rh2Var == rh2.g)) || !this.d.d || this.g.get();
    }
}
