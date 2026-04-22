package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nr implements lr {
    public final ds1 a;
    public float b = -1.0f;

    public nr(List list) {
        this.a = (ds1) list.get(0);
    }

    @Override // defpackage.lr
    public final boolean d(float f) {
        if (this.b == f) {
            return true;
        }
        this.b = f;
        return false;
    }

    @Override // defpackage.lr
    public final ds1 f() {
        return this.a;
    }

    @Override // defpackage.lr
    public final boolean g(float f) {
        return !this.a.c();
    }

    @Override // defpackage.lr
    public final float i() {
        return this.a.a();
    }

    @Override // defpackage.lr
    public final boolean isEmpty() {
        return false;
    }

    @Override // defpackage.lr
    public final float j() {
        return this.a.b();
    }
}
