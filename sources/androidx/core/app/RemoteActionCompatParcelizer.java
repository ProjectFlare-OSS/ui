package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.t84;
import defpackage.u84;
import defpackage.v84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(t84 t84Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        v84 v84VarH = remoteActionCompat.a;
        boolean z = true;
        if (t84Var.e(1)) {
            v84VarH = t84Var.h();
        }
        remoteActionCompat.a = (IconCompat) v84VarH;
        CharSequence charSequence = remoteActionCompat.b;
        if (t84Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((u84) t84Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (t84Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((u84) t84Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) t84Var.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (t84Var.e(5)) {
            z2 = ((u84) t84Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!t84Var.e(6)) {
            z = z3;
        } else if (((u84) t84Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, t84 t84Var) {
        t84Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        t84Var.i(1);
        t84Var.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        t84Var.i(2);
        Parcel parcel = ((u84) t84Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        t84Var.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        t84Var.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        t84Var.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        t84Var.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
