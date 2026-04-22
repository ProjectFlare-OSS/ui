package ads_mobile_sdk;

import android.content.Context;
import android.content.res.Resources;
import com.tombayley.volumepanel.R;
import defpackage.ev4;
import defpackage.s82;
import defpackage.ud2;
import defpackage.y44;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ql1 {
    public final Context a;
    public final ye0 b;
    public final cp1 c;
    public final np1 d;
    public final defpackage.xd2 e;
    public final cm0 f;

    public ql1(Context context, ye0 ye0Var, cp1 cp1Var, np1 np1Var, defpackage.xd2 xd2Var, cm0 cm0Var) {
        context.getClass();
        ye0Var.getClass();
        cp1Var.getClass();
        np1Var.getClass();
        xd2Var.getClass();
        cm0Var.getClass();
        this.a = context;
        this.b = ye0Var;
        this.c = cp1Var;
        this.d = np1Var;
        this.e = xd2Var;
        this.f = cm0Var;
    }

    public final ev4 a(Context context, cl1 cl1Var, h1 h1Var, defpackage.fq1 fq1Var) {
        String strS;
        String strS2;
        String strS3;
        String strS4;
        String strS5;
        String string;
        int iA = xc1.a(fq1Var, "template_id", -1);
        cl1Var.a = iA;
        if (iA == 3) {
            cl1Var.b = al1.CUSTOM_NATIVE;
        } else {
            if (iA != 6) {
                return new mp0("Invalid native ad template id!");
            }
            cl1Var.b = al1.NATIVE;
        }
        defpackage.xp1 xp1VarA = fq1Var.A("custom_template_id");
        String strS6 = xp1VarA != null ? xp1VarA.s() : null;
        cl1Var.c = strS6;
        if (cl1Var.b == al1.CUSTOM_NATIVE && strS6 == null) {
            return new mp0("No custom template id for custom template ad response.");
        }
        cl1Var.e = Double.valueOf(Double.parseDouble(xc1.a(fq1Var, "rating", "-1.0")));
        defpackage.xp1 xp1VarA2 = fq1Var.A("headline");
        String strS7 = xp1VarA2 != null ? xp1VarA2.s() : null;
        if (h1Var.a0) {
            int i = uy2.a;
            context.getClass();
            try {
                string = context.getResources().getString(R.string.test_ad);
                string.getClass();
            } catch (Resources.NotFoundException unused) {
                string = "Test Ad";
            }
            strS7 = s82.y(string, ": ", strS7);
        }
        if (strS7 != null) {
            cl1Var.d.put("headline", strS7);
        }
        defpackage.xp1 xp1VarA3 = fq1Var.A("body");
        if (xp1VarA3 != null && (strS5 = xp1VarA3.s()) != null) {
            cl1Var.d.put("body", strS5);
        }
        defpackage.xp1 xp1VarA4 = fq1Var.A("call_to_action");
        if (xp1VarA4 != null && (strS4 = xp1VarA4.s()) != null) {
            cl1Var.d.put("call_to_action", strS4);
        }
        defpackage.xp1 xp1VarA5 = fq1Var.A("store");
        if (xp1VarA5 != null && (strS3 = xp1VarA5.s()) != null) {
            cl1Var.d.put("store", strS3);
        }
        defpackage.xp1 xp1VarA6 = fq1Var.A("price");
        if (xp1VarA6 != null && (strS2 = xp1VarA6.s()) != null) {
            cl1Var.d.put("price", strS2);
        }
        defpackage.xp1 xp1VarA7 = fq1Var.A("advertiser");
        if (xp1VarA7 != null && (strS = xp1VarA7.s()) != null) {
            cl1Var.d.put("advertiser", strS);
        }
        cl1Var.u = ((ud2) this.e).o;
        return new op0(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(ads_mobile_sdk.h1 r10, defpackage.fq1 r11, ads_mobile_sdk.t32 r12, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r13 instanceof ads_mobile_sdk.el1
            if (r0 == 0) goto L13
            r0 = r13
            ads_mobile_sdk.el1 r0 = (ads_mobile_sdk.el1) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.el1 r0 = new ads_mobile_sdk.el1
            r0.<init>(r9, r13)
        L18:
            java.lang.Object r13 = r0.b
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ads_mobile_sdk.cl1 r9 = r0.a
            defpackage.wx4.L(r13)     // Catch: ads_mobile_sdk.tp0 -> L65
            goto L5f
        L27:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            r9 = 0
            return r9
        L2e:
            defpackage.wx4.L(r13)
            ads_mobile_sdk.cl1 r5 = new ads_mobile_sdk.cl1
            r5.<init>()
            android.content.Context r13 = r9.a
            ev4 r10 = r9.a(r13, r5, r10, r11)
            boolean r13 = r10 instanceof ads_mobile_sdk.ip0
            if (r13 == 0) goto L43
            ads_mobile_sdk.ip0 r10 = (ads_mobile_sdk.ip0) r10
            return r10
        L43:
            r10.getClass()
            ads_mobile_sdk.op0 r10 = (ads_mobile_sdk.op0) r10
            ads_mobile_sdk.nl1 r3 = new ads_mobile_sdk.nl1     // Catch: ads_mobile_sdk.tp0 -> L65
            r8 = 0
            r6 = r9
            r7 = r11
            r4 = r12
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: ads_mobile_sdk.tp0 -> L65
            r0.a = r5     // Catch: ads_mobile_sdk.tp0 -> L65
            r0.d = r2     // Catch: ads_mobile_sdk.tp0 -> L65
            java.lang.Object r9 = defpackage.wx4.u(r3, r0)     // Catch: ads_mobile_sdk.tp0 -> L65
            lf0 r10 = defpackage.lf0.a
            if (r9 != r10) goto L5e
            return r10
        L5e:
            r9 = r5
        L5f:
            ads_mobile_sdk.op0 r10 = new ads_mobile_sdk.op0
            r10.<init>(r9)
            return r10
        L65:
            r0 = move-exception
            r9 = r0
            ads_mobile_sdk.ip0 r9 = r9.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ql1.b(ads_mobile_sdk.h1, fq1, ads_mobile_sdk.t32, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006e A[Catch: all -> 0x007e, TryCatch #3 {all -> 0x007e, blocks: (B:32:0x0067, B:34:0x006e, B:36:0x0075, B:38:0x0079, B:40:0x007d, B:43:0x0080, B:44:0x0085, B:45:0x0086, B:46:0x008d, B:47:0x008e, B:48:0x0095, B:49:0x0096), top: B:60:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #3 {all -> 0x007e, blocks: (B:32:0x0067, B:34:0x006e, B:36:0x0075, B:38:0x0079, B:40:0x007d, B:43:0x0080, B:44:0x0085, B:45:0x0086, B:46:0x008d, B:47:0x008e, B:48:0x0095, B:49:0x0096), top: B:60:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.h1 r5, defpackage.fq1 r6, ads_mobile_sdk.t32 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.dl1
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.dl1 r0 = (ads_mobile_sdk.dl1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.dl1 r0 = new ads_mobile_sdk.dl1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            ads_mobile_sdk.p23 r4 = r0.b
            ads_mobile_sdk.p23 r5 = r0.a
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L2a
            goto L51
        L2a:
            r6 = move-exception
            goto L62
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.iq0 r8 = ads_mobile_sdk.iq0.CUI_NAME_LOAD_NATIVE_ASSETS
            java.util.WeakHashMap r1 = ads_mobile_sdk.c33.a
            cw0 r1 = defpackage.cw0.a
            ads_mobile_sdk.p23 r8 = ads_mobile_sdk.c33.a(r8, r1, r2)
            r0.a = r8     // Catch: java.lang.Throwable -> L64
            r0.b = r8     // Catch: java.lang.Throwable -> L64
            r0.e = r2     // Catch: java.lang.Throwable -> L64
            java.lang.Object r4 = r4.b(r5, r6, r7, r0)     // Catch: java.lang.Throwable -> L64
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L4e
            return r5
        L4e:
            r5 = r8
            r8 = r4
            r4 = r5
        L51:
            ev4 r8 = (defpackage.ev4) r8     // Catch: java.lang.Throwable -> L2a
            boolean r6 = r8 instanceof ads_mobile_sdk.ip0     // Catch: java.lang.Throwable -> L2a
            if (r6 == 0) goto L5e
            r6 = r8
            ads_mobile_sdk.ip0 r6 = (ads_mobile_sdk.ip0) r6     // Catch: java.lang.Throwable -> L2a
            r7 = 0
            ads_mobile_sdk.r33.a(r6, r7)     // Catch: java.lang.Throwable -> L2a
        L5e:
            defpackage.t83.g(r4, r3)
            return r8
        L62:
            r8 = r5
            goto L67
        L64:
            r4 = move-exception
            r6 = r4
            r4 = r8
        L67:
            r8.b(r6)     // Catch: java.lang.Throwable -> L7e
            boolean r5 = r6 instanceof defpackage.gm4     // Catch: java.lang.Throwable -> L7e
            if (r5 != 0) goto L96
            r8.a(r6)     // Catch: java.lang.Throwable -> L7e
            boolean r5 = r6 instanceof defpackage.i04     // Catch: java.lang.Throwable -> L7e
            if (r5 != 0) goto L8e
            boolean r5 = r6 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L7e
            if (r5 != 0) goto L86
            boolean r5 = r6 instanceof ads_mobile_sdk.tp0     // Catch: java.lang.Throwable -> L7e
            if (r5 == 0) goto L80
            throw r6     // Catch: java.lang.Throwable -> L7e
        L7e:
            r5 = move-exception
            goto L97
        L80:
            ads_mobile_sdk.bp0 r5 = new ads_mobile_sdk.bp0     // Catch: java.lang.Throwable -> L7e
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L7e
            throw r5     // Catch: java.lang.Throwable -> L7e
        L86:
            ads_mobile_sdk.vo0 r5 = new ads_mobile_sdk.vo0     // Catch: java.lang.Throwable -> L7e
            java.util.concurrent.CancellationException r6 = (java.util.concurrent.CancellationException) r6     // Catch: java.lang.Throwable -> L7e
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L7e
            throw r5     // Catch: java.lang.Throwable -> L7e
        L8e:
            ads_mobile_sdk.xq0 r5 = new ads_mobile_sdk.xq0     // Catch: java.lang.Throwable -> L7e
            i04 r6 = (defpackage.i04) r6     // Catch: java.lang.Throwable -> L7e
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L7e
            throw r5     // Catch: java.lang.Throwable -> L7e
        L96:
            throw r6     // Catch: java.lang.Throwable -> L7e
        L97:
            throw r5     // Catch: java.lang.Throwable -> L98
        L98:
            r6 = move-exception
            defpackage.t83.g(r4, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ql1.a(ads_mobile_sdk.h1, fq1, ads_mobile_sdk.t32, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009b A[Catch: all -> 0x00ab, TryCatch #3 {all -> 0x00ab, blocks: (B:41:0x0094, B:43:0x009b, B:45:0x00a2, B:47:0x00a6, B:49:0x00aa, B:52:0x00ad, B:53:0x00b2, B:54:0x00b3, B:55:0x00ba, B:56:0x00bb, B:57:0x00c2, B:58:0x00c3), top: B:69:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c3 A[Catch: all -> 0x00ab, TRY_LEAVE, TryCatch #3 {all -> 0x00ab, blocks: (B:41:0x0094, B:43:0x009b, B:45:0x00a2, B:47:0x00a6, B:49:0x00aa, B:52:0x00ad, B:53:0x00b2, B:54:0x00b3, B:55:0x00ba, B:56:0x00bb, B:57:0x00c2, B:58:0x00c3), top: B:69:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.ql1 r6, ads_mobile_sdk.cl1 r7, ads_mobile_sdk.bs0 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ql1.a(ads_mobile_sdk.ql1, ads_mobile_sdk.cl1, ads_mobile_sdk.bs0, ee0):java.lang.Object");
    }
}
