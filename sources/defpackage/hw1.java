package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hw1 extends Service implements bw1 {
    public final jo2 a = new jo2(this);

    @Override // defpackage.bw1
    public final tv1 getLifecycle() {
        return (dw1) this.a.c;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        jo2 jo2Var = this.a;
        jo2Var.getClass();
        jo2Var.z(rv1.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        jo2 jo2Var = this.a;
        jo2Var.getClass();
        jo2Var.z(rv1.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        jo2 jo2Var = this.a;
        jo2Var.getClass();
        jo2Var.z(rv1.ON_STOP);
        jo2Var.z(rv1.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        jo2 jo2Var = this.a;
        jo2Var.getClass();
        jo2Var.z(rv1.ON_START);
        super.onStart(intent, i);
    }
}
