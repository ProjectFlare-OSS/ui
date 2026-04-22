package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e15 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ e15(int i) {
        this.a = i;
    }

    public static void a(ra1 ra1Var, Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        int i2 = ra1Var.f;
        rd.J(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = ra1Var.g;
        rd.J(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = ra1Var.h;
        rd.J(parcel, 3, 4);
        parcel.writeInt(i4);
        rd.F(parcel, 4, ra1Var.i);
        rd.D(parcel, 5, ra1Var.j);
        rd.G(parcel, 6, ra1Var.k, i);
        rd.B(parcel, 7, ra1Var.l);
        rd.E(parcel, 8, ra1Var.m, i);
        rd.G(parcel, 10, ra1Var.n, i);
        rd.G(parcel, 11, ra1Var.o, i);
        boolean z = ra1Var.p;
        rd.J(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = ra1Var.q;
        rd.J(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = ra1Var.r;
        rd.J(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        rd.F(parcel, 15, ra1Var.s);
        rd.M(parcel, iL);
    }

    public static void b(p55 p55Var, Parcel parcel, int i) {
        String str = p55Var.f;
        int iL = rd.L(parcel, 20293);
        rd.F(parcel, 2, str);
        rd.E(parcel, 3, p55Var.g, i);
        rd.F(parcel, 4, p55Var.h);
        long j = p55Var.i;
        rd.J(parcel, 5, 8);
        parcel.writeLong(j);
        rd.M(parcel, iL);
    }

    public static void c(bu5 bu5Var, Parcel parcel) {
        int i = bu5Var.f;
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(i);
        rd.F(parcel, 2, bu5Var.g);
        long j = bu5Var.h;
        rd.J(parcel, 3, 8);
        parcel.writeLong(j);
        Long l = bu5Var.i;
        if (l != null) {
            rd.J(parcel, 4, 8);
            parcel.writeLong(l.longValue());
        }
        rd.F(parcel, 6, bu5Var.j);
        rd.F(parcel, 7, bu5Var.k);
        Double d = bu5Var.l;
        if (d != null) {
            rd.J(parcel, 8, 8);
            parcel.writeDouble(d.doubleValue());
        }
        rd.M(parcel, iL);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        String strO = "";
        long jK = 0;
        int iJ = 0;
        GoogleSignInAccount googleSignInAccount = null;
        ArrayList arrayListQ = null;
        String strO2 = null;
        Bundle bundleK = null;
        String strO3 = null;
        String strO4 = null;
        String strO5 = null;
        String strO6 = null;
        Bundle bundleK2 = null;
        Bundle bundleK3 = null;
        String strO7 = null;
        switch (this.a) {
            case 0:
                int iQ = cf1.Q(parcel);
                String strO8 = "";
                while (parcel.dataPosition() < iQ) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 4) {
                        strO = cf1.o(parcel, i);
                    } else if (c == 7) {
                        googleSignInAccount = (GoogleSignInAccount) cf1.m(parcel, i, GoogleSignInAccount.CREATOR);
                    } else if (c != '\b') {
                        cf1.N(parcel, i);
                    } else {
                        strO8 = cf1.o(parcel, i);
                    }
                }
                cf1.s(parcel, iQ);
                return new SignInAccount(strO, googleSignInAccount, strO8);
            case 1:
                int iQ2 = cf1.Q(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iQ2) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 2) {
                        strO7 = cf1.o(parcel, i2);
                    } else if (c2 != 5) {
                        cf1.N(parcel, i2);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) cf1.m(parcel, i2, GoogleSignInOptions.CREATOR);
                    }
                }
                cf1.s(parcel, iQ2);
                return new SignInConfiguration(strO7, googleSignInOptions);
            case 2:
                int iQ3 = cf1.Q(parcel);
                int iJ2 = 0;
                int iJ3 = 0;
                PendingIntent pendingIntent = null;
                String strO9 = null;
                Integer numValueOf = null;
                while (parcel.dataPosition() < iQ3) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 1) {
                        iJ2 = cf1.J(parcel, i3);
                    } else if (c3 == 2) {
                        iJ3 = cf1.J(parcel, i3);
                    } else if (c3 == 3) {
                        pendingIntent = (PendingIntent) cf1.m(parcel, i3, PendingIntent.CREATOR);
                    } else if (c3 == 4) {
                        strO9 = cf1.o(parcel, i3);
                    } else if (c3 != 5) {
                        cf1.N(parcel, i3);
                    } else {
                        int iL = cf1.L(parcel, i3);
                        if (iL == 0) {
                            numValueOf = null;
                        } else {
                            cf1.V(parcel, iL, 4);
                            numValueOf = Integer.valueOf(parcel.readInt());
                        }
                    }
                }
                cf1.s(parcel, iQ3);
                return new pb0(iJ2, iJ3, pendingIntent, strO9, numValueOf);
            case 3:
                int iQ4 = cf1.Q(parcel);
                int iJ4 = 0;
                int iJ5 = 0;
                int iJ6 = 0;
                boolean zH = false;
                boolean zH2 = false;
                while (parcel.dataPosition() < iQ4) {
                    int i4 = parcel.readInt();
                    char c4 = (char) i4;
                    if (c4 == 1) {
                        iJ4 = cf1.J(parcel, i4);
                    } else if (c4 == 2) {
                        zH = cf1.H(parcel, i4);
                    } else if (c4 == 3) {
                        zH2 = cf1.H(parcel, i4);
                    } else if (c4 == 4) {
                        iJ5 = cf1.J(parcel, i4);
                    } else if (c4 != 5) {
                        cf1.N(parcel, i4);
                    } else {
                        iJ6 = cf1.J(parcel, i4);
                    }
                }
                cf1.s(parcel, iQ4);
                return new c93(iJ4, iJ5, iJ6, zH, zH2);
            case 4:
                int iQ5 = cf1.Q(parcel);
                long jK2 = 0;
                long jK3 = 0;
                int iJ7 = 0;
                while (parcel.dataPosition() < iQ5) {
                    int i5 = parcel.readInt();
                    char c5 = (char) i5;
                    if (c5 == 1) {
                        jK2 = cf1.K(parcel, i5);
                    } else if (c5 == 2) {
                        iJ7 = cf1.J(parcel, i5);
                    } else if (c5 != 3) {
                        cf1.N(parcel, i5);
                    } else {
                        jK3 = cf1.K(parcel, i5);
                    }
                }
                cf1.s(parcel, iQ5);
                return new f35(iJ7, jK2, jK3);
            case 5:
                int iQ6 = cf1.Q(parcel);
                long jK4 = 0;
                long jK5 = 0;
                long jK6 = 0;
                boolean zH3 = false;
                String strO10 = null;
                String strO11 = null;
                bu5 bu5Var = null;
                String strO12 = null;
                p55 p55Var = null;
                p55 p55Var2 = null;
                p55 p55Var3 = null;
                while (parcel.dataPosition() < iQ6) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 2:
                            strO10 = cf1.o(parcel, i6);
                            break;
                        case 3:
                            strO11 = cf1.o(parcel, i6);
                            break;
                        case 4:
                            bu5Var = (bu5) cf1.m(parcel, i6, bu5.CREATOR);
                            break;
                        case 5:
                            jK4 = cf1.K(parcel, i6);
                            break;
                        case 6:
                            zH3 = cf1.H(parcel, i6);
                            break;
                        case 7:
                            strO12 = cf1.o(parcel, i6);
                            break;
                        case '\b':
                            p55Var = (p55) cf1.m(parcel, i6, p55.CREATOR);
                            break;
                        case '\t':
                            jK5 = cf1.K(parcel, i6);
                            break;
                        case '\n':
                            p55Var2 = (p55) cf1.m(parcel, i6, p55.CREATOR);
                            break;
                        case 11:
                            jK6 = cf1.K(parcel, i6);
                            break;
                        case '\f':
                            p55Var3 = (p55) cf1.m(parcel, i6, p55.CREATOR);
                            break;
                        default:
                            cf1.N(parcel, i6);
                            break;
                    }
                }
                cf1.s(parcel, iQ6);
                return new n35(strO10, strO11, bu5Var, jK4, zH3, strO12, p55Var, jK5, p55Var2, jK6, p55Var3);
            case 6:
                int iQ7 = cf1.Q(parcel);
                while (parcel.dataPosition() < iQ7) {
                    int i7 = parcel.readInt();
                    if (((char) i7) != 1) {
                        cf1.N(parcel, i7);
                    } else {
                        bundleK3 = cf1.k(parcel, i7);
                    }
                }
                cf1.s(parcel, iQ7);
                return new e45(bundleK3);
            case 7:
                return new h25((PendingIntent) parcel.readParcelable(x73.class.getClassLoader()), parcel.readInt() != 0);
            case 8:
                int iQ8 = cf1.Q(parcel);
                long jK7 = -1;
                int iJ8 = 0;
                boolean zH4 = false;
                String strO13 = null;
                while (parcel.dataPosition() < iQ8) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        strO13 = cf1.o(parcel, i8);
                    } else if (c6 == 2) {
                        iJ8 = cf1.J(parcel, i8);
                    } else if (c6 == 3) {
                        jK7 = cf1.K(parcel, i8);
                    } else if (c6 != 4) {
                        cf1.N(parcel, i8);
                    } else {
                        zH4 = cf1.H(parcel, i8);
                    }
                }
                cf1.s(parcel, iQ8);
                return new fz0(strO13, iJ8, jK7, zH4);
            case 9:
                int iQ9 = cf1.Q(parcel);
                while (parcel.dataPosition() < iQ9) {
                    int i9 = parcel.readInt();
                    if (((char) i9) != 2) {
                        cf1.N(parcel, i9);
                    } else {
                        bundleK2 = cf1.k(parcel, i9);
                    }
                }
                cf1.s(parcel, iQ9);
                return new n55(bundleK2);
            case 10:
                int iQ10 = cf1.Q(parcel);
                long jK8 = 0;
                String strO14 = null;
                n55 n55Var = null;
                String strO15 = null;
                while (parcel.dataPosition() < iQ10) {
                    int i10 = parcel.readInt();
                    char c7 = (char) i10;
                    if (c7 == 2) {
                        strO14 = cf1.o(parcel, i10);
                    } else if (c7 == 3) {
                        n55Var = (n55) cf1.m(parcel, i10, n55.CREATOR);
                    } else if (c7 == 4) {
                        strO15 = cf1.o(parcel, i10);
                    } else if (c7 != 5) {
                        cf1.N(parcel, i10);
                    } else {
                        jK8 = cf1.K(parcel, i10);
                    }
                }
                cf1.s(parcel, iQ10);
                return new p55(strO14, n55Var, strO15, jK8);
            case 11:
                int iQ11 = cf1.Q(parcel);
                while (parcel.dataPosition() < iQ11) {
                    int i11 = parcel.readInt();
                    char c8 = (char) i11;
                    if (c8 == 1) {
                        iJ = cf1.J(parcel, i11);
                    } else if (c8 != 2) {
                        cf1.N(parcel, i11);
                    } else {
                        strO6 = cf1.o(parcel, i11);
                    }
                }
                cf1.s(parcel, iQ11);
                return new Scope(iJ, strO6);
            case 12:
                int iQ12 = cf1.Q(parcel);
                while (parcel.dataPosition() < iQ12) {
                    int i12 = parcel.readInt();
                    char c9 = (char) i12;
                    if (c9 == 1) {
                        strO5 = cf1.o(parcel, i12);
                    } else if (c9 != 2) {
                        cf1.N(parcel, i12);
                    } else {
                        iJ = cf1.J(parcel, i12);
                    }
                }
                cf1.s(parcel, iQ12);
                return new a75(strO5, iJ);
            case 13:
                int iQ13 = cf1.Q(parcel);
                long jK9 = 0;
                long jK10 = 0;
                boolean zH5 = false;
                Bundle bundleK4 = null;
                String strO16 = null;
                while (parcel.dataPosition() < iQ13) {
                    int i13 = parcel.readInt();
                    char c10 = (char) i13;
                    if (c10 == 1) {
                        jK9 = cf1.K(parcel, i13);
                    } else if (c10 == 2) {
                        jK10 = cf1.K(parcel, i13);
                    } else if (c10 == 3) {
                        zH5 = cf1.H(parcel, i13);
                    } else if (c10 == 7) {
                        bundleK4 = cf1.k(parcel, i13);
                    } else if (c10 != '\b') {
                        cf1.N(parcel, i13);
                    } else {
                        strO16 = cf1.o(parcel, i13);
                    }
                }
                cf1.s(parcel, iQ13);
                return new s95(jK9, jK10, zH5, bundleK4, strO16);
            case 14:
                int iQ14 = cf1.Q(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < iQ14) {
                    int i14 = parcel.readInt();
                    char c11 = (char) i14;
                    if (c11 == 1) {
                        iJ = cf1.J(parcel, i14);
                    } else if (c11 == 2) {
                        strO4 = cf1.o(parcel, i14);
                    } else if (c11 != 3) {
                        cf1.N(parcel, i14);
                    } else {
                        intent = (Intent) cf1.m(parcel, i14, Intent.CREATOR);
                    }
                }
                cf1.s(parcel, iQ14);
                return new u95(iJ, strO4, intent);
            case 15:
                int iQ15 = cf1.Q(parcel);
                PendingIntent pendingIntent2 = null;
                pb0 pb0Var = null;
                while (parcel.dataPosition() < iQ15) {
                    int i15 = parcel.readInt();
                    char c12 = (char) i15;
                    if (c12 == 1) {
                        iJ = cf1.J(parcel, i15);
                    } else if (c12 == 2) {
                        strO3 = cf1.o(parcel, i15);
                    } else if (c12 == 3) {
                        pendingIntent2 = (PendingIntent) cf1.m(parcel, i15, PendingIntent.CREATOR);
                    } else if (c12 != 4) {
                        cf1.N(parcel, i15);
                    } else {
                        pb0Var = (pb0) cf1.m(parcel, i15, pb0.CREATOR);
                    }
                }
                cf1.s(parcel, iQ15);
                return new Status(iJ, strO3, pendingIntent2, pb0Var);
            case 16:
                int iQ16 = cf1.Q(parcel);
                fz0[] fz0VarArr = null;
                tb0 tb0Var = null;
                while (parcel.dataPosition() < iQ16) {
                    int i16 = parcel.readInt();
                    char c13 = (char) i16;
                    if (c13 == 1) {
                        bundleK = cf1.k(parcel, i16);
                    } else if (c13 == 2) {
                        fz0VarArr = (fz0[]) cf1.p(parcel, i16, fz0.CREATOR);
                    } else if (c13 == 3) {
                        iJ = cf1.J(parcel, i16);
                    } else if (c13 != 4) {
                        cf1.N(parcel, i16);
                    } else {
                        tb0Var = (tb0) cf1.m(parcel, i16, tb0.CREATOR);
                    }
                }
                cf1.s(parcel, iQ16);
                vj5 vj5Var = new vj5();
                vj5Var.f = bundleK;
                vj5Var.g = fz0VarArr;
                vj5Var.h = iJ;
                vj5Var.i = tb0Var;
                return vj5Var;
            case 17:
                int iQ17 = cf1.Q(parcel);
                boolean zH6 = false;
                boolean zH7 = false;
                int iJ9 = 0;
                c93 c93Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < iQ17) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            c93Var = (c93) cf1.m(parcel, i17, c93.CREATOR);
                            break;
                        case 2:
                            zH6 = cf1.H(parcel, i17);
                            break;
                        case 3:
                            zH7 = cf1.H(parcel, i17);
                            break;
                        case 4:
                            int iL2 = cf1.L(parcel, i17);
                            int iDataPosition = parcel.dataPosition();
                            if (iL2 == 0) {
                                iArr = null;
                            } else {
                                int[] iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition + iL2);
                                iArr = iArrCreateIntArray;
                            }
                            break;
                        case 5:
                            iJ9 = cf1.J(parcel, i17);
                            break;
                        case 6:
                            int iL3 = cf1.L(parcel, i17);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iL3 == 0) {
                                iArr2 = null;
                            } else {
                                int[] iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition2 + iL3);
                                iArr2 = iArrCreateIntArray2;
                            }
                            break;
                        default:
                            cf1.N(parcel, i17);
                            break;
                    }
                }
                cf1.s(parcel, iQ17);
                return new tb0(c93Var, zH6, zH7, iArr, iJ9, iArr2);
            case 18:
                int iQ18 = cf1.Q(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = ra1.t;
                fz0[] fz0VarArr2 = ra1.u;
                fz0[] fz0VarArr3 = fz0VarArr2;
                int iJ10 = 0;
                int iJ11 = 0;
                int iJ12 = 0;
                boolean zH8 = false;
                int iJ13 = 0;
                boolean zH9 = false;
                String strO17 = null;
                IBinder iBinderI = null;
                Account account = null;
                String strO18 = null;
                while (parcel.dataPosition() < iQ18) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 1:
                            iJ10 = cf1.J(parcel, i18);
                            break;
                        case 2:
                            iJ11 = cf1.J(parcel, i18);
                            break;
                        case 3:
                            iJ12 = cf1.J(parcel, i18);
                            break;
                        case 4:
                            strO17 = cf1.o(parcel, i18);
                            break;
                        case 5:
                            iBinderI = cf1.I(parcel, i18);
                            break;
                        case 6:
                            scopeArr = (Scope[]) cf1.p(parcel, i18, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = cf1.k(parcel, i18);
                            break;
                        case '\b':
                            account = (Account) cf1.m(parcel, i18, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            cf1.N(parcel, i18);
                            break;
                        case '\n':
                            fz0VarArr2 = (fz0[]) cf1.p(parcel, i18, fz0.CREATOR);
                            break;
                        case 11:
                            fz0VarArr3 = (fz0[]) cf1.p(parcel, i18, fz0.CREATOR);
                            break;
                        case '\f':
                            zH8 = cf1.H(parcel, i18);
                            break;
                        case '\r':
                            iJ13 = cf1.J(parcel, i18);
                            break;
                        case 14:
                            zH9 = cf1.H(parcel, i18);
                            break;
                        case 15:
                            strO18 = cf1.o(parcel, i18);
                            break;
                    }
                }
                cf1.s(parcel, iQ18);
                return new ra1(iJ10, iJ11, iJ12, strO17, iBinderI, scopeArr, bundle, account, fz0VarArr2, fz0VarArr3, zH8, iJ13, zH9, strO18);
            case 19:
                int iQ19 = cf1.Q(parcel);
                while (parcel.dataPosition() < iQ19) {
                    int i19 = parcel.readInt();
                    char c14 = (char) i19;
                    if (c14 == 1) {
                        strO2 = cf1.o(parcel, i19);
                    } else if (c14 == 2) {
                        jK = cf1.K(parcel, i19);
                    } else if (c14 != 3) {
                        cf1.N(parcel, i19);
                    } else {
                        iJ = cf1.J(parcel, i19);
                    }
                }
                cf1.s(parcel, iQ19);
                return new is5(iJ, jK, strO2);
            case 20:
                int iQ20 = cf1.Q(parcel);
                long jK11 = 0;
                long jK12 = 0;
                int iJ14 = 0;
                byte[] bArrL = null;
                String strO19 = null;
                Bundle bundleK5 = null;
                String strO20 = null;
                while (parcel.dataPosition() < iQ20) {
                    int i20 = parcel.readInt();
                    switch ((char) i20) {
                        case 1:
                            jK11 = cf1.K(parcel, i20);
                            break;
                        case 2:
                            bArrL = cf1.l(parcel, i20);
                            break;
                        case 3:
                            strO19 = cf1.o(parcel, i20);
                            break;
                        case 4:
                            bundleK5 = cf1.k(parcel, i20);
                            break;
                        case 5:
                            iJ14 = cf1.J(parcel, i20);
                            break;
                        case 6:
                            jK12 = cf1.K(parcel, i20);
                            break;
                        case 7:
                            strO20 = cf1.o(parcel, i20);
                            break;
                        default:
                            cf1.N(parcel, i20);
                            break;
                    }
                }
                cf1.s(parcel, iQ20);
                return new rs5(jK11, bArrL, strO19, bundleK5, iJ14, jK12, strO20);
            case 21:
                int iQ21 = cf1.Q(parcel);
                while (true) {
                    ArrayList arrayList = null;
                    while (parcel.dataPosition() < iQ21) {
                        int i21 = parcel.readInt();
                        if (((char) i21) != 1) {
                            cf1.N(parcel, i21);
                        } else {
                            int iL4 = cf1.L(parcel, i21);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iL4 == 0) {
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int i22 = parcel.readInt();
                            for (int i23 = 0; i23 < i22; i23++) {
                                arrayList2.add(Integer.valueOf(parcel.readInt()));
                            }
                            parcel.setDataPosition(iDataPosition3 + iL4);
                            arrayList = arrayList2;
                        }
                        break;
                    }
                    cf1.s(parcel, iQ21);
                    return new ts5(arrayList);
                }
                break;
            case 22:
                int iQ22 = cf1.Q(parcel);
                while (parcel.dataPosition() < iQ22) {
                    int i24 = parcel.readInt();
                    if (((char) i24) != 1) {
                        cf1.N(parcel, i24);
                    } else {
                        arrayListQ = cf1.q(parcel, i24, rs5.CREATOR);
                    }
                }
                cf1.s(parcel, iQ22);
                return new ws5(arrayListQ);
            case 23:
                int iQ23 = cf1.Q(parcel);
                long jK13 = 0;
                int iJ15 = 0;
                String strO21 = null;
                Long lValueOf = null;
                Float fValueOf = null;
                String strO22 = null;
                String strO23 = null;
                Double dValueOf = null;
                while (parcel.dataPosition() < iQ23) {
                    int i25 = parcel.readInt();
                    switch ((char) i25) {
                        case 1:
                            iJ15 = cf1.J(parcel, i25);
                            break;
                        case 2:
                            strO21 = cf1.o(parcel, i25);
                            break;
                        case 3:
                            jK13 = cf1.K(parcel, i25);
                            break;
                        case 4:
                            int iL5 = cf1.L(parcel, i25);
                            if (iL5 == 0) {
                                lValueOf = null;
                            } else {
                                cf1.V(parcel, iL5, 8);
                                lValueOf = Long.valueOf(parcel.readLong());
                            }
                            break;
                        case 5:
                            int iL6 = cf1.L(parcel, i25);
                            if (iL6 == 0) {
                                fValueOf = null;
                            } else {
                                cf1.V(parcel, iL6, 4);
                                fValueOf = Float.valueOf(parcel.readFloat());
                            }
                            break;
                        case 6:
                            strO22 = cf1.o(parcel, i25);
                            break;
                        case 7:
                            strO23 = cf1.o(parcel, i25);
                            break;
                        case '\b':
                            int iL7 = cf1.L(parcel, i25);
                            if (iL7 == 0) {
                                dValueOf = null;
                            } else {
                                cf1.V(parcel, iL7, 8);
                                dValueOf = Double.valueOf(parcel.readDouble());
                            }
                            break;
                        default:
                            cf1.N(parcel, i25);
                            break;
                    }
                }
                cf1.s(parcel, iQ23);
                return new bu5(iJ15, strO21, jK13, lValueOf, fValueOf, strO22, strO23, dValueOf);
            case 24:
                int iQ24 = cf1.Q(parcel);
                int iJ16 = 100;
                String strO24 = "";
                String strO25 = strO24;
                String strO26 = strO25;
                String strO27 = strO26;
                long jK14 = -2147483648L;
                long jK15 = 0;
                long jK16 = 0;
                long jK17 = 0;
                long jK18 = 0;
                long jK19 = 0;
                long jK20 = 0;
                long jK21 = 0;
                boolean zH10 = true;
                boolean zH11 = true;
                boolean zH12 = false;
                int iJ17 = 0;
                boolean zH13 = false;
                boolean zH14 = false;
                int iJ18 = 0;
                int iJ19 = 0;
                String strO28 = null;
                String strO29 = null;
                String strO30 = null;
                String strO31 = null;
                String strO32 = null;
                String strO33 = null;
                Boolean boolValueOf = null;
                ArrayList<String> arrayList3 = null;
                String strO34 = null;
                String strO35 = null;
                while (parcel.dataPosition() < iQ24) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 2:
                            strO28 = cf1.o(parcel, i26);
                            break;
                        case 3:
                            strO29 = cf1.o(parcel, i26);
                            break;
                        case 4:
                            strO30 = cf1.o(parcel, i26);
                            break;
                        case 5:
                            strO31 = cf1.o(parcel, i26);
                            break;
                        case 6:
                            jK15 = cf1.K(parcel, i26);
                            break;
                        case 7:
                            jK16 = cf1.K(parcel, i26);
                            break;
                        case '\b':
                            strO32 = cf1.o(parcel, i26);
                            break;
                        case '\t':
                            zH10 = cf1.H(parcel, i26);
                            break;
                        case '\n':
                            zH12 = cf1.H(parcel, i26);
                            break;
                        case 11:
                            jK14 = cf1.K(parcel, i26);
                            break;
                        case '\f':
                            strO33 = cf1.o(parcel, i26);
                            break;
                        case '\r':
                        case 17:
                        case 19:
                        case 20:
                        case 24:
                        case '!':
                        default:
                            cf1.N(parcel, i26);
                            break;
                        case 14:
                            jK17 = cf1.K(parcel, i26);
                            break;
                        case 15:
                            iJ17 = cf1.J(parcel, i26);
                            break;
                        case 16:
                            zH11 = cf1.H(parcel, i26);
                            break;
                        case 18:
                            zH13 = cf1.H(parcel, i26);
                            break;
                        case 21:
                            int iL8 = cf1.L(parcel, i26);
                            if (iL8 == 0) {
                                boolValueOf = null;
                            } else {
                                cf1.V(parcel, iL8, 4);
                                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                            }
                            break;
                        case 22:
                            jK18 = cf1.K(parcel, i26);
                            break;
                        case 23:
                            int iL9 = cf1.L(parcel, i26);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iL9 == 0) {
                                arrayList3 = null;
                            } else {
                                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                                parcel.setDataPosition(iDataPosition4 + iL9);
                                arrayList3 = arrayListCreateStringArrayList;
                            }
                            break;
                        case 25:
                            strO24 = cf1.o(parcel, i26);
                            break;
                        case 26:
                            strO25 = cf1.o(parcel, i26);
                            break;
                        case 27:
                            strO34 = cf1.o(parcel, i26);
                            break;
                        case 28:
                            zH14 = cf1.H(parcel, i26);
                            break;
                        case 29:
                            jK19 = cf1.K(parcel, i26);
                            break;
                        case 30:
                            iJ16 = cf1.J(parcel, i26);
                            break;
                        case 31:
                            strO26 = cf1.o(parcel, i26);
                            break;
                        case ' ':
                            iJ18 = cf1.J(parcel, i26);
                            break;
                        case '\"':
                            jK20 = cf1.K(parcel, i26);
                            break;
                        case '#':
                            strO35 = cf1.o(parcel, i26);
                            break;
                        case '$':
                            strO27 = cf1.o(parcel, i26);
                            break;
                        case '%':
                            jK21 = cf1.K(parcel, i26);
                            break;
                        case '&':
                            iJ19 = cf1.J(parcel, i26);
                            break;
                    }
                }
                cf1.s(parcel, iQ24);
                return new aw5(strO28, strO29, strO30, strO31, jK15, jK16, strO32, zH10, zH12, jK14, strO33, jK17, iJ17, zH11, zH13, boolValueOf, jK18, arrayList3, strO24, strO25, strO34, zH14, jK19, iJ16, strO26, iJ18, jK20, strO35, strO27, jK21, iJ19);
            default:
                int iQ25 = cf1.Q(parcel);
                long jK22 = -1;
                boolean zH15 = false;
                int iJ20 = 0;
                int iJ21 = 0;
                String strO36 = null;
                while (parcel.dataPosition() < iQ25) {
                    int i27 = parcel.readInt();
                    char c15 = (char) i27;
                    if (c15 == 1) {
                        zH15 = cf1.H(parcel, i27);
                    } else if (c15 == 2) {
                        strO36 = cf1.o(parcel, i27);
                    } else if (c15 == 3) {
                        iJ20 = cf1.J(parcel, i27);
                    } else if (c15 == 4) {
                        iJ21 = cf1.J(parcel, i27);
                    } else if (c15 != 5) {
                        cf1.N(parcel, i27);
                    } else {
                        jK22 = cf1.K(parcel, i27);
                    }
                }
                cf1.s(parcel, iQ25);
                return new bw5(zH15, strO36, iJ20, iJ21, jK22);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new SignInAccount[i];
            case 1:
                return new SignInConfiguration[i];
            case 2:
                return new pb0[i];
            case 3:
                return new c93[i];
            case 4:
                return new f35[i];
            case 5:
                return new n35[i];
            case 6:
                return new e45[i];
            case 7:
                return new x73[i];
            case 8:
                return new fz0[i];
            case 9:
                return new n55[i];
            case 10:
                return new p55[i];
            case 11:
                return new Scope[i];
            case 12:
                return new a75[i];
            case 13:
                return new s95[i];
            case 14:
                return new u95[i];
            case 15:
                return new Status[i];
            case 16:
                return new vj5[i];
            case 17:
                return new tb0[i];
            case 18:
                return new ra1[i];
            case 19:
                return new is5[i];
            case 20:
                return new rs5[i];
            case 21:
                return new ts5[i];
            case 22:
                return new ws5[i];
            case 23:
                return new bu5[i];
            case 24:
                return new aw5[i];
            default:
                return new bw5[i];
        }
    }
}
