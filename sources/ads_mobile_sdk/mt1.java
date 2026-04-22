package ads_mobile_sdk;

import defpackage.pk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mt1 {
    public boolean a;
    public final boolean b;
    public final boolean c;
    public long d;
    public final String e;
    public f93 f;

    public mt1(boolean z, boolean z2, boolean z3, long j, String str, f93 f93Var) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = j;
        this.e = str;
        this.f = f93Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.fq1 a(android.content.Context r7, java.lang.String r8, java.lang.String r9, ads_mobile_sdk.ng r10) {
        /*
            Method dump skipped, instruction units count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.mt1.a(android.content.Context, java.lang.String, java.lang.String, ads_mobile_sdk.ng):fq1");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mt1)) {
            return false;
        }
        mt1 mt1Var = (mt1) obj;
        return this.a == mt1Var.a && this.b == mt1Var.b && this.c == mt1Var.c && this.d == mt1Var.d && defpackage.um1.d(this.e, mt1Var.e) && defpackage.um1.d(this.f, mt1Var.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.b;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int i2 = (i + r3) * 31;
        boolean z3 = this.c;
        int iH = pk4.h((i2 + (z3 ? 1 : z3)) * 31, this.d, 31);
        String str = this.e;
        int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
        f93 f93Var = this.f;
        return iHashCode + (f93Var != null ? f93Var.hashCode() : 0);
    }

    public final String toString() {
        return "NativeVideoViewabilityState(isVisible=" + this.a + ", isPaused=" + this.b + ", isStopped=" + this.c + ", timestamp=" + this.d + ", doneReason=" + this.e + ", viewabilityEvent=" + this.f + ")";
    }

    public /* synthetic */ mt1() {
        this(false, false, false, 0L, null, null);
    }
}
