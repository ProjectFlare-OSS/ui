package ads_mobile_sdk;

import android.location.Location;
import defpackage.i72;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rf1 implements i72 {
    public final Set a;
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;
    public final Location f;

    public rf1(Set set, boolean z, int i, int i2, String str, Location location) {
        this.a = set;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.e = str;
        this.f = location;
    }

    public /* synthetic */ rf1(Set set, boolean z, int i, int i2, String str) {
        this(set, z, i, i2, str, null);
    }
}
