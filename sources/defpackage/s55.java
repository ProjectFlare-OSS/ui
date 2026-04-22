package defpackage;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s55 {
    public final rd a;
    public boolean b;
    public long c;
    public long d;

    public s55(rd rdVar) {
        if (rdVar != null) {
            this.a = rdVar;
        } else {
            ki4.q("ticker");
            throw null;
        }
    }

    public final void a() {
        if (this.b) {
            xw.p("This stopwatch is already running.");
        } else {
            this.b = true;
            this.d = this.a.I();
        }
    }

    public final String toString() {
        String str;
        long jI = this.b ? (this.a.I() - this.d) + this.c : this.c;
        TimeUnit timeUnit = jI / 86400000000000L > 0 ? TimeUnit.DAYS : jI / 3600000000000L > 0 ? TimeUnit.HOURS : jI / 60000000000L > 0 ? TimeUnit.MINUTES : jI / 1000000000 > 0 ? TimeUnit.SECONDS : jI / 1000000 > 0 ? TimeUnit.MILLISECONDS : jI / 1000 > 0 ? TimeUnit.MICROSECONDS : TimeUnit.NANOSECONDS;
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jI / r2.convert(1L, timeUnit)));
        switch (q55.a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return s82.y(str2, " ", str);
    }
}
