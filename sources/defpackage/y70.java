package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y70 {
    public static final y70 a;
    public static final /* synthetic */ y70[] b;

    /* JADX INFO: Fake field, exist only in values array */
    y70 EF0;

    static {
        y70 y70Var = new y70("NOT_SET", 0);
        y70 y70Var2 = new y70("EVENT_OVERRIDE", 1);
        a = y70Var2;
        b = new y70[]{y70Var, y70Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, y70Var);
        sparseArray.put(5, y70Var2);
    }

    public static y70 valueOf(String str) {
        return (y70) Enum.valueOf(y70.class, str);
    }

    public static y70[] values() {
        return (y70[]) b.clone();
    }
}
