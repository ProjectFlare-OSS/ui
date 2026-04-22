package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class df4 {
    public static final sb2 a;
    public static final bf4[] b;

    static {
        sb2 sb2Var = new sb2(8);
        bf4.a.getClass();
        cf4 cf4Var = af4.g;
        sb2Var.g(1, cf4Var);
        cf4 cf4Var2 = af4.f;
        sb2Var.g(2, cf4Var2);
        cf4 cf4Var3 = af4.b;
        sb2Var.g(4, cf4Var3);
        cf4 cf4Var4 = af4.d;
        sb2Var.g(8, cf4Var4);
        cf4 cf4Var5 = af4.h;
        sb2Var.g(16, cf4Var5);
        cf4 cf4Var6 = af4.e;
        sb2Var.g(32, cf4Var6);
        cf4 cf4Var7 = af4.i;
        sb2Var.g(64, cf4Var7);
        cf4 cf4Var8 = af4.c;
        sb2Var.g(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS, cf4Var8);
        a = sb2Var;
        b = new bf4[]{cf4Var, cf4Var2, cf4Var3, cf4Var7, cf4Var5, cf4Var6, cf4Var4, af4.j, cf4Var8};
    }

    public static final void a(q02 q02Var, sk1 sk1Var, long j, int i, int i2) {
        if (ow.o(j, -1L)) {
            return;
        }
        q02Var.a(sk1Var.b(), (int) ((j >>> 48) & 65535));
        q02Var.a(sk1Var.d(), (int) ((j >>> 32) & 65535));
        q02Var.a(sk1Var.c(), i - ((int) ((j >>> 16) & 65535)));
        q02Var.a(sk1Var.a(), i2 - ((int) (j & 65535)));
    }
}
