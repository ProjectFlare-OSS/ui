package defpackage;

import android.os.Trace;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gv0 implements Runnable {
    public static final /* synthetic */ gv0 b = new gv0(2);
    public static final /* synthetic */ gv0 c = new gv0(3);
    public final /* synthetic */ int a;

    public /* synthetic */ gv0(int i) {
        this.a = i;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    Method method = m14.b;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (cv0.c()) {
                        cv0.a().d();
                        break;
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    Method method2 = m14.b;
                    Trace.endSection();
                    throw th;
                }
            case 1:
                return;
            case 2:
                hm5.i.incrementAndGet();
                return;
            default:
                hm5.i.incrementAndGet();
                return;
        }
    }
}
