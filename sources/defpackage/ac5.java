package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ac5 extends k25 {
    public final IBinder g;
    public final /* synthetic */ ir h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac5(ir irVar, int i, IBinder iBinder, Bundle bundle) {
        super(irVar, i, bundle);
        this.h = irVar;
        this.g = iBinder;
    }

    @Override // defpackage.k25
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            n95.j(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            ir irVar = this.h;
            if (!irVar.getServiceDescriptor().equals(interfaceDescriptor)) {
                String serviceDescriptor = irVar.getServiceDescriptor();
                StringBuilder sb = new StringBuilder(String.valueOf(serviceDescriptor).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(serviceDescriptor);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface iInterfaceCreateServiceInterface = irVar.createServiceInterface(iBinder);
            if (iInterfaceCreateServiceInterface == null || !(irVar.zze(2, 4, iInterfaceCreateServiceInterface) || irVar.zze(3, 4, iInterfaceCreateServiceInterface))) {
                return false;
            }
            irVar.zzn(null);
            er erVarZzk = irVar.zzk();
            Bundle connectionHint = irVar.getConnectionHint();
            if (erVarZzk == null) {
                return true;
            }
            irVar.zzk().onConnected(connectionHint);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // defpackage.k25
    public final void b(pb0 pb0Var) {
        ir irVar = this.h;
        if (irVar.zzl() != null) {
            irVar.zzl().onConnectionFailed(pb0Var);
        }
        irVar.onConnectionFailed(pb0Var);
    }
}
