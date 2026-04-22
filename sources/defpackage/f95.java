package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f95 extends w61 implements zv1 {
    public static final WeakHashMap W = new WeakHashMap();
    public final ve V = new ve();

    @Override // defpackage.w61
    public final void D(int i, int i2, Intent intent) {
        super.D(i, i2, intent);
        Iterator it = ((Map) this.V.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).c(i, i2, intent);
        }
    }

    @Override // defpackage.w61
    public final void F(Bundle bundle) {
        super.F(bundle);
        this.V.B(bundle);
    }

    @Override // defpackage.w61
    public final void H() {
        this.C = true;
        ve veVar = this.V;
        veVar.b = 5;
        Iterator it = ((Map) veVar.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).getClass();
        }
    }

    @Override // defpackage.w61
    public final void O() {
        this.C = true;
        ve veVar = this.V;
        veVar.b = 3;
        Iterator it = ((Map) veVar.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).e();
        }
    }

    @Override // defpackage.w61
    public final void P(Bundle bundle) {
        this.V.C(bundle);
    }

    @Override // defpackage.w61
    public final void Q() {
        this.C = true;
        ve veVar = this.V;
        veVar.b = 2;
        Iterator it = ((Map) veVar.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).g();
        }
    }

    @Override // defpackage.w61
    public final void R() {
        this.C = true;
        ve veVar = this.V;
        veVar.b = 4;
        Iterator it = ((Map) veVar.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).h();
        }
    }

    @Override // defpackage.zv1
    public final void a(String str, uv1 uv1Var) {
        this.V.A(str, uv1Var);
    }

    @Override // defpackage.zv1
    public final uv1 e(Class cls, String str) {
        return (uv1) cls.cast(((Map) this.V.c).get(str));
    }

    @Override // defpackage.w61
    public final void m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.m(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.V.c).values().iterator();
        while (it.hasNext()) {
            ((uv1) it.next()).getClass();
        }
    }
}
