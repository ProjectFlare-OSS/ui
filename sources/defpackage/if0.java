package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class if0 {
    public static final if0 a;
    public static final if0 b;
    public static final if0 c;
    public static final if0 d;
    public static final if0 e;
    public static final /* synthetic */ if0[] f;

    static {
        if0 if0Var = new if0("CPU_ACQUIRED", 0);
        a = if0Var;
        if0 if0Var2 = new if0("BLOCKING", 1);
        b = if0Var2;
        if0 if0Var3 = new if0("PARKING", 2);
        c = if0Var3;
        if0 if0Var4 = new if0("DORMANT", 3);
        d = if0Var4;
        if0 if0Var5 = new if0("TERMINATED", 4);
        e = if0Var5;
        f = new if0[]{if0Var, if0Var2, if0Var3, if0Var4, if0Var5};
    }

    public static if0 valueOf(String str) {
        return (if0) Enum.valueOf(if0.class, str);
    }

    public static if0[] values() {
        return (if0[]) f.clone();
    }
}
