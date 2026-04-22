package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b55 extends i43 {
    public final /* synthetic */ ir a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b55(ir irVar, Looper looper) {
        super(looper, 4);
        this.a = irVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        k25 k25Var;
        ir irVar = this.a;
        int i = irVar.zzd.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (k25Var = (k25) message.obj) != null) {
                synchronized (k25Var) {
                    k25Var.a = null;
                }
                ir irVar2 = k25Var.c;
                synchronized (irVar2.zzj()) {
                    irVar2.zzj().remove(k25Var);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || ((i3 == 4 && !irVar.enableLocalFallback()) || message.what == 5)) && !irVar.isConnecting()) {
            k25 k25Var2 = (k25) message.obj;
            if (k25Var2 != null) {
                synchronized (k25Var2) {
                    k25Var2.a = null;
                }
                ir irVar3 = k25Var2.c;
                synchronized (irVar3.zzj()) {
                    irVar3.zzj().remove(k25Var2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            irVar.zzn(new pb0(message.arg2, null, null));
            if (irVar.zzg() && !irVar.zzo()) {
                irVar.zzd(3, null);
                return;
            }
            pb0 pb0VarZzm = irVar.zzm() != null ? irVar.zzm() : new pb0(8, null, null);
            irVar.zzc.a(pb0VarZzm);
            irVar.onConnectionFailed(pb0VarZzm);
            return;
        }
        if (i4 == 5) {
            pb0 pb0VarZzm2 = irVar.zzm() != null ? irVar.zzm() : new pb0(8, null, null);
            irVar.zzc.a(pb0VarZzm2);
            irVar.onConnectionFailed(pb0VarZzm2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            pb0 pb0Var = new pb0(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            irVar.zzc.a(pb0Var);
            irVar.onConnectionFailed(pb0Var);
            return;
        }
        if (i4 == 6) {
            irVar.zzd(5, null);
            if (irVar.zzk() != null) {
                irVar.zzk().onConnectionSuspended(message.arg2);
            }
            irVar.onConnectionSuspended(message.arg2);
            irVar.zze(5, 1, null);
            return;
        }
        if (i4 == 2 && !irVar.isConnected()) {
            k25 k25Var3 = (k25) message.obj;
            if (k25Var3 != null) {
                synchronized (k25Var3) {
                    k25Var3.a = null;
                }
                ir irVar4 = k25Var3.c;
                synchronized (irVar4.zzj()) {
                    irVar4.zzj().remove(k25Var3);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 34);
            sb.append("Don't know how to handle message: ");
            sb.append(i5);
            Log.wtf("GmsClient", sb.toString(), new Exception());
            return;
        }
        k25 k25Var4 = (k25) message.obj;
        synchronized (k25Var4) {
            try {
                bool = k25Var4.a;
                if (k25Var4.b) {
                    String string = k25Var4.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 47);
                    sb2.append("Callback proxy ");
                    sb2.append(string);
                    sb2.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb2.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            ir irVar5 = k25Var4.f;
            int i6 = k25Var4.d;
            if (i6 != 0) {
                irVar5.zzd(1, null);
                Bundle bundle = k25Var4.e;
                k25Var4.b(new pb0(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!k25Var4.a()) {
                irVar5.zzd(1, null);
                k25Var4.b(new pb0(8, null, null));
            }
        }
        synchronized (k25Var4) {
            k25Var4.b = true;
        }
        synchronized (k25Var4) {
            k25Var4.a = null;
        }
        ir irVar6 = k25Var4.c;
        synchronized (irVar6.zzj()) {
            irVar6.zzj().remove(k25Var4);
        }
    }
}
