package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gp0 implements Executor {
    public static final gp0 a;
    public static final /* synthetic */ gp0[] b;

    static {
        gp0 gp0Var = new gp0("INSTANCE", 0);
        a = gp0Var;
        b = new gp0[]{gp0Var};
    }

    public static gp0 valueOf(String str) {
        return (gp0) Enum.valueOf(gp0.class, str);
    }

    public static gp0[] values() {
        return (gp0[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
