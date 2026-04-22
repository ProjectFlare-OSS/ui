package defpackage;

import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ce5 extends oz4 implements ee5 {
    @Override // defpackage.ee5
    public final void z(List list) {
        Parcel parcelH = H();
        parcelH.writeTypedList(list);
        J(parcelH);
    }
}
