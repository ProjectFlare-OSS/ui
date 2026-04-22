package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ta2 extends Binder implements vh1 {
    public final /* synthetic */ MultiInstanceInvalidationService a;

    public ta2(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
        attachInterface(this, vh1.mo);
    }

    @Override // defpackage.vh1
    public final void B(int i, String[] strArr) {
        strArr.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
        synchronized (multiInstanceInvalidationService.c) {
            String str = (String) multiInstanceInvalidationService.b.get(Integer.valueOf(i));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int iBeginBroadcast = multiInstanceInvalidationService.c.beginBroadcast();
            int i2 = 0;
            while (true) {
                ua2 ua2Var = multiInstanceInvalidationService.c;
                if (i2 >= iBeginBroadcast) {
                    ua2Var.finishBroadcast();
                    return;
                }
                try {
                    Object broadcastCookie = ua2Var.getBroadcastCookie(i2);
                    broadcastCookie.getClass();
                    Integer num = (Integer) broadcastCookie;
                    int iIntValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.b.get(num);
                    if (i != iIntValue && str.equals(str2)) {
                        try {
                            ((uh1) multiInstanceInvalidationService.c.getBroadcastItem(i2)).f(strArr);
                        } catch (RemoteException e) {
                            Log.w("ROOM", "Error invoking a remote callback", e);
                        }
                    }
                    i2++;
                } catch (Throwable th) {
                    multiInstanceInvalidationService.c.finishBroadcast();
                    throw th;
                }
            }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = vh1.mo;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        uh1 uh1Var = null;
        uh1 uh1Var2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                B(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(uh1.lo);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof uh1)) {
                    th1 th1Var = new th1();
                    th1Var.a = strongBinder;
                    uh1Var2 = th1Var;
                } else {
                    uh1Var2 = (uh1) iInterfaceQueryLocalInterface;
                }
            }
            int i3 = parcel.readInt();
            uh1Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
            synchronized (multiInstanceInvalidationService.c) {
                multiInstanceInvalidationService.c.unregister(uh1Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(uh1.lo);
            if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof uh1)) {
                th1 th1Var2 = new th1();
                th1Var2.a = strongBinder2;
                uh1Var = th1Var2;
            } else {
                uh1Var = (uh1) iInterfaceQueryLocalInterface2;
            }
        }
        String string = parcel.readString();
        uh1Var.getClass();
        int i4 = 0;
        if (string != null) {
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.a;
            synchronized (multiInstanceInvalidationService2.c) {
                try {
                    int i5 = multiInstanceInvalidationService2.a + 1;
                    multiInstanceInvalidationService2.a = i5;
                    if (multiInstanceInvalidationService2.c.register(uh1Var, Integer.valueOf(i5))) {
                        multiInstanceInvalidationService2.b.put(Integer.valueOf(i5), string);
                        i4 = i5;
                    } else {
                        multiInstanceInvalidationService2.a--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        parcel2.writeNoException();
        parcel2.writeInt(i4);
        return true;
    }
}
