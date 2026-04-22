package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ns0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ ps0 c;
    public final /* synthetic */ WebResourceRequest d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns0(Uri uri, WebResourceRequest webResourceRequest, ps0 ps0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = uri;
        this.c = ps0Var;
        this.d = webResourceRequest;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ns0(this.b, this.d, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((ns0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r8 == r5) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c0, code lost:
    
        if (r8 == r5) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007d A[Catch: Exception -> 0x0015, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0015, blocks: (B:7:0x0010, B:43:0x00c3, B:45:0x00c9, B:13:0x001e, B:34:0x007d, B:37:0x0087, B:40:0x00a3), top: B:49:0x0008 }] */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ns0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
