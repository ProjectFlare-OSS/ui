package defpackage;

import android.content.res.TypedArray;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qw0 {
    public final SparseArray a = new SparseArray();
    public final rw0 b;
    public final int c;
    public final int d;

    public qw0(rw0 rw0Var, jo2 jo2Var) {
        this.b = rw0Var;
        TypedArray typedArray = (TypedArray) jo2Var.b;
        this.c = typedArray.getResourceId(28, 0);
        this.d = typedArray.getResourceId(53, 0);
    }
}
