package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import defpackage.k73;
import defpackage.ki4;
import defpackage.kr2;
import defpackage.n95;
import defpackage.nl1;
import defpackage.qr;
import defpackage.y8;
import defpackage.zz4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasePendingResult<R extends k73> extends nl1 {
    public static final y8 q = new y8(13);
    public k73 l;
    public Status m;
    public volatile boolean n;
    public boolean o;
    public final Object h = new Object();
    public final CountDownLatch i = new CountDownLatch(1);
    public final ArrayList j = new ArrayList();
    public final AtomicReference k = new AtomicReference();
    public boolean p = false;

    public BasePendingResult(zz4 zz4Var) {
        new qr(zz4Var != null ? zz4Var.a.f : Looper.getMainLooper(), 1);
        new WeakReference(zz4Var);
    }

    public final void U(kr2 kr2Var) {
        synchronized (this.h) {
            try {
                if (X()) {
                    kr2Var.a(this.m);
                } else {
                    this.j.add(kr2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract k73 V(Status status);

    public final void W(Status status) {
        synchronized (this.h) {
            try {
                if (!X()) {
                    Y(V(status));
                    this.o = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean X() {
        return this.i.getCount() == 0;
    }

    public final void Y(k73 k73Var) {
        synchronized (this.h) {
            try {
                if (this.o) {
                    return;
                }
                X();
                n95.l("Results have already been set", !X());
                n95.l("Result has already been consumed", !this.n);
                this.l = k73Var;
                this.m = k73Var.e();
                this.i.countDown();
                ArrayList arrayList = this.j;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((kr2) arrayList.get(i)).a(this.m);
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nl1
    public final k73 j() {
        k73 k73Var;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        n95.l("Result has already been consumed.", !this.n);
        try {
            if (!this.i.await(0L, timeUnit)) {
                W(Status.m);
            }
        } catch (InterruptedException unused) {
            W(Status.k);
        }
        n95.l("Result is not ready.", X());
        synchronized (this.h) {
            n95.l("Result has already been consumed.", !this.n);
            n95.l("Result is not ready.", X());
            k73Var = this.l;
            this.l = null;
            this.n = true;
        }
        if (this.k.getAndSet(null) == null) {
            n95.j(k73Var);
            return k73Var;
        }
        ki4.p();
        return null;
    }
}
