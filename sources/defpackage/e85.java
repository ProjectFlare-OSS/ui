package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e85 extends u55 implements g85 {
    public static g85 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof g85 ? (g85) iInterfaceQueryLocalInterface : new c85(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService", 4);
    }

    @Override // defpackage.u55
    public final boolean u(int i, Parcel parcel, Parcel parcel2) {
        boolean z;
        m85 i85Var = null;
        s85 o85Var = null;
        m85 i85Var2 = null;
        m85 i85Var3 = null;
        m85 i85Var4 = null;
        m85 i85Var5 = null;
        l95 u85Var = null;
        l95 u85Var2 = null;
        l95 u85Var3 = null;
        m85 i85Var6 = null;
        m85 i85Var7 = null;
        m85 i85Var8 = null;
        m85 i85Var9 = null;
        m85 i85Var10 = null;
        m85 i85Var11 = null;
        p95 o95Var = null;
        m85 i85Var12 = null;
        m85 i85Var13 = null;
        m85 i85Var14 = null;
        m85 i85Var15 = null;
        m85 i85Var16 = null;
        switch (i) {
            case 1:
                wh1 wh1VarH = zg2.H(parcel.readStrongBinder());
                s95 s95Var = (s95) x55.a(parcel, s95.CREATOR);
                long j = parcel.readLong();
                x55.d(parcel);
                initialize(wh1VarH, s95Var, j);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) x55.a(parcel, Bundle.CREATOR);
                if (parcel.readInt() != 0) {
                    z = false;
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = parcel.readInt() != 0 ? true : z;
                long j2 = parcel.readLong();
                x55.d(parcel);
                logEvent(string, string2, bundle, z, z2, j2);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var = iInterfaceQueryLocalInterface instanceof m85 ? (m85) iInterfaceQueryLocalInterface : new i85(strongBinder);
                }
                m85 m85Var = i85Var;
                long j3 = parcel.readLong();
                x55.d(parcel);
                logEventAndBundle(string3, string4, bundle2, m85Var, j3);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                wh1 wh1VarH2 = zg2.H(parcel.readStrongBinder());
                ClassLoader classLoader = x55.a;
                z = parcel.readInt() != 0;
                long j4 = parcel.readLong();
                x55.d(parcel);
                setUserProperty(string5, string6, wh1VarH2, z, j4);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                ClassLoader classLoader2 = x55.a;
                z = parcel.readInt() != 0;
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var16 = iInterfaceQueryLocalInterface2 instanceof m85 ? (m85) iInterfaceQueryLocalInterface2 : new i85(strongBinder2);
                }
                x55.d(parcel);
                getUserProperties(string7, string8, z, i85Var16);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var15 = iInterfaceQueryLocalInterface3 instanceof m85 ? (m85) iInterfaceQueryLocalInterface3 : new i85(strongBinder3);
                }
                x55.d(parcel);
                getMaxUserProperties(string9, i85Var15);
                break;
            case 7:
                String string10 = parcel.readString();
                long j5 = parcel.readLong();
                x55.d(parcel);
                setUserId(string10, j5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                long j6 = parcel.readLong();
                x55.d(parcel);
                setConditionalUserProperty(bundle3, j6);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                x55.d(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var14 = iInterfaceQueryLocalInterface4 instanceof m85 ? (m85) iInterfaceQueryLocalInterface4 : new i85(strongBinder4);
                }
                x55.d(parcel);
                getConditionalUserProperties(string13, string14, i85Var14);
                break;
            case 11:
                ClassLoader classLoader3 = x55.a;
                z = parcel.readInt() != 0;
                long j7 = parcel.readLong();
                x55.d(parcel);
                setMeasurementEnabled(z, j7);
                break;
            case 12:
                long j8 = parcel.readLong();
                x55.d(parcel);
                resetAnalyticsData(j8);
                break;
            case 13:
                long j9 = parcel.readLong();
                x55.d(parcel);
                setMinimumSessionDuration(j9);
                break;
            case 14:
                long j10 = parcel.readLong();
                x55.d(parcel);
                setSessionTimeoutDuration(j10);
                break;
            case 15:
                wh1 wh1VarH3 = zg2.H(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j11 = parcel.readLong();
                x55.d(parcel);
                setCurrentScreen(wh1VarH3, string15, string16, j11);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var13 = iInterfaceQueryLocalInterface5 instanceof m85 ? (m85) iInterfaceQueryLocalInterface5 : new i85(strongBinder5);
                }
                x55.d(parcel);
                getCurrentScreenName(i85Var13);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var12 = iInterfaceQueryLocalInterface6 instanceof m85 ? (m85) iInterfaceQueryLocalInterface6 : new i85(strongBinder6);
                }
                x55.d(parcel);
                getCurrentScreenClass(i85Var12);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    o95Var = iInterfaceQueryLocalInterface7 instanceof p95 ? (p95) iInterfaceQueryLocalInterface7 : new o95(strongBinder7, "com.google.android.gms.measurement.api.internal.IStringProvider", 4);
                }
                x55.d(parcel);
                setInstanceIdProvider(o95Var);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var11 = iInterfaceQueryLocalInterface8 instanceof m85 ? (m85) iInterfaceQueryLocalInterface8 : new i85(strongBinder8);
                }
                x55.d(parcel);
                getCachedAppInstanceId(i85Var11);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var10 = iInterfaceQueryLocalInterface9 instanceof m85 ? (m85) iInterfaceQueryLocalInterface9 : new i85(strongBinder9);
                }
                x55.d(parcel);
                getAppInstanceId(i85Var10);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var9 = iInterfaceQueryLocalInterface10 instanceof m85 ? (m85) iInterfaceQueryLocalInterface10 : new i85(strongBinder10);
                }
                x55.d(parcel);
                getGmpAppId(i85Var9);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var8 = iInterfaceQueryLocalInterface11 instanceof m85 ? (m85) iInterfaceQueryLocalInterface11 : new i85(strongBinder11);
                }
                x55.d(parcel);
                generateEventId(i85Var8);
                break;
            case 23:
                String string17 = parcel.readString();
                long j12 = parcel.readLong();
                x55.d(parcel);
                beginAdUnitExposure(string17, j12);
                break;
            case 24:
                String string18 = parcel.readString();
                long j13 = parcel.readLong();
                x55.d(parcel);
                endAdUnitExposure(string18, j13);
                break;
            case 25:
                wh1 wh1VarH4 = zg2.H(parcel.readStrongBinder());
                long j14 = parcel.readLong();
                x55.d(parcel);
                onActivityStarted(wh1VarH4, j14);
                break;
            case 26:
                wh1 wh1VarH5 = zg2.H(parcel.readStrongBinder());
                long j15 = parcel.readLong();
                x55.d(parcel);
                onActivityStopped(wh1VarH5, j15);
                break;
            case 27:
                wh1 wh1VarH6 = zg2.H(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                long j16 = parcel.readLong();
                x55.d(parcel);
                onActivityCreated(wh1VarH6, bundle5, j16);
                break;
            case 28:
                wh1 wh1VarH7 = zg2.H(parcel.readStrongBinder());
                long j17 = parcel.readLong();
                x55.d(parcel);
                onActivityDestroyed(wh1VarH7, j17);
                break;
            case 29:
                wh1 wh1VarH8 = zg2.H(parcel.readStrongBinder());
                long j18 = parcel.readLong();
                x55.d(parcel);
                onActivityPaused(wh1VarH8, j18);
                break;
            case 30:
                wh1 wh1VarH9 = zg2.H(parcel.readStrongBinder());
                long j19 = parcel.readLong();
                x55.d(parcel);
                onActivityResumed(wh1VarH9, j19);
                break;
            case 31:
                wh1 wh1VarH10 = zg2.H(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var7 = iInterfaceQueryLocalInterface12 instanceof m85 ? (m85) iInterfaceQueryLocalInterface12 : new i85(strongBinder12);
                }
                long j20 = parcel.readLong();
                x55.d(parcel);
                onActivitySaveInstanceState(wh1VarH10, i85Var7, j20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var6 = iInterfaceQueryLocalInterface13 instanceof m85 ? (m85) iInterfaceQueryLocalInterface13 : new i85(strongBinder13);
                }
                long j21 = parcel.readLong();
                x55.d(parcel);
                performAction(bundle6, i85Var6, j21);
                break;
            case 33:
                int i2 = parcel.readInt();
                String string19 = parcel.readString();
                wh1 wh1VarH11 = zg2.H(parcel.readStrongBinder());
                wh1 wh1VarH12 = zg2.H(parcel.readStrongBinder());
                wh1 wh1VarH13 = zg2.H(parcel.readStrongBinder());
                x55.d(parcel);
                logHealthData(i2, string19, wh1VarH11, wh1VarH12, wh1VarH13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    u85Var3 = iInterfaceQueryLocalInterface14 instanceof l95 ? (l95) iInterfaceQueryLocalInterface14 : new u85(strongBinder14);
                }
                x55.d(parcel);
                setEventInterceptor(u85Var3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    u85Var2 = iInterfaceQueryLocalInterface15 instanceof l95 ? (l95) iInterfaceQueryLocalInterface15 : new u85(strongBinder15);
                }
                x55.d(parcel);
                registerOnMeasurementEventListener(u85Var2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    u85Var = iInterfaceQueryLocalInterface16 instanceof l95 ? (l95) iInterfaceQueryLocalInterface16 : new u85(strongBinder16);
                }
                x55.d(parcel);
                unregisterOnMeasurementEventListener(u85Var);
                break;
            case 37:
                HashMap hashMap = parcel.readHashMap(x55.a);
                x55.d(parcel);
                initForTests(hashMap);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var5 = iInterfaceQueryLocalInterface17 instanceof m85 ? (m85) iInterfaceQueryLocalInterface17 : new i85(strongBinder17);
                }
                int i3 = parcel.readInt();
                x55.d(parcel);
                getTestFlag(i85Var5, i3);
                break;
            case 39:
                ClassLoader classLoader4 = x55.a;
                z = parcel.readInt() != 0;
                x55.d(parcel);
                setDataCollectionEnabled(z);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var4 = iInterfaceQueryLocalInterface18 instanceof m85 ? (m85) iInterfaceQueryLocalInterface18 : new i85(strongBinder18);
                }
                x55.d(parcel);
                isDataCollectionEnabled(i85Var4);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                x55.d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j22 = parcel.readLong();
                x55.d(parcel);
                clearMeasurementEnabled(j22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                long j23 = parcel.readLong();
                x55.d(parcel);
                setConsent(bundle8, j23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                long j24 = parcel.readLong();
                x55.d(parcel);
                setConsentThirdParty(bundle9, j24);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var3 = iInterfaceQueryLocalInterface19 instanceof m85 ? (m85) iInterfaceQueryLocalInterface19 : new i85(strongBinder19);
                }
                x55.d(parcel);
                getSessionId(i85Var3);
                break;
            case 48:
                Intent intent = (Intent) x55.a(parcel, Intent.CREATOR);
                x55.d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                u95 u95Var = (u95) x55.a(parcel, u95.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j25 = parcel.readLong();
                x55.d(parcel);
                setCurrentScreenByScionActivityInfo(u95Var, string20, string21, j25);
                break;
            case 51:
                u95 u95Var2 = (u95) x55.a(parcel, u95.CREATOR);
                long j26 = parcel.readLong();
                x55.d(parcel);
                onActivityStartedByScionActivityInfo(u95Var2, j26);
                break;
            case 52:
                u95 u95Var3 = (u95) x55.a(parcel, u95.CREATOR);
                long j27 = parcel.readLong();
                x55.d(parcel);
                onActivityStoppedByScionActivityInfo(u95Var3, j27);
                break;
            case 53:
                u95 u95Var4 = (u95) x55.a(parcel, u95.CREATOR);
                Bundle bundle10 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                long j28 = parcel.readLong();
                x55.d(parcel);
                onActivityCreatedByScionActivityInfo(u95Var4, bundle10, j28);
                break;
            case 54:
                u95 u95Var5 = (u95) x55.a(parcel, u95.CREATOR);
                long j29 = parcel.readLong();
                x55.d(parcel);
                onActivityDestroyedByScionActivityInfo(u95Var5, j29);
                break;
            case 55:
                u95 u95Var6 = (u95) x55.a(parcel, u95.CREATOR);
                long j30 = parcel.readLong();
                x55.d(parcel);
                onActivityPausedByScionActivityInfo(u95Var6, j30);
                break;
            case 56:
                u95 u95Var7 = (u95) x55.a(parcel, u95.CREATOR);
                long j31 = parcel.readLong();
                x55.d(parcel);
                onActivityResumedByScionActivityInfo(u95Var7, j31);
                break;
            case 57:
                u95 u95Var8 = (u95) x55.a(parcel, u95.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    i85Var2 = iInterfaceQueryLocalInterface20 instanceof m85 ? (m85) iInterfaceQueryLocalInterface20 : new i85(strongBinder20);
                }
                long j32 = parcel.readLong();
                x55.d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(u95Var8, i85Var2, j32);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    o85Var = iInterfaceQueryLocalInterface21 instanceof s85 ? (s85) iInterfaceQueryLocalInterface21 : new o85(strongBinder21, "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback", 4);
                }
                x55.d(parcel);
                retrieveAndUploadBatches(o85Var);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
