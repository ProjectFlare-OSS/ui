package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tq5 implements ServiceConnection, er, fr {
    public volatile boolean a;
    public volatile xe5 b;
    public final /* synthetic */ yq5 c;

    public tq5(yq5 yq5Var) {
        this.c = yq5Var;
    }

    @Override // defpackage.er
    public final void onConnected(Bundle bundle) {
        ci5 ci5Var = ((ji5) this.c.b).g;
        ji5.l(ci5Var);
        ci5Var.u();
        synchronized (this) {
            try {
                n95.j(this.b);
                yd5 yd5Var = (yd5) this.b.getService();
                ci5 ci5Var2 = ((ji5) this.c.b).g;
                ji5.l(ci5Var2);
                ci5Var2.y(new yp5(2, this, yd5Var));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.b = null;
                this.a = false;
            }
        }
    }

    @Override // defpackage.fr
    public final void onConnectionFailed(pb0 pb0Var) {
        boolean z;
        yq5 yq5Var = this.c;
        ci5 ci5Var = ((ji5) yq5Var.b).g;
        ji5.l(ci5Var);
        ci5Var.u();
        if5 if5Var = ((ji5) yq5Var.b).f;
        if (if5Var == null || !if5Var.c) {
            if5Var = null;
        }
        if (if5Var != null) {
            if5Var.o.c(pb0Var, "Service connection failed");
        }
        synchronized (this) {
            z = false;
            this.a = false;
            this.b = null;
        }
        ci5 ci5Var2 = ((ji5) this.c.b).g;
        ji5.l(ci5Var2);
        ci5Var2.y(new t91(28, this, pb0Var, z));
    }

    @Override // defpackage.er
    public final void onConnectionSuspended(int i) {
        ji5 ji5Var = (ji5) this.c.b;
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        ci5Var.u();
        if5 if5Var = ji5Var.f;
        ji5.l(if5Var);
        if5Var.n.b("Service connection suspended");
        ci5 ci5Var2 = ji5Var.g;
        ji5.l(ci5Var2);
        ci5Var2.y(new wz4(11, this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ci5 ci5Var = ((ji5) this.c.b).g;
        ji5.l(ci5Var);
        ci5Var.u();
        synchronized (this) {
            boolean z = false;
            if (iBinder == null) {
                this.a = false;
                if5 if5Var = ((ji5) this.c.b).f;
                ji5.l(if5Var);
                if5Var.g.b("Service connected with null binder");
                return;
            }
            Object qd5Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    qd5Var = iInterfaceQueryLocalInterface instanceof yd5 ? (yd5) iInterfaceQueryLocalInterface : new qd5(iBinder);
                    if5 if5Var2 = ((ji5) this.c.b).f;
                    ji5.l(if5Var2);
                    if5Var2.o.b("Bound to IMeasurementService interface");
                } else {
                    if5 if5Var3 = ((ji5) this.c.b).f;
                    ji5.l(if5Var3);
                    if5Var3.g.c(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                if5 if5Var4 = ((ji5) this.c.b).f;
                ji5.l(if5Var4);
                if5Var4.g.b("Service connect failed to get IMeasurementService");
            }
            if (qd5Var == null) {
                this.a = false;
                try {
                    b93 b93VarR = b93.r();
                    yq5 yq5Var = this.c;
                    b93VarR.v(((ji5) yq5Var.b).a, yq5Var.d);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                ci5 ci5Var2 = ((ji5) this.c.b).g;
                ji5.l(ci5Var2);
                ci5Var2.y(new t91(26, this, qd5Var, z));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ji5 ji5Var = (ji5) this.c.b;
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        ci5Var.u();
        if5 if5Var = ji5Var.f;
        ji5.l(if5Var);
        if5Var.n.b("Service disconnected");
        ci5 ci5Var2 = ji5Var.g;
        ji5.l(ci5Var2);
        ci5Var2.y(new yp5(1, this, componentName));
    }
}
