package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ta5 implements ServiceConnection {
    public final int a;
    public final /* synthetic */ ir b;

    public ta5(ir irVar, int i) {
        this.b = irVar;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ir irVar = this.b;
        if (iBinder == null) {
            irVar.zzf(16);
            return;
        }
        synchronized (irVar.zzh()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                irVar.zzi((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof rh1)) ? new o25(iBinder) : (rh1) iInterfaceQueryLocalInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.zzb(0, null, this.a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ir irVar = this.b;
        synchronized (irVar.zzh()) {
            irVar.zzi(null);
        }
        ir irVar2 = this.b;
        int i = this.a;
        Handler handler = irVar2.zzb;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}
