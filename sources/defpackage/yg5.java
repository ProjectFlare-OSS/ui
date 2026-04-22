package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yg5 implements ServiceConnection {
    public final String a;
    public final /* synthetic */ bh5 b;

    public yg5(bh5 bh5Var, String str) {
        Objects.requireNonNull(bh5Var);
        this.b = bh5Var;
        this.a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        bh5 bh5Var = this.b;
        if (iBinder == null) {
            if5 if5Var = bh5Var.a.f;
            ji5.l(if5Var);
            if5Var.j.b("Install Referrer connection returned with null binder");
            return;
        }
        try {
            int i = z55.a;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            b65 y55Var = iInterfaceQueryLocalInterface instanceof b65 ? (b65) iInterfaceQueryLocalInterface : new y55(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", 4);
            ji5 ji5Var = bh5Var.a;
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.o.b("Install Referrer Service connected");
            ci5 ci5Var = ji5Var.g;
            ji5.l(ci5Var);
            ci5Var.y(new t91(this, y55Var, this));
        } catch (RuntimeException e) {
            if5 if5Var3 = bh5Var.a.f;
            ji5.l(if5Var3);
            if5Var3.j.c(e, "Exception occurred while calling Install Referrer API");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if5 if5Var = this.b.a.f;
        ji5.l(if5Var);
        if5Var.o.b("Install Referrer Service disconnected");
    }
}
