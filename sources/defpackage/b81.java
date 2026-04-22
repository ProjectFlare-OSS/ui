package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b81 implements xd1, qc3, za4 {
    public final w61 a;
    public final ya4 b;
    public dw1 c = null;
    public l92 d = null;

    public b81(w61 w61Var, ya4 ya4Var) {
        this.a = w61Var;
        this.b = ya4Var;
    }

    public final void a(rv1 rv1Var) {
        this.c.e(rv1Var);
    }

    public final void b() {
        if (this.c == null) {
            this.c = new dw1(this);
            pc3 pc3Var = new pc3(this, new b7(11, this));
            this.d = new l92(pc3Var);
            pc3Var.a();
        }
    }

    @Override // defpackage.xd1
    public final pb2 c() {
        Application application;
        w61 w61Var = this.a;
        Context applicationContext = w61Var.W().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        pb2 pb2Var = new pb2(0);
        LinkedHashMap linkedHashMap = pb2Var.a;
        if (application != null) {
            linkedHashMap.put(va4.d, application);
        }
        linkedHashMap.put(k85.d, w61Var);
        linkedHashMap.put(k85.e, this);
        Bundle bundle = w61Var.f;
        if (bundle != null) {
            linkedHashMap.put(k85.f, bundle);
        }
        return pb2Var;
    }

    @Override // defpackage.bw1
    public final tv1 getLifecycle() {
        b();
        return this.c;
    }

    @Override // defpackage.qc3
    public final oc3 getSavedStateRegistry() {
        b();
        return (oc3) this.d.c;
    }

    @Override // defpackage.za4
    public final ya4 getViewModelStore() {
        b();
        return this.b;
    }
}
