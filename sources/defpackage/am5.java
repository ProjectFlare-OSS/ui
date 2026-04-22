package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class am5 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public am5(do5 do5Var, AtomicReference atomicReference, String str, String str2, boolean z) {
        this.e = atomicReference;
        this.b = str;
        this.c = str2;
        this.d = z;
        Objects.requireNonNull(do5Var);
        this.f = do5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0153 A[Catch: RuntimeException -> 0x00e2, TryCatch #0 {RuntimeException -> 0x00e2, blocks: (B:54:0x0106, B:56:0x0111, B:59:0x011e, B:61:0x0124, B:63:0x013e, B:66:0x014b, B:69:0x0153, B:72:0x016a, B:74:0x0179, B:73:0x0171, B:75:0x018f, B:77:0x0195, B:79:0x019b, B:81:0x01a1, B:83:0x01a9, B:85:0x01b1, B:87:0x01b9, B:89:0x01bf, B:90:0x01d1, B:28:0x0099, B:30:0x00a1, B:32:0x00a7, B:34:0x00ad, B:36:0x00b3, B:38:0x00bb, B:40:0x00c3, B:42:0x00cb, B:44:0x00d3, B:48:0x00e9, B:50:0x00f7), top: B:102:0x0099 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am5.run():void");
    }

    public am5(ec5 ec5Var, boolean z, Uri uri, String str, String str2) {
        this.d = z;
        this.e = uri;
        this.b = str;
        this.c = str2;
        this.f = ec5Var;
    }

    public am5(AppMeasurementDynamiteService appMeasurementDynamiteService, m85 m85Var, String str, String str2, boolean z) {
        this.e = m85Var;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.f = appMeasurementDynamiteService;
    }

    public am5(yq5 yq5Var, aw5 aw5Var, boolean z, n55 n55Var, Bundle bundle) {
        this.e = aw5Var;
        this.d = z;
        this.b = n55Var;
        this.c = bundle;
        Objects.requireNonNull(yq5Var);
        this.f = yq5Var;
    }
}
