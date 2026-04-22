package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fd extends ye2 {
    public final /* synthetic */ int d;
    public final /* synthetic */ d3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd(d3 d3Var, int i) {
        super(2);
        this.d = i;
        this.e = d3Var;
    }

    @Override // defpackage.ye2
    public void f(int i, v3 v3Var, String str, Bundle bundle) {
        switch (this.d) {
            case 0:
                ((kd) this.e).j(i, v3Var, str, bundle);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0091, code lost:
    
        if (r10 == false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0851 A[LOOP:10: B:398:0x0834->B:409:0x0851, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0a1e  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0b76  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0b7a  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0b87  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0b9b  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0ba5  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0bba  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0858 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r4v14, types: [cw0] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v45, types: [java.util.ArrayList] */
    @Override // defpackage.ye2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.v3 g(int r44) {
        /*
            Method dump skipped, instruction units count: 3042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd.g(int):v3");
    }

    @Override // defpackage.ye2
    public final v3 l(int i) {
        int i2 = this.d;
        d3 d3Var = this.e;
        switch (i2) {
            case 0:
                kd kdVar = (kd) d3Var;
                if (i != 1) {
                    if (i == 2) {
                        return g(kdVar.l);
                    }
                    xw.l(pk4.k(i, "Unknown focus type: "));
                    return null;
                }
                int i3 = kdVar.m;
                if (i3 == Integer.MIN_VALUE) {
                    return null;
                }
                return g(i3);
            default:
                ey0 ey0Var = (ey0) d3Var;
                int i4 = i == 2 ? ey0Var.k : ey0Var.l;
                if (i4 == Integer.MIN_VALUE) {
                    return null;
                }
                return g(i4);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0344, code lost:
    
        if (((java.lang.Boolean) r0.invoke(java.lang.Float.valueOf(r2), java.lang.Float.valueOf(r4))).booleanValue() == true) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x0212, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    @Override // defpackage.ye2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(int r26, int r27, android.os.Bundle r28) {
        /*
            Method dump skipped, instruction units count: 1996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd.r(int, int, android.os.Bundle):boolean");
    }
}
