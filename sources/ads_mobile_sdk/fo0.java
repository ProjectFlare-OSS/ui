package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import defpackage.e25;
import defpackage.fr;
import defpackage.hn4;
import defpackage.qx4;
import defpackage.yl4;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fo0 implements defpackage.er, fr {
    public final go0 a;
    public final String b;
    public final String c;
    public final wh d;
    public final int e = 1;
    public final LinkedBlockingQueue f;
    public final HandlerThread g;
    public final qx4 h;
    public final long i;

    public fo0(Context context, wh whVar, String str, String str2, qx4 qx4Var) {
        this.b = str;
        this.d = whVar;
        this.c = str2;
        this.h = qx4Var;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.g = handlerThread;
        handlerThread.start();
        this.i = System.currentTimeMillis();
        this.a = new go0(context, handlerThread.getLooper(), this, this, 19621000);
        this.f = new LinkedBlockingQueue();
        a();
    }

    public final void a(int i, long j, Exception exc) {
        qx4 qx4Var = this.h;
        if (qx4Var != null) {
            qx4Var.a(i, System.currentTimeMillis() - j, exc);
        }
    }

    @Override // defpackage.er
    public final void onConnected(Bundle bundle) {
        hn4 hn4Var;
        go0 go0Var;
        try {
            hn4Var = (hn4) this.a.getService();
        } catch (DeadObjectException | IllegalStateException unused) {
            hn4Var = null;
        }
        if (hn4Var != null) {
            try {
                d92 d92Var = new d92(1, this.e, this.d.a, this.b, this.c);
                yl4 yl4Var = (yl4) hn4Var;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(yl4Var.b);
                int i = e25.a;
                parcelObtain.writeInt(1);
                d92Var.writeToParcel(parcelObtain, 0);
                Parcel parcelA = yl4Var.a(parcelObtain, 3);
                f92 f92VarCreateFromParcel = parcelA.readInt() == 0 ? null : f92.CREATOR.createFromParcel(parcelA);
                parcelA.recycle();
                a(5011, this.i, null);
                this.f.put(f92VarCreateFromParcel);
                go0Var = this.a;
            } catch (Throwable th) {
                try {
                    a(2010, this.i, new Exception(th));
                } finally {
                    go0 go0Var2 = this.a;
                    if (go0Var2 != null && (go0Var2.isConnected() || this.a.isConnecting())) {
                        this.a.disconnect();
                    }
                    this.g.quit();
                }
            }
            if (go0Var != null && (go0Var.isConnected() || this.a.isConnecting())) {
            }
        }
    }

    @Override // defpackage.fr
    public final void onConnectionFailed(defpackage.pb0 pb0Var) {
        try {
            a(4012, this.i, null);
            this.f.put(new f92(null, 1, 1));
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.er
    public final void onConnectionSuspended(int i) {
        try {
            a(4011, this.i, null);
            this.f.put(new f92(null, 1, 1));
        } catch (InterruptedException unused) {
        }
    }

    public final void a() {
        this.a.checkAvailabilityAndConnect();
    }
}
