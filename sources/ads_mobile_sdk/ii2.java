package ads_mobile_sdk;

import android.net.Uri;
import defpackage.dv3;
import defpackage.y44;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ii2 extends dv3 implements defpackage.e91 {
    public long a;
    public int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ju1 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ji2 f;
    public final /* synthetic */ Uri g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Map i;
    public final /* synthetic */ e2 j;
    public final /* synthetic */ h1 k;
    public final /* synthetic */ Boolean l;
    public final /* synthetic */ e33 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii2(int i, long j, Uri uri, h1 h1Var, e2 e2Var, ju1 ju1Var, e33 e33Var, ji2 ji2Var, Boolean bool, String str, Map map, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = i;
        this.d = ju1Var;
        this.e = j;
        this.f = ji2Var;
        this.g = uri;
        this.h = str;
        this.i = map;
        this.j = e2Var;
        this.k = h1Var;
        this.l = bool;
        this.m = e33Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        int i = this.c;
        ju1 ju1Var = this.d;
        long j = this.e;
        ji2 ji2Var = this.f;
        Uri uri = this.g;
        String str = this.h;
        Map map = this.i;
        e2 e2Var = this.j;
        return new ii2(i, j, uri, this.k, e2Var, ju1Var, this.m, ji2Var, this.l, str, map, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((ii2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        if (r0.a(r3, r2, r7, r4, r6, r7, r8, r9, r10, r11, r15) == r13) goto L20;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws java.lang.Throwable {
        /*
            r15 = this;
            int r0 = r15.b
            r1 = 2
            r2 = 1
            lf0 r13 = defpackage.lf0.a
            if (r0 == 0) goto L1e
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            defpackage.wx4.L(r16)
            goto L6e
        L10:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r0)
            r0 = 0
            return r0
        L17:
            long r3 = r15.a
            defpackage.wx4.L(r16)
        L1c:
            r4 = r3
            goto L47
        L1e:
            defpackage.wx4.L(r16)
            int r0 = r15.c
            if (r0 != r2) goto L32
            int r0 = defpackage.es0.d
            ads_mobile_sdk.ju1 r0 = r15.d
            int r0 = r0.b
            gs0 r3 = defpackage.gs0.MILLISECONDS
            long r3 = defpackage.as4.G(r0, r3)
            goto L3c
        L32:
            long r3 = r15.e
            ads_mobile_sdk.ju1 r0 = r15.d
            double r5 = r0.d
            long r3 = defpackage.es0.i(r3, r5)
        L3c:
            r15.a = r3
            r15.b = r2
            java.lang.Object r0 = defpackage.rx.t(r3, r15)
            if (r0 != r13) goto L1c
            goto L6d
        L47:
            ads_mobile_sdk.ji2 r0 = r15.f
            android.net.Uri r3 = r15.g
            r6 = r2
            ads_mobile_sdk.ju1 r2 = r15.d
            int r7 = r15.c
            int r7 = r7 + r6
            java.lang.String r6 = r15.h
            r8 = r3
            r3 = r7
            java.util.Map r7 = r15.i
            r9 = r8
            ads_mobile_sdk.e2 r8 = r15.j
            r10 = r9
            ads_mobile_sdk.h1 r9 = r15.k
            r11 = r10
            java.lang.Boolean r10 = r15.l
            r14 = r11
            ads_mobile_sdk.e33 r11 = r15.m
            r15.b = r1
            r12 = r15
            r1 = r14
            java.lang.Object r0 = r0.a(r1, r2, r3, r4, r6, r7, r8, r9, r10, r11, r12)
            if (r0 != r13) goto L6e
        L6d:
            return r13
        L6e:
            y44 r0 = defpackage.y44.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ii2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
