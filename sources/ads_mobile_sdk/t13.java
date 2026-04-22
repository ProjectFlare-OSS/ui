package ads_mobile_sdk;

import android.os.Process;
import defpackage.sp3;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t13 implements ThreadFactory {
    public final String a;
    public Integer b;
    public final AtomicInteger c;

    public t13(Integer num, String str) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = new AtomicInteger(1);
    }

    public static final void a(Integer num, Runnable runnable) {
        runnable.getClass();
        sp3 sp3Var = fp0.a;
        fp0.a(new s13(num));
        Process.setThreadPriority(num.intValue());
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        runnable.getClass();
        String str = "GMA(" + this.a + ") " + this.c.getAndIncrement();
        Integer num = this.b;
        if (num != null) {
            return new Thread(new defpackage.z73(7, num, runnable), str);
        }
        sp3 sp3Var = fp0.a;
        fp0.a(r13.a);
        return new Thread(runnable, str);
    }
}
