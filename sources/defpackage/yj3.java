package defpackage;

import android.content.Context;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yj3 {
    public final fl a;
    public final zj3 b;
    public final Context c;
    public final String d;
    public final aw3 e;
    public final Set f;

    public yj3(Context context, String str, Set set, fl flVar, zj3 zj3Var) {
        context.getClass();
        set.getClass();
        wc wcVar = new wc(7, context, str);
        this.a = flVar;
        this.b = zj3Var;
        this.c = context;
        this.d = str;
        this.e = new aw3(wcVar);
        this.f = set == bk3.a ? null : l50.g0(set);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.Object r5, defpackage.ge0 r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.xj3
            if (r0 == 0) goto L13
            r0 = r6
            xj3 r0 = (defpackage.xj3) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            xj3 r0 = new xj3
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.u
            int r1 = r0.w
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            yj3 r4 = r0.t
            defpackage.wx4.L(r6)
            goto L40
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.wx4.L(r6)
            r0.t = r4
            r0.w = r2
            fl r6 = r4.a
            java.lang.Object r6 = r6.invoke(r5, r0)
            lf0 r5 = defpackage.lf0.a
            if (r6 != r5) goto L40
            return r5
        L40:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            if (r5 != 0) goto L4b
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4b:
            java.util.Set r5 = r4.f
            aw3 r4 = r4.e
            r6 = 0
            if (r5 != 0) goto L68
            java.lang.Object r4 = r4.getValue()
            android.content.SharedPreferences r4 = (android.content.SharedPreferences) r4
            java.util.Map r4 = r4.getAll()
            r4.getClass()
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L66
            goto L94
        L66:
            r2 = r6
            goto L94
        L68:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.lang.Object r4 = r4.getValue()
            android.content.SharedPreferences r4 = (android.content.SharedPreferences) r4
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L7e
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L7e
            goto L66
        L7e:
            java.util.Iterator r5 = r5.iterator()
        L82:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto L82
        L94:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj3.a(java.lang.Object, ge0):java.lang.Object");
    }
}
