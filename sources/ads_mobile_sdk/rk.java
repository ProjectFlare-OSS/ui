package ads_mobile_sdk;

import android.app.ActivityManager;
import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rk extends dv3 implements defpackage.e91 {
    public ActivityManager a;
    public int b;
    public final /* synthetic */ el c;
    public final /* synthetic */ defpackage.kf0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(el elVar, defpackage.kf0 kf0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = elVar;
        this.d = kf0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new rk(this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new rk(this.c, this.d, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(1:76)|(1:(1:(1:(4:7|69|70|71)(2:11|12))(3:13|70|71))(3:17|18|19))(2:21|(1:23)(6:24|(2:26|(1:28))|29|30|(1:32)|68))|20|33|(7:35|(1:37)|39|74|40|48|(3:50|51|52)(4:53|(1:64)(4:55|(2:57|(2:59|(0)(0)))|61|(2:63|68))|70|71))|38|39|74|40|48|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e7, code lost:
    
        r13 = ads_mobile_sdk.c33.a();
        r13.a(r0);
        r13 = r13.e().s;
        r14 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f8, code lost:
    
        if (r14 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fa, code lost:
    
        r14 = r0.getClass().getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0102, code lost:
    
        r13.add(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0105, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01b0, code lost:
    
        if (r0.a(r16) != r10) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010a A[Catch: all -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x002c, blocks: (B:13:0x0027, B:18:0x0031, B:33:0x00b3, B:35:0x00bd, B:39:0x00cd, B:40:0x00cf, B:50:0x010a, B:53:0x0115, B:55:0x013f, B:57:0x0143, B:59:0x015a, B:61:0x0165, B:64:0x0172, B:43:0x00e7, B:45:0x00fa, B:46:0x0102, B:30:0x00a0), top: B:76:0x0011, outer: #2, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115 A[Catch: all -> 0x002c, TRY_ENTER, TryCatch #1 {all -> 0x002c, blocks: (B:13:0x0027, B:18:0x0031, B:33:0x00b3, B:35:0x00bd, B:39:0x00cd, B:40:0x00cf, B:50:0x010a, B:53:0x0115, B:55:0x013f, B:57:0x0143, B:59:0x015a, B:61:0x0165, B:64:0x0172, B:43:0x00e7, B:45:0x00fa, B:46:0x0102, B:30:0x00a0), top: B:76:0x0011, outer: #2, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0172 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #1 {all -> 0x002c, blocks: (B:13:0x0027, B:18:0x0031, B:33:0x00b3, B:35:0x00bd, B:39:0x00cd, B:40:0x00cf, B:50:0x010a, B:53:0x0115, B:55:0x013f, B:57:0x0143, B:59:0x015a, B:61:0x0165, B:64:0x0172, B:43:0x00e7, B:45:0x00fa, B:46:0x0102, B:30:0x00a0), top: B:76:0x0011, outer: #2, inners: #0 }] */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
