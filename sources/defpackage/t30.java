package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t30 {
    public static final t30 a;
    public static final /* synthetic */ t30[] b;

    /* JADX INFO: Fake field, exist only in values array */
    t30 EF0;

    static {
        t30 t30Var = new t30("NONE", 0);
        t30 t30Var2 = new t30("ALL_JSON_OBJECTS", 1);
        t30 t30Var3 = new t30("POLYMORPHIC", 2);
        a = t30Var3;
        b = new t30[]{t30Var, t30Var2, t30Var3};
    }

    public static t30 valueOf(String str) {
        return (t30) Enum.valueOf(t30.class, str);
    }

    public static t30[] values() {
        return (t30[]) b.clone();
    }
}
