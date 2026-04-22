package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bh5 implements ho5 {
    public final ji5 a;

    public bh5(ut5 ut5Var) {
        this.a = ut5Var.l;
    }

    public boolean a() {
        ji5 ji5Var = this.a;
        try {
            tu tuVarA = jh4.a(ji5Var.a);
            if (tuVarA != null) {
                return tuVarA.c(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS, "com.android.vending").versionCode >= 80837300;
            }
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.o.b("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.o.c(e, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    @Override // defpackage.ho5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i(int r18, java.lang.Throwable r19, byte[] r20) {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh5.i(int, java.lang.Throwable, byte[]):void");
    }

    public /* synthetic */ bh5(ji5 ji5Var) {
        this.a = ji5Var;
    }
}
