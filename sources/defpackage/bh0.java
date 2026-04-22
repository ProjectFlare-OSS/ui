package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bh0 extends ContentObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh0(gu3 gu3Var) {
        super(new Handler());
        this.a = 0;
        this.b = gu3Var;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Cursor cursor;
        ee0 ee0Var = null;
        switch (this.a) {
            case 0:
                gu3 gu3Var = (gu3) this.b;
                if (!gu3Var.b || (cursor = gu3Var.c) == null || cursor.isClosed()) {
                    return;
                }
                gu3Var.a = gu3Var.c.requery();
                return;
            case 1:
                cb1 cb1Var = cb1.a;
                nm0 nm0Var = pp0.a;
                mk5.T(cb1Var, v22.a, new b0((oe) this.b, ee0Var, 4), 2);
                return;
            case 2:
                fc4 fc4Var = (fc4) this.b;
                Iterator it = fc4Var.c.keySet().iterator();
                while (it.hasNext()) {
                    fc4Var.d(((Number) it.next()).intValue(), true);
                }
                return;
            case 3:
            default:
                super.onChange(z);
                return;
            case 4:
                ((AtomicBoolean) ((w80) this.b).e).set(true);
                return;
            case 5:
                el5 el5Var = (el5) this.b;
                synchronized (el5Var.f) {
                    el5Var.g = null;
                    el5Var.c.run();
                    break;
                }
                synchronized (el5Var) {
                    try {
                        Iterator it2 = el5Var.h.iterator();
                        if (it2.hasNext()) {
                            if (it2.next() != null) {
                                throw new ClassCastException();
                            }
                            throw null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh0(w80 w80Var) {
        super(null);
        this.a = 4;
        Objects.requireNonNull(w80Var);
        this.b = w80Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh0(lx lxVar, Handler handler) {
        super(handler);
        this.a = 3;
        this.b = lxVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bh0(int i, Object obj) {
        super(null);
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        switch (this.a) {
            case 3:
                ((lx) this.b).l(y44.a);
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}
