package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p44 implements Executor {
    public static final p44 a;
    public static final Handler b;
    public static final /* synthetic */ p44[] c;

    static {
        p44 p44Var = new p44("INSTANCE", 0);
        a = p44Var;
        c = new p44[]{p44Var};
        b = new Handler(Looper.getMainLooper());
    }

    public static p44 valueOf(String str) {
        return (p44) Enum.valueOf(p44.class, str);
    }

    public static p44[] values() {
        return (p44[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
