package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ur5 implements ServiceConnection {
    public final HashMap a = new HashMap();
    public int b = 2;
    public boolean c;
    public IBinder d;
    public final kq5 e;
    public ComponentName f;
    public final /* synthetic */ vu5 g;

    public ur5(vu5 vu5Var, kq5 kq5Var) {
        this.g = vu5Var;
        this.e = kq5Var;
    }

    public final pb0 a(Executor executor, String str) {
        try {
            Intent intentA = o35.a(this.g.e, this.e);
            this.b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(u65.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                vu5 vu5Var = this.g;
                b93 b93Var = vu5Var.g;
                Context context = vu5Var.e;
                kq5 kq5Var = this.e;
                boolean zX = b93Var.x(context, str, intentA, this, 4225, executor);
                this.c = zX;
                if (zX) {
                    vu5Var.f.sendMessageDelayed(vu5Var.f.obtainMessage(1, kq5Var), vu5Var.i);
                    pb0 pb0Var = pb0.k;
                    StrictMode.setVmPolicy(vmPolicy);
                    return pb0Var;
                }
                this.b = 2;
                try {
                    vu5Var.g.v(vu5Var.e, this);
                } catch (IllegalArgumentException unused) {
                }
                pb0 pb0Var2 = new pb0(16, null, null);
                StrictMode.setVmPolicy(vmPolicy);
                return pb0Var2;
            } catch (Throwable th) {
                StrictMode.setVmPolicy(vmPolicy);
                throw th;
            }
        } catch (c35 e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vu5 vu5Var = this.g;
        synchronized (vu5Var.d) {
            try {
                vu5Var.f.removeMessages(1, this.e);
                this.d = iBinder;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        vu5 vu5Var = this.g;
        synchronized (vu5Var.d) {
            try {
                vu5Var.f.removeMessages(1, this.e);
                this.d = null;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
