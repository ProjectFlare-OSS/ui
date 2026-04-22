package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u95 extends o2 {
    public static final Parcelable.Creator<u95> CREATOR = new e15(14);
    public final int f;
    public final String g;
    public final Intent h;

    public u95(int i, String str, Intent intent) {
        this.f = i;
        this.g = str;
        this.h = intent;
    }

    public static u95 a(Activity activity) {
        return new u95(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u95)) {
            return false;
        }
        u95 u95Var = (u95) obj;
        return this.f == u95Var.f && Objects.equals(this.g, u95Var.g) && Objects.equals(this.h, u95Var.h);
    }

    public final int hashCode() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f);
        rd.F(parcel, 2, this.g);
        rd.E(parcel, 3, this.h, i);
        rd.M(parcel, iL);
    }
}
