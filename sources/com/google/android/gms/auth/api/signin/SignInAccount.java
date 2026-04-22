package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.e15;
import defpackage.n95;
import defpackage.o2;
import defpackage.rd;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SignInAccount extends o2 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new e15(0);
    public final String f;
    public final GoogleSignInAccount g;
    public final String h;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.g = googleSignInAccount;
        n95.h(str, "8.3 and 8.4 SDKs require non-null email");
        this.f = str;
        n95.h(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.h = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.F(parcel, 4, this.f);
        rd.E(parcel, 7, this.g, i);
        rd.F(parcel, 8, this.h);
        rd.M(parcel, iL);
    }
}
