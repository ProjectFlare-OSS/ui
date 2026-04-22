package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ef2 extends zc0 {
    public static final String i = g02.g("NetworkStateTracker");
    public final ConnectivityManager g;
    public final df2 h;

    public ef2(Context context, x24 x24Var) {
        super(context, x24Var);
        this.g = (ConnectivityManager) this.b.getSystemService("connectivity");
        this.h = new df2(this);
    }

    @Override // defpackage.zc0
    public final Object a() {
        return f();
    }

    @Override // defpackage.zc0
    public final void d() {
        String str = i;
        try {
            g02.e().b(str, "Registering network callback", new Throwable[0]);
            this.g.registerDefaultNetworkCallback(this.h);
        } catch (IllegalArgumentException | SecurityException e) {
            g02.e().c(str, "Received exception while registering network callback", e);
        }
    }

    @Override // defpackage.zc0
    public final void e() {
        String str = i;
        try {
            g02.e().b(str, "Unregistering network callback", new Throwable[0]);
            this.g.unregisterNetworkCallback(this.h);
        } catch (IllegalArgumentException | SecurityException e) {
            g02.e().c(str, "Received exception while unregistering network callback", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.cf2 f() {
        /*
            r8 = this;
            android.net.ConnectivityManager r8 = r8.g
            android.net.NetworkInfo r0 = r8.getActiveNetworkInfo()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L12
            boolean r3 = r0.isConnected()
            if (r3 == 0) goto L12
            r3 = r2
            goto L13
        L12:
            r3 = r1
        L13:
            android.net.Network r4 = r8.getActiveNetwork()     // Catch: java.lang.SecurityException -> L27
            android.net.NetworkCapabilities r4 = r8.getNetworkCapabilities(r4)     // Catch: java.lang.SecurityException -> L27
            if (r4 == 0) goto L29
            r5 = 16
            boolean r4 = r4.hasCapability(r5)     // Catch: java.lang.SecurityException -> L27
            if (r4 == 0) goto L29
            r4 = r2
            goto L3b
        L27:
            r4 = move-exception
            goto L2b
        L29:
            r4 = r1
            goto L3b
        L2b:
            g02 r5 = defpackage.g02.e()
            java.lang.Throwable[] r6 = new java.lang.Throwable[r2]
            r6[r1] = r4
            java.lang.String r4 = defpackage.ef2.i
            java.lang.String r7 = "Unable to validate active network"
            r5.c(r4, r7, r6)
            goto L29
        L3b:
            boolean r8 = r8.isActiveNetworkMetered()
            if (r0 == 0) goto L48
            boolean r0 = r0.isRoaming()
            if (r0 != 0) goto L48
            r1 = r2
        L48:
            cf2 r0 = new cf2
            r0.<init>()
            r0.a = r3
            r0.b = r4
            r0.c = r8
            r0.d = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef2.f():cf2");
    }
}
