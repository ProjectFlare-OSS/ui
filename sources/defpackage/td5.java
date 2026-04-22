package defpackage;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class td5 extends Exception {
    public final int a;

    public td5(int i, String str) {
        super(str);
        this.a = i;
    }

    public final y75 a() {
        if (getCause() == null) {
            Log.w("UserMessagingPlatform", super.getMessage());
        } else {
            Log.w("UserMessagingPlatform", super.getMessage(), getCause());
        }
        return new y75(this.a, super.getMessage());
    }

    public td5(int i, String str, IOException iOException) {
        super(str, iOException);
        this.a = i;
    }
}
