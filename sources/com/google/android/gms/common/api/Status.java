package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.e15;
import defpackage.k73;
import defpackage.l92;
import defpackage.mk5;
import defpackage.o2;
import defpackage.pb0;
import defpackage.rd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends o2 implements k73, ReflectedParcelable {
    public final int f;
    public final String g;
    public final PendingIntent h;
    public final pb0 i;
    public static final Status j = new Status(0, null, null, null);
    public static final Status k = new Status(14, null, null, null);
    public static final Status l = new Status(8, null, null, null);
    public static final Status m = new Status(15, null, null, null);
    public static final Status n = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new e15(15);

    public Status(int i, String str, PendingIntent pendingIntent, pb0 pb0Var) {
        this.f = i;
        this.g = str;
        this.h = pendingIntent;
        this.i = pb0Var;
    }

    @Override // defpackage.k73
    public final Status e() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f == status.f && mk5.A(this.g, status.g) && mk5.A(this.h, status.h) && mk5.A(this.i, status.i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f), this.g, this.h, this.i});
    }

    public final String toString() {
        l92 l92Var = new l92(this);
        String string = this.g;
        if (string == null) {
            int i = this.f;
            switch (i) {
                case -1:
                    string = "SUCCESS_CACHE";
                    break;
                case 0:
                    string = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
                    sb.append("unknown status code: ");
                    sb.append(i);
                    string = sb.toString();
                    break;
                case 2:
                    string = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    string = "SERVICE_DISABLED";
                    break;
                case 4:
                    string = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    string = "INVALID_ACCOUNT";
                    break;
                case 6:
                    string = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    string = "NETWORK_ERROR";
                    break;
                case 8:
                    string = "INTERNAL_ERROR";
                    break;
                case 10:
                    string = "DEVELOPER_ERROR";
                    break;
                case 13:
                    string = "ERROR";
                    break;
                case 14:
                    string = "INTERRUPTED";
                    break;
                case 15:
                    string = "TIMEOUT";
                    break;
                case 16:
                    string = "CANCELED";
                    break;
                case 17:
                    string = "API_NOT_CONNECTED";
                    break;
                case 18:
                    string = "DEAD_CLIENT";
                    break;
                case 19:
                    string = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    string = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    string = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    string = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        l92Var.g(string, "statusCode");
        l92Var.g(this.h, "resolution");
        return l92Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f);
        rd.F(parcel, 2, this.g);
        rd.E(parcel, 3, this.h, i);
        rd.E(parcel, 4, this.i, i);
        rd.M(parcel, iL);
    }
}
