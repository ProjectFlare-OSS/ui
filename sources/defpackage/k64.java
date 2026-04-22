package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k64 {
    public static final k64 a;
    public static final k64 b;
    public static final /* synthetic */ k64[] c;

    static {
        k64 k64Var = new k64("SUCCESS", 0);
        a = k64Var;
        k64 k64Var2 = new k64("END_OF_BODY", 1);
        b = k64Var2;
        c = new k64[]{k64Var, k64Var2};
    }

    public static k64[] values() {
        return (k64[]) c.clone();
    }
}
