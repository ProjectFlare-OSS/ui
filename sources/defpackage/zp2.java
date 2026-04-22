package defpackage;

import ads_mobile_sdk.bh0;
import ads_mobile_sdk.d92;
import ads_mobile_sdk.f92;
import ads_mobile_sdk.jo0;
import ads_mobile_sdk.lo0;
import ads_mobile_sdk.rc0;
import android.accounts.Account;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zp2 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ zp2(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iJ = 0;
        gi1 gi1Var = null;
        Scope[] scopeArr = null;
        Account account = null;
        pb0 pb0Var = null;
        ArrayList arrayListQ = null;
        Intent intent = null;
        ArrayList arrayListQ2 = null;
        Bundle bundleK = null;
        String strO = null;
        byte[] bArrL = null;
        String strO2 = null;
        byte[] bArrL2 = null;
        String strO3 = null;
        switch (this.a) {
            case 0:
                return new aq2(parcel.readLong());
            case 1:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.a = parcel.readInt();
                parcelableVolumeInfo.c = parcel.readInt();
                parcelableVolumeInfo.d = parcel.readInt();
                parcelableVolumeInfo.e = parcel.readInt();
                parcelableVolumeInfo.b = parcel.readInt();
                return parcelableVolumeInfo;
            case 2:
                return new PlaybackStateCompat(parcel);
            case 3:
                mu2 mu2Var = new mu2(parcel);
                mu2Var.a = parcel.readInt();
                mu2Var.b = parcel.readInt();
                mu2Var.c = parcel.readInt();
                return mu2Var;
            case 4:
                return new wu2(parcel);
            case 5:
                return new hv2(parcel);
            case 6:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 7:
                n73 n73Var = new n73();
                IBinder strongBinder = parcel.readStrongBinder();
                int i = m73.b;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(gi1.no);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof gi1)) {
                        fi1 fi1Var = new fi1();
                        fi1Var.a = strongBinder;
                        gi1Var = fi1Var;
                    } else {
                        gi1Var = (gi1) iInterfaceQueryLocalInterface;
                    }
                }
                n73Var.a = gi1Var;
                return n73Var;
            case 8:
                return new af3(parcel);
            case 9:
                kq3 kq3Var = new kq3();
                kq3Var.a = parcel.readInt();
                kq3Var.b = parcel.readInt();
                kq3Var.d = parcel.readInt() == 1;
                int i2 = parcel.readInt();
                if (i2 > 0) {
                    int[] iArr = new int[i2];
                    kq3Var.c = iArr;
                    parcel.readIntArray(iArr);
                }
                return kq3Var;
            case 10:
                lq3 lq3Var = new lq3();
                lq3Var.a = parcel.readInt();
                lq3Var.b = parcel.readInt();
                int i3 = parcel.readInt();
                lq3Var.c = i3;
                if (i3 > 0) {
                    int[] iArr2 = new int[i3];
                    lq3Var.d = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i4 = parcel.readInt();
                lq3Var.e = i4;
                if (i4 > 0) {
                    int[] iArr3 = new int[i4];
                    lq3Var.f = iArr3;
                    parcel.readIntArray(iArr3);
                }
                lq3Var.h = parcel.readInt() == 1;
                lq3Var.i = parcel.readInt() == 1;
                lq3Var.j = parcel.readInt() == 1;
                lq3Var.g = parcel.readArrayList(kq3.class.getClassLoader());
                return lq3Var;
            case 11:
                return new pv3(parcel);
            case 12:
                return new w34(parcel);
            case 13:
                int iQ = cf1.Q(parcel);
                while (parcel.dataPosition() < iQ) {
                    int i5 = parcel.readInt();
                    char c = (char) i5;
                    if (c == 1) {
                        strO3 = cf1.o(parcel, i5);
                    } else if (c != 2) {
                        cf1.N(parcel, i5);
                    } else {
                        iJ = cf1.J(parcel, i5);
                    }
                }
                cf1.s(parcel, iQ);
                return new bh0(strO3, iJ);
            case 14:
                int iQ2 = cf1.Q(parcel);
                int iJ2 = 0;
                int iJ3 = 0;
                int iJ4 = 0;
                String strO4 = null;
                String strO5 = null;
                while (parcel.dataPosition() < iQ2) {
                    int i6 = parcel.readInt();
                    char c2 = (char) i6;
                    if (c2 == 1) {
                        iJ2 = cf1.J(parcel, i6);
                    } else if (c2 == 2) {
                        iJ3 = cf1.J(parcel, i6);
                    } else if (c2 == 3) {
                        strO4 = cf1.o(parcel, i6);
                    } else if (c2 == 4) {
                        strO5 = cf1.o(parcel, i6);
                    } else if (c2 != 5) {
                        cf1.N(parcel, i6);
                    } else {
                        iJ4 = cf1.J(parcel, i6);
                    }
                }
                cf1.s(parcel, iQ2);
                return new d92(iJ2, iJ3, iJ4, strO4, strO5);
            case 15:
                int iQ3 = cf1.Q(parcel);
                int iJ5 = 0;
                while (parcel.dataPosition() < iQ3) {
                    int i7 = parcel.readInt();
                    char c3 = (char) i7;
                    if (c3 == 1) {
                        iJ = cf1.J(parcel, i7);
                    } else if (c3 == 2) {
                        bArrL2 = cf1.l(parcel, i7);
                    } else if (c3 != 3) {
                        cf1.N(parcel, i7);
                    } else {
                        iJ5 = cf1.J(parcel, i7);
                    }
                }
                cf1.s(parcel, iQ3);
                return new f92(bArrL2, iJ, iJ5);
            case 16:
                int iQ4 = cf1.Q(parcel);
                String strO6 = null;
                while (parcel.dataPosition() < iQ4) {
                    int i8 = parcel.readInt();
                    char c4 = (char) i8;
                    if (c4 == 1) {
                        iJ = cf1.J(parcel, i8);
                    } else if (c4 == 2) {
                        strO2 = cf1.o(parcel, i8);
                    } else if (c4 != 3) {
                        cf1.N(parcel, i8);
                    } else {
                        strO6 = cf1.o(parcel, i8);
                    }
                }
                cf1.s(parcel, iQ4);
                return new jo0(iJ, strO2, strO6);
            case 17:
                int iQ5 = cf1.Q(parcel);
                while (parcel.dataPosition() < iQ5) {
                    int i9 = parcel.readInt();
                    char c5 = (char) i9;
                    if (c5 == 1) {
                        iJ = cf1.J(parcel, i9);
                    } else if (c5 != 2) {
                        cf1.N(parcel, i9);
                    } else {
                        bArrL = cf1.l(parcel, i9);
                    }
                }
                cf1.s(parcel, iQ5);
                return new lo0(iJ, bArrL);
            case 18:
                int iQ6 = cf1.Q(parcel);
                while (parcel.dataPosition() < iQ6) {
                    int i10 = parcel.readInt();
                    if (((char) i10) != 1) {
                        cf1.N(parcel, i10);
                    } else {
                        strO = cf1.o(parcel, i10);
                    }
                }
                cf1.s(parcel, iQ6);
                return new rc0(strO);
            case 19:
                int iQ7 = cf1.Q(parcel);
                int iJ6 = 0;
                while (parcel.dataPosition() < iQ7) {
                    int i11 = parcel.readInt();
                    char c6 = (char) i11;
                    if (c6 == 1) {
                        iJ = cf1.J(parcel, i11);
                    } else if (c6 == 2) {
                        iJ6 = cf1.J(parcel, i11);
                    } else if (c6 != 3) {
                        cf1.N(parcel, i11);
                    } else {
                        bundleK = cf1.k(parcel, i11);
                    }
                }
                cf1.s(parcel, iQ7);
                return new wb1(iJ, iJ6, bundleK);
            case 20:
                int iQ8 = cf1.Q(parcel);
                while (parcel.dataPosition() < iQ8) {
                    int i12 = parcel.readInt();
                    char c7 = (char) i12;
                    if (c7 == 1) {
                        iJ = cf1.J(parcel, i12);
                    } else if (c7 != 2) {
                        cf1.N(parcel, i12);
                    } else {
                        arrayListQ2 = cf1.q(parcel, i12, p92.CREATOR);
                    }
                }
                cf1.s(parcel, iQ8);
                return new nx3(iJ, arrayListQ2);
            case 21:
                int iQ9 = cf1.Q(parcel);
                int iJ7 = 0;
                while (parcel.dataPosition() < iQ9) {
                    int i13 = parcel.readInt();
                    char c8 = (char) i13;
                    if (c8 == 1) {
                        iJ = cf1.J(parcel, i13);
                    } else if (c8 == 2) {
                        iJ7 = cf1.J(parcel, i13);
                    } else if (c8 != 3) {
                        cf1.N(parcel, i13);
                    } else {
                        intent = (Intent) cf1.m(parcel, i13, Intent.CREATOR);
                    }
                }
                cf1.s(parcel, iQ9);
                return new qz4(iJ, iJ7, intent);
            case 22:
                int iQ10 = cf1.Q(parcel);
                long jK = 0;
                int iJ8 = 0;
                String strO7 = null;
                String strO8 = null;
                String strO9 = null;
                String strO10 = null;
                Uri uri = null;
                String strO11 = null;
                String strO12 = null;
                ArrayList arrayListQ3 = null;
                String strO13 = null;
                String strO14 = null;
                while (parcel.dataPosition() < iQ10) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            iJ8 = cf1.J(parcel, i14);
                            break;
                        case 2:
                            strO7 = cf1.o(parcel, i14);
                            break;
                        case 3:
                            strO8 = cf1.o(parcel, i14);
                            break;
                        case 4:
                            strO9 = cf1.o(parcel, i14);
                            break;
                        case 5:
                            strO10 = cf1.o(parcel, i14);
                            break;
                        case 6:
                            uri = (Uri) cf1.m(parcel, i14, Uri.CREATOR);
                            break;
                        case 7:
                            strO11 = cf1.o(parcel, i14);
                            break;
                        case '\b':
                            jK = cf1.K(parcel, i14);
                            break;
                        case '\t':
                            strO12 = cf1.o(parcel, i14);
                            break;
                        case '\n':
                            arrayListQ3 = cf1.q(parcel, i14, Scope.CREATOR);
                            break;
                        case 11:
                            strO13 = cf1.o(parcel, i14);
                            break;
                        case '\f':
                            strO14 = cf1.o(parcel, i14);
                            break;
                        default:
                            cf1.N(parcel, i14);
                            break;
                    }
                }
                cf1.s(parcel, iQ10);
                return new GoogleSignInAccount(iJ8, strO7, strO8, strO9, strO10, uri, strO11, jK, strO12, arrayListQ3, strO13, strO14);
            case 23:
                int iQ11 = cf1.Q(parcel);
                int iJ9 = 0;
                boolean zH = false;
                boolean zH2 = false;
                boolean zH3 = false;
                ArrayList arrayListQ4 = null;
                Account account2 = null;
                String strO15 = null;
                String strO16 = null;
                String strO17 = null;
                while (parcel.dataPosition() < iQ11) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 1:
                            iJ9 = cf1.J(parcel, i15);
                            break;
                        case 2:
                            arrayListQ4 = cf1.q(parcel, i15, Scope.CREATOR);
                            break;
                        case 3:
                            account2 = (Account) cf1.m(parcel, i15, Account.CREATOR);
                            break;
                        case 4:
                            zH = cf1.H(parcel, i15);
                            break;
                        case 5:
                            zH2 = cf1.H(parcel, i15);
                            break;
                        case 6:
                            zH3 = cf1.H(parcel, i15);
                            break;
                        case 7:
                            strO15 = cf1.o(parcel, i15);
                            break;
                        case '\b':
                            strO16 = cf1.o(parcel, i15);
                            break;
                        case '\t':
                            arrayListQ = cf1.q(parcel, i15, wb1.CREATOR);
                            break;
                        case '\n':
                            strO17 = cf1.o(parcel, i15);
                            break;
                        default:
                            cf1.N(parcel, i15);
                            break;
                    }
                }
                cf1.s(parcel, iQ11);
                return new GoogleSignInOptions(iJ9, arrayListQ4, account2, zH, zH2, zH3, strO15, strO16, GoogleSignInOptions.b(arrayListQ), strO17);
            case 24:
                int iQ12 = cf1.Q(parcel);
                ArrayList<String> arrayList = null;
                String strO18 = null;
                while (parcel.dataPosition() < iQ12) {
                    int i16 = parcel.readInt();
                    char c9 = (char) i16;
                    if (c9 == 1) {
                        int iL = cf1.L(parcel, i16);
                        int iDataPosition = parcel.dataPosition();
                        if (iL == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition + iL);
                            arrayList = arrayListCreateStringArrayList;
                        }
                    } else if (c9 != 2) {
                        cf1.N(parcel, i16);
                    } else {
                        strO18 = cf1.o(parcel, i16);
                    }
                }
                cf1.s(parcel, iQ12);
                return new o05(strO18, arrayList);
            case 25:
                int iQ13 = cf1.Q(parcel);
                a15 a15Var = null;
                while (parcel.dataPosition() < iQ13) {
                    int i17 = parcel.readInt();
                    char c10 = (char) i17;
                    if (c10 == 1) {
                        iJ = cf1.J(parcel, i17);
                    } else if (c10 == 2) {
                        pb0Var = (pb0) cf1.m(parcel, i17, pb0.CREATOR);
                    } else if (c10 != 3) {
                        cf1.N(parcel, i17);
                    } else {
                        a15Var = (a15) cf1.m(parcel, i17, a15.CREATOR);
                    }
                }
                cf1.s(parcel, iQ13);
                return new t05(iJ, pb0Var, a15Var);
            case 26:
                int iQ14 = cf1.Q(parcel);
                long jK2 = 0;
                long jK3 = 0;
                int iJ10 = -1;
                int iJ11 = 0;
                int iJ12 = 0;
                int iJ13 = 0;
                int iJ14 = 0;
                String strO19 = null;
                String strO20 = null;
                while (parcel.dataPosition() < iQ14) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 1:
                            iJ11 = cf1.J(parcel, i18);
                            break;
                        case 2:
                            iJ12 = cf1.J(parcel, i18);
                            break;
                        case 3:
                            iJ13 = cf1.J(parcel, i18);
                            break;
                        case 4:
                            jK2 = cf1.K(parcel, i18);
                            break;
                        case 5:
                            jK3 = cf1.K(parcel, i18);
                            break;
                        case 6:
                            strO19 = cf1.o(parcel, i18);
                            break;
                        case 7:
                            strO20 = cf1.o(parcel, i18);
                            break;
                        case '\b':
                            iJ14 = cf1.J(parcel, i18);
                            break;
                        case '\t':
                            iJ10 = cf1.J(parcel, i18);
                            break;
                        default:
                            cf1.N(parcel, i18);
                            break;
                    }
                }
                cf1.s(parcel, iQ14);
                return new p92(iJ11, iJ12, iJ13, jK2, jK3, strO19, strO20, iJ14, iJ10);
            case 27:
                int iQ15 = cf1.Q(parcel);
                int iJ15 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iQ15) {
                    int i19 = parcel.readInt();
                    char c11 = (char) i19;
                    if (c11 == 1) {
                        iJ = cf1.J(parcel, i19);
                    } else if (c11 == 2) {
                        account = (Account) cf1.m(parcel, i19, Account.CREATOR);
                    } else if (c11 == 3) {
                        iJ15 = cf1.J(parcel, i19);
                    } else if (c11 != 4) {
                        cf1.N(parcel, i19);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) cf1.m(parcel, i19, GoogleSignInAccount.CREATOR);
                    }
                }
                cf1.s(parcel, iQ15);
                return new z05(iJ, account, iJ15, googleSignInAccount);
            case 28:
                int iQ16 = cf1.Q(parcel);
                int iJ16 = 0;
                boolean zH4 = false;
                boolean zH5 = false;
                IBinder iBinderI = null;
                pb0 pb0Var2 = null;
                while (parcel.dataPosition() < iQ16) {
                    int i20 = parcel.readInt();
                    char c12 = (char) i20;
                    if (c12 == 1) {
                        iJ16 = cf1.J(parcel, i20);
                    } else if (c12 == 2) {
                        iBinderI = cf1.I(parcel, i20);
                    } else if (c12 == 3) {
                        pb0Var2 = (pb0) cf1.m(parcel, i20, pb0.CREATOR);
                    } else if (c12 == 4) {
                        zH4 = cf1.H(parcel, i20);
                    } else if (c12 != 5) {
                        cf1.N(parcel, i20);
                    } else {
                        zH5 = cf1.H(parcel, i20);
                    }
                }
                cf1.s(parcel, iQ16);
                return new a15(iJ16, iBinderI, pb0Var2, zH4, zH5);
            default:
                int iQ17 = cf1.Q(parcel);
                int iJ17 = 0;
                int iJ18 = 0;
                while (parcel.dataPosition() < iQ17) {
                    int i21 = parcel.readInt();
                    char c13 = (char) i21;
                    if (c13 == 1) {
                        iJ = cf1.J(parcel, i21);
                    } else if (c13 == 2) {
                        iJ17 = cf1.J(parcel, i21);
                    } else if (c13 == 3) {
                        iJ18 = cf1.J(parcel, i21);
                    } else if (c13 != 4) {
                        cf1.N(parcel, i21);
                    } else {
                        scopeArr = (Scope[]) cf1.p(parcel, i21, Scope.CREATOR);
                    }
                }
                cf1.s(parcel, iQ17);
                return new b15(iJ, iJ17, iJ18, scopeArr);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new aq2[i];
            case 1:
                return new ParcelableVolumeInfo[i];
            case 2:
                return new PlaybackStateCompat[i];
            case 3:
                return new mu2[i];
            case 4:
                return new wu2[i];
            case 5:
                return new hv2[i];
            case 6:
                return new RatingCompat[i];
            case 7:
                return new n73[i];
            case 8:
                return new af3[i];
            case 9:
                return new kq3[i];
            case 10:
                return new lq3[i];
            case 11:
                return new pv3[i];
            case 12:
                return new w34[i];
            case 13:
                return new bh0[i];
            case 14:
                return new d92[i];
            case 15:
                return new f92[i];
            case 16:
                return new jo0[i];
            case 17:
                return new lo0[i];
            case 18:
                return new rc0[i];
            case 19:
                return new wb1[i];
            case 20:
                return new nx3[i];
            case 21:
                return new qz4[i];
            case 22:
                return new GoogleSignInAccount[i];
            case 23:
                return new GoogleSignInOptions[i];
            case 24:
                return new o05[i];
            case 25:
                return new t05[i];
            case 26:
                return new p92[i];
            case 27:
                return new z05[i];
            case 28:
                return new a15[i];
            default:
                return new b15[i];
        }
    }
}
