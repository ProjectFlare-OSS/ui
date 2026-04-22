package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rv1 {
    private static final /* synthetic */ ax0 $ENTRIES;
    private static final /* synthetic */ rv1[] $VALUES;
    public static final pv1 Companion;
    public static final rv1 ON_ANY;
    public static final rv1 ON_CREATE;
    public static final rv1 ON_DESTROY;
    public static final rv1 ON_PAUSE;
    public static final rv1 ON_RESUME;
    public static final rv1 ON_START;
    public static final rv1 ON_STOP;

    static {
        rv1 rv1Var = new rv1("ON_CREATE", 0);
        ON_CREATE = rv1Var;
        rv1 rv1Var2 = new rv1("ON_START", 1);
        ON_START = rv1Var2;
        rv1 rv1Var3 = new rv1("ON_RESUME", 2);
        ON_RESUME = rv1Var3;
        rv1 rv1Var4 = new rv1("ON_PAUSE", 3);
        ON_PAUSE = rv1Var4;
        rv1 rv1Var5 = new rv1("ON_STOP", 4);
        ON_STOP = rv1Var5;
        rv1 rv1Var6 = new rv1("ON_DESTROY", 5);
        ON_DESTROY = rv1Var6;
        rv1 rv1Var7 = new rv1("ON_ANY", 6);
        ON_ANY = rv1Var7;
        rv1[] rv1VarArr = {rv1Var, rv1Var2, rv1Var3, rv1Var4, rv1Var5, rv1Var6, rv1Var7};
        $VALUES = rv1VarArr;
        $ENTRIES = new bx0(rv1VarArr);
        Companion = new pv1();
    }

    public static rv1 valueOf(String str) {
        return (rv1) Enum.valueOf(rv1.class, str);
    }

    public static rv1[] values() {
        return (rv1[]) $VALUES.clone();
    }

    public final sv1 a() {
        switch (qv1.a[ordinal()]) {
            case 1:
            case 2:
                return sv1.c;
            case 3:
            case 4:
                return sv1.d;
            case 5:
                return sv1.e;
            case 6:
                return sv1.a;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                ki4.a();
                return null;
        }
    }
}
