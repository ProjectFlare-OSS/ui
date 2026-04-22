package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class if4 extends dv3 implements e91 {
    public final /* synthetic */ Context A;
    public ix t;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ ContentResolver w;
    public final /* synthetic */ Uri x;
    public final /* synthetic */ bh0 y;
    public final /* synthetic */ lx z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if4(ContentResolver contentResolver, Uri uri, bh0 bh0Var, lx lxVar, Context context, ee0 ee0Var) {
        super(2, ee0Var);
        this.w = contentResolver;
        this.x = uri;
        this.y = bh0Var;
        this.z = lxVar;
        this.A = context;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        if4 if4Var = new if4(this.w, this.x, this.y, this.z, this.A, ee0Var);
        if4Var.v = obj;
        return if4Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((if4) create((j31) obj, (ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        if (r6.emit(r7, r10) == r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0043, B:22:0x0054, B:24:0x005c, B:14:0x002b, B:17:0x003c), top: B:31:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            int r0 = r10.u
            r1 = 2
            r2 = 1
            bh0 r3 = r10.y
            android.content.ContentResolver r4 = r10.w
            lf0 r5 = defpackage.lf0.a
            if (r0 == 0) goto L2f
            if (r0 == r2) goto L25
            if (r0 != r1) goto L1e
            ix r0 = r10.t
            java.lang.Object r6 = r10.v
            j31 r6 = (defpackage.j31) r6
            defpackage.wx4.L(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r0
            goto L43
        L1c:
            r10 = move-exception
            goto L85
        L1e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r10)
            r10 = 0
            return r10
        L25:
            ix r0 = r10.t
            java.lang.Object r6 = r10.v
            j31 r6 = (defpackage.j31) r6
            defpackage.wx4.L(r11)     // Catch: java.lang.Throwable -> L1c
            goto L54
        L2f:
            defpackage.wx4.L(r11)
            java.lang.Object r11 = r10.v
            j31 r11 = (defpackage.j31) r11
            android.net.Uri r0 = r10.x
            r6 = 0
            r4.registerContentObserver(r0, r6, r3)
            lx r0 = r10.z     // Catch: java.lang.Throwable -> L1c
            ix r6 = new ix     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L1c
        L43:
            r10.v = r11     // Catch: java.lang.Throwable -> L1c
            r10.t = r6     // Catch: java.lang.Throwable -> L1c
            r10.u = r2     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r6.b(r10)     // Catch: java.lang.Throwable -> L1c
            if (r0 != r5) goto L50
            goto L7e
        L50:
            r9 = r6
            r6 = r11
            r11 = r0
            r0 = r9
        L54:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L7f
            r0.c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.A     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.v = r6     // Catch: java.lang.Throwable -> L1c
            r10.t = r0     // Catch: java.lang.Throwable -> L1c
            r10.u = r1     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.emit(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r5) goto L19
        L7e:
            return r5
        L7f:
            r4.unregisterContentObserver(r3)
            y44 r10 = defpackage.y44.a
            return r10
        L85:
            r4.unregisterContentObserver(r3)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
