package ads_mobile_sdk;

import android.net.Uri;
import android.os.SystemClock;
import defpackage.cw4;
import defpackage.is3;
import defpackage.lt4;
import defpackage.mr4;
import defpackage.nq4;
import defpackage.nv4;
import defpackage.y44;
import defpackage.y73;
import defpackage.yg3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f43 implements lt4, nq4 {
    public final kk2 a;
    public final oe1 b;
    public final g6 c;
    public final ki2 d;
    public final Optional e;
    public final co2 f;
    public final h1 g;
    public final e33 h;
    public final int i;
    public final mr4 j;
    public final zn2 k;
    public final ui0 l;
    public final t32 m;
    public final nv4 n;
    public final th o;
    public final Set p;
    public final cm0 q;
    public final zk1 r;

    public f43(kk2 kk2Var, oe1 oe1Var, g6 g6Var, ki2 ki2Var, Optional optional, co2 co2Var, h1 h1Var, e33 e33Var, int i, mr4 mr4Var, zn2 zn2Var, ui0 ui0Var, t32 t32Var, cw4 cw4Var, th thVar, Set set, cm0 cm0Var) {
        kk2Var.getClass();
        oe1Var.getClass();
        g6Var.getClass();
        ki2Var.getClass();
        optional.getClass();
        co2Var.getClass();
        h1Var.getClass();
        e33Var.getClass();
        mr4Var.getClass();
        zn2Var.getClass();
        ui0Var.getClass();
        t32Var.getClass();
        cw4Var.getClass();
        thVar.getClass();
        set.getClass();
        cm0Var.getClass();
        this.a = kk2Var;
        this.b = oe1Var;
        this.c = g6Var;
        this.d = ki2Var;
        this.e = optional;
        this.f = co2Var;
        this.g = h1Var;
        this.h = e33Var;
        this.i = i;
        this.j = mr4Var;
        this.k = zn2Var;
        this.l = ui0Var;
        this.m = t32Var;
        this.n = cw4Var;
        this.o = thVar;
        this.p = set;
        this.q = cm0Var;
        this.r = new zk1(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // defpackage.lt4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.m81 r14, defpackage.ee0 r15) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r15 instanceof ads_mobile_sdk.z33
            if (r0 == 0) goto L14
            r0 = r15
            ads_mobile_sdk.z33 r0 = (ads_mobile_sdk.z33) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.d = r1
        L12:
            r11 = r0
            goto L1a
        L14:
            ads_mobile_sdk.z33 r0 = new ads_mobile_sdk.z33
            r0.<init>(r13, r15)
            goto L12
        L1a:
            java.lang.Object r15 = r11.b
            int r0 = r11.d
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L31
            if (r0 != r2) goto L2b
            ads_mobile_sdk.f43 r13 = r11.a
            defpackage.wx4.L(r15)
            goto Lb0
        L2b:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r13)
            return r1
        L31:
            defpackage.wx4.L(r15)
            r14.getClass()
            int r14 = r14.k
            if (r14 == r2) goto L4b
            r15 = 2
            if (r14 == r15) goto L49
            r15 = 3
            if (r14 == r15) goto L4c
            r15 = 4
            if (r14 == r15) goto L4c
            r15 = 5
            if (r14 != r15) goto L48
            goto L4c
        L48:
            throw r1
        L49:
            r15 = r2
            goto L4c
        L4b:
            r15 = 0
        L4c:
            ads_mobile_sdk.h1 r14 = r13.g
            java.util.List r14 = r14.V
            r0 = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r1 = 10
            int r1 = defpackage.m50.E(r14, r1)
            r2.<init>(r1)
            java.util.Iterator r14 = r14.iterator()
        L60:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto L8f
            java.lang.Object r1 = r14.next()
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.String r1 = r1.toString()
            r1.getClass()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "2."
            r3.<init>(r4)
            r3.append(r15)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "@gw_mpe@"
            java.lang.String r1 = defpackage.is3.I(r1, r4, r3)
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r2.add(r1)
            goto L60
        L8f:
            ads_mobile_sdk.oe1 r1 = r13.b
            ads_mobile_sdk.co2 r3 = r13.f
            ads_mobile_sdk.h1 r4 = r13.g
            int r14 = r13.i
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r14)
            r11.a = r13
            r11.d = r0
            r10 = 0
            r12 = 496(0x1f0, float:6.95E-43)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.Object r15 = ads_mobile_sdk.oe1.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            lf0 r14 = defpackage.lf0.a
            if (r15 != r14) goto Lb0
            return r14
        Lb0:
            java.util.List r15 = (java.util.List) r15
            a(r13, r15)
            y44 r13 = defpackage.y44.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.f43.a(m81, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // defpackage.nq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r14 instanceof ads_mobile_sdk.d43
            if (r0 == 0) goto L14
            r0 = r14
            ads_mobile_sdk.d43 r0 = (ads_mobile_sdk.d43) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.d = r1
        L12:
            r11 = r0
            goto L1a
        L14:
            ads_mobile_sdk.d43 r0 = new ads_mobile_sdk.d43
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r11.b
            int r0 = r11.d
            r1 = 1
            if (r0 == 0) goto L30
            if (r0 != r1) goto L29
            ads_mobile_sdk.f43 r13 = r11.a
            defpackage.wx4.L(r14)
            goto L57
        L29:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r13)
            r13 = 0
            return r13
        L30:
            defpackage.wx4.L(r14)
            r14 = r1
            ads_mobile_sdk.oe1 r1 = r13.b
            ads_mobile_sdk.h1 r4 = r13.g
            java.util.List r2 = r4.g0
            ads_mobile_sdk.co2 r3 = r13.f
            int r0 = r13.i
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r0)
            r11.a = r13
            r11.d = r14
            r10 = 0
            r12 = 496(0x1f0, float:6.95E-43)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.Object r14 = ads_mobile_sdk.oe1.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            lf0 r0 = defpackage.lf0.a
            if (r14 != r0) goto L57
            return r0
        L57:
            java.util.List r14 = (java.util.List) r14
            a(r13, r14)
            y44 r13 = defpackage.y44.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.f43.f(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:37:0x00ab, B:39:0x00b2, B:41:0x00b9, B:43:0x00bd, B:45:0x00c1, B:48:0x00c5, B:49:0x00ca, B:50:0x00cb, B:51:0x00d2, B:52:0x00d3, B:53:0x00da, B:54:0x00db), top: B:92:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #0 {all -> 0x00c2, blocks: (B:37:0x00ab, B:39:0x00b2, B:41:0x00b9, B:43:0x00bd, B:45:0x00c1, B:48:0x00c5, B:49:0x00ca, B:50:0x00cb, B:51:0x00d2, B:52:0x00d3, B:53:0x00da, B:54:0x00db), top: B:92:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0128 A[Catch: all -> 0x0138, TryCatch #2 {all -> 0x0138, blocks: (B:70:0x0121, B:72:0x0128, B:74:0x012f, B:76:0x0133, B:78:0x0137, B:81:0x013b, B:82:0x0140, B:83:0x0141, B:84:0x0148, B:85:0x0149, B:86:0x0150, B:87:0x0151), top: B:95:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0151 A[Catch: all -> 0x0138, TRY_LEAVE, TryCatch #2 {all -> 0x0138, blocks: (B:70:0x0121, B:72:0x0128, B:74:0x012f, B:76:0x0133, B:78:0x0137, B:81:0x013b, B:82:0x0140, B:83:0x0141, B:84:0x0148, B:85:0x0149, B:86:0x0150, B:87:0x0151), top: B:95:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // defpackage.lt4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.ee0 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.f43.j(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // defpackage.nq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r14 instanceof ads_mobile_sdk.e43
            if (r0 == 0) goto L14
            r0 = r14
            ads_mobile_sdk.e43 r0 = (ads_mobile_sdk.e43) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.d = r1
        L12:
            r11 = r0
            goto L1a
        L14:
            ads_mobile_sdk.e43 r0 = new ads_mobile_sdk.e43
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r11.b
            int r0 = r11.d
            r1 = 1
            if (r0 == 0) goto L30
            if (r0 != r1) goto L29
            ads_mobile_sdk.f43 r13 = r11.a
            defpackage.wx4.L(r14)
            goto L57
        L29:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r13)
            r13 = 0
            return r13
        L30:
            defpackage.wx4.L(r14)
            r14 = r1
            ads_mobile_sdk.oe1 r1 = r13.b
            ads_mobile_sdk.h1 r4 = r13.g
            java.util.List r2 = r4.h0
            ads_mobile_sdk.co2 r3 = r13.f
            int r0 = r13.i
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r0)
            r11.a = r13
            r11.d = r14
            r10 = 0
            r12 = 496(0x1f0, float:6.95E-43)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.Object r14 = ads_mobile_sdk.oe1.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            lf0 r0 = defpackage.lf0.a
            if (r14 != r0) goto L57
            return r0
        L57:
            java.util.List r14 = (java.util.List) r14
            a(r13, r14)
            y44 r13 = defpackage.y44.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.f43.k(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0103 -> B:54:0x0105). Please report as a decompilation issue!!! */
    @Override // defpackage.lt4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(defpackage.ee0 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.f43.n(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x01ba, code lost:
    
        if (r1 != r8) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0135 -> B:57:0x013a). Please report as a decompilation issue!!! */
    @Override // defpackage.lt4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(defpackage.ee0 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.f43.q(ee0):java.lang.Object");
    }

    @Override // defpackage.nq4
    public final y44 a(y73 y73Var, defpackage.ee0 ee0Var) {
        oe1 oe1Var = this.b;
        List list = this.g.d0;
        this.j.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        zn2 zn2Var = this.k;
        oy2 oy2Var = zn2Var.a;
        defpackage.dr1[] dr1VarArr = zn2.b;
        yg3 yg3Var = (yg3) oy2Var.getValue(zn2Var, dr1VarArr[0]);
        String str = yg3Var != null ? yg3Var.a : null;
        zn2 zn2Var2 = this.k;
        yg3 yg3Var2 = (yg3) zn2Var2.a.getValue(zn2Var2, dr1VarArr[0]);
        String str2 = yg3Var2 != null ? yg3Var2.b : null;
        oe1Var.getClass();
        list.getClass();
        y73Var.getClass();
        ArrayList arrayList = new ArrayList(defpackage.m50.E(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = ((Uri) it.next()).toString();
            string.getClass();
            String str3 = "";
            String strI = is3.I(string, "@gw_rwd_userid@", str == null ? "" : str);
            if (str2 != null) {
                str3 = str2;
            }
            String strI2 = is3.I(is3.I(strI, "@gw_rwd_custom_data@", str3), "@gw_tmstmp@", String.valueOf(jElapsedRealtime));
            String strEncode = Uri.encode(y73Var.getType());
            strEncode.getClass();
            arrayList.add(Uri.parse(is3.I(is3.I(is3.I(strI2, "@gw_rwd_itm@", strEncode), "@gw_rwd_amt@", String.valueOf(y73Var.getAmount())), "@gw_sdkver@", oe1Var.b)));
        }
        a(this, arrayList);
        return y44.a;
    }

    public static void a(f43 f43Var, List list) {
        Boolean bool = Boolean.FALSE;
        ki2 ki2Var = f43Var.d;
        ki2Var.getClass();
        list.getClass();
        ji2.a(ki2Var.c, list, ki2Var.a, ki2Var.b, null, bool, 32);
    }
}
