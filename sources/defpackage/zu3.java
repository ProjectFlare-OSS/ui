package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zu3 {
    public static final zu3 a;
    public static final zu3 b;
    public static final zu3 c;
    public static final zu3 d;
    public static final zu3 e;
    public static final /* synthetic */ zu3[] f;

    static {
        zu3 zu3Var = new zu3("END", 0);
        a = zu3Var;
        zu3 zu3Var2 = new zu3("ROLLBACK", 1);
        b = zu3Var2;
        zu3 zu3Var3 = new zu3("BEGIN_EXCLUSIVE", 2);
        c = zu3Var3;
        zu3 zu3Var4 = new zu3("BEGIN_IMMEDIATE", 3);
        d = zu3Var4;
        zu3 zu3Var5 = new zu3("BEGIN_DEFERRED", 4);
        e = zu3Var5;
        f = new zu3[]{zu3Var, zu3Var2, zu3Var3, zu3Var4, zu3Var5};
    }

    public static zu3 valueOf(String str) {
        return (zu3) Enum.valueOf(zu3.class, str);
    }

    public static zu3[] values() {
        return (zu3[]) f.clone();
    }
}
