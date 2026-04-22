package ads_mobile_sdk;

import android.content.Context;
import defpackage.uy4;
import defpackage.vl5;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d83 implements uy4 {
    public static final /* synthetic */ int k = 0;
    public final Context a;
    public final String b;
    public final ll0 c;
    public defpackage.kf0 d;
    public defpackage.kf0 e;
    public kk2 f;
    public cm0 g;
    public final yc2 h;
    public final defpackage.t70 i;
    public String j;

    public d83(Context context, String str, ll0 ll0Var) {
        context.getClass();
        str.getClass();
        ll0Var.getClass();
        this.a = context;
        this.b = str;
        this.c = ll0Var;
        this.h = defpackage.ll0.a();
        this.i = vl5.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7 A[Catch: all -> 0x012e, TRY_ENTER, TryCatch #4 {all -> 0x012e, blocks: (B:39:0x009f, B:43:0x00a7, B:45:0x00ab, B:47:0x00bd, B:54:0x00cc, B:50:0x00c2, B:51:0x00c7, B:52:0x00c8, B:75:0x0130, B:76:0x0135, B:78:0x0139, B:79:0x013e), top: B:92:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0103 A[Catch: all -> 0x012b, TRY_LEAVE, TryCatch #3 {all -> 0x012b, blocks: (B:58:0x00f4, B:60:0x0103, B:63:0x010b), top: B:91:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010b A[Catch: all -> 0x012b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x012b, blocks: (B:58:0x00f4, B:60:0x0103, B:63:0x010b), top: B:91:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.d83 r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.d83.a(ads_mobile_sdk.d83, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.d83 r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.c83
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.c83 r0 = (ads_mobile_sdk.c83) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.c83 r0 = new ads_mobile_sdk.c83
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.d83 r0 = r0.a
            defpackage.wx4.L(r5)
            r5 = r4
            r4 = r0
            goto L46
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r5)
            yc2 r5 = r4.h
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            java.lang.String r4 = r4.j     // Catch: java.lang.Throwable -> L4c
            r5.c(r3)
            return r4
        L4c:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.d83.b(ads_mobile_sdk.d83, ee0):java.lang.Object");
    }

    @Override // defpackage.uy4
    public final Object b(defpackage.ge0 ge0Var) {
        Object objP = this.i.p(ge0Var);
        return objP == defpackage.lf0.a ? objP : y44.a;
    }

    @Override // defpackage.uy4
    public final Object a(defpackage.ge0 ge0Var) {
        return a(this, (defpackage.ee0) ge0Var);
    }

    @Override // defpackage.uy4
    public final Object a(x73 x73Var) {
        return b(this, x73Var);
    }

    public final String a(String str) {
        String str2 = str + " (Mobile; " + this.b + ")";
        this.j = str2;
        return str2;
    }
}
