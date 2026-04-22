package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.ParcelUuid;
import android.os.SystemClock;
import android.util.Log;
import com.android.internal.util.ArrayUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qy implements Comparable {
    public final Context a;
    public final iz1 b;
    public final BluetoothAdapter c;
    public final Object d;
    public BluetoothDevice e;
    public long f;
    public short g;
    public final CopyOnWriteArrayList h;
    public final CopyOnWriteArrayList i;
    public boolean j;
    public boolean k;
    public final CopyOnWriteArrayList l;
    public long m;
    public boolean n;
    public boolean o;
    public boolean p;
    public qy q;

    public qy(Context context, iz1 iz1Var, BluetoothDevice bluetoothDevice) {
        iz1Var.getClass();
        bluetoothDevice.getClass();
        this.a = context;
        this.b = iz1Var;
        this.c = BluetoothAdapter.getDefaultAdapter();
        this.d = new Object();
        this.h = new CopyOnWriteArrayList();
        this.i = new CopyOnWriteArrayList();
        this.l = new CopyOnWriteArrayList();
        this.e = bluetoothDevice;
        w();
        e();
        n();
        m();
        c();
        this.f = 0L;
    }

    public final synchronized void a(ez1 ez1Var) {
        if (d()) {
            try {
                ez1Var.getClass();
                if (ez1Var.a(this.e)) {
                    Log.d("CachedBluetoothDevice", "Command sent successfully:CONNECT ".concat("Address:" + this.e + " Profile:" + ez1Var));
                    return;
                }
            } catch (SecurityException e) {
                if (mj2.J != null) {
                    s42.d(e);
                }
            }
            Log.i("CachedBluetoothDevice", "Failed to connect " + ez1Var + " to " + j());
        }
    }

    public final void b() {
        boolean zE;
        if (this.h.isEmpty()) {
            Log.d("CachedBluetoothDevice", "No profiles. Maybe we will connect later");
            return;
        }
        int i = 0;
        for (ez1 ez1Var : this.h) {
            try {
                zE = ez1Var.e(this.e);
            } catch (SecurityException e) {
                if (mj2.J != null) {
                    s42.d(e);
                }
                zE = false;
            }
            if (zE) {
                i++;
                a(ez1Var);
            }
        }
        Log.d("CachedBluetoothDevice", "Preferred profiles = " + i);
        if (i == 0 && d()) {
            synchronized (this.d) {
                for (ez1 ez1Var2 : this.h) {
                    if (ez1Var2.b()) {
                        try {
                            ez1Var2.d(this.e);
                        } catch (SecurityException e2) {
                            if (mj2.J != null) {
                                s42.d(e2);
                            }
                        }
                        a(ez1Var2);
                    }
                }
            }
        }
    }

    public final void c() {
        synchronized (this.l) {
            for (ku kuVar : this.l) {
                kuVar.getClass();
                Log.d("BluetoothController", "DeviceAttributesChanged");
                kuVar.i();
                kuVar.c.sendEmptyMessage(1);
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        qy qyVar = (qy) obj;
        qyVar.getClass();
        int i = (qyVar.l() ? 1 : 0) - (l() ? 1 : 0);
        if (i != 0) {
            return i;
        }
        int i2 = (qyVar.h() == 12 ? 1 : 0) - (h() == 12 ? 1 : 0);
        if (i2 != 0) {
            return i2;
        }
        int i3 = (qyVar.k ? 1 : 0) - (this.k ? 1 : 0);
        if (i3 != 0) {
            return i3;
        }
        int i4 = qyVar.g - this.g;
        return i4 != 0 ? i4 : j().compareTo(qyVar.j());
    }

    public final boolean d() {
        if (h() != 10) {
            return true;
        }
        BluetoothAdapter bluetoothAdapter = this.c;
        if (bluetoothAdapter.isDiscovering()) {
            bluetoothAdapter.cancelDiscovery();
        }
        this.e.createBond();
        return false;
    }

    public final void e() {
        iz1 iz1Var = this.b;
        d dVar = iz1Var.f;
        if (dVar != null) {
            this.n = um1.d(this.e, dVar.g());
        }
        he1 he1Var = iz1Var.h;
        if (he1Var != null) {
            this.o = um1.d(this.e, he1Var.g());
        }
        je1 je1Var = iz1Var.n;
        if (je1Var != null) {
            this.p = je1Var.g().contains(this.e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof qy)) {
            return false;
        }
        return um1.d(this.e, ((qy) obj).e);
    }

    public final String f() {
        String address = this.e.getAddress();
        address.getClass();
        return address;
    }

    public final Integer g() {
        if (Build.VERSION.SDK_INT >= 27) {
            return Integer.valueOf(this.e.getBatteryLevel());
        }
        return null;
    }

    public final int h() {
        Log.d("CachedBluetoothDevice", "device name : " + this.e.getName() + " bond state : " + this.e.getBondState());
        return this.e.getBondState();
    }

    public final int hashCode() {
        return this.e.getAddress().hashCode();
    }

    public final int i() {
        int i;
        synchronized (this.d) {
            List listUnmodifiableList = Collections.unmodifiableList(this.h);
            listUnmodifiableList.getClass();
            Iterator it = listUnmodifiableList.iterator();
            i = 0;
            while (it.hasNext()) {
                int iK = k((ez1) it.next());
                if (iK > i) {
                    i = iK;
                }
            }
        }
        return i;
    }

    public final String j() {
        String name;
        String alias = this.e.getAlias();
        try {
            name = this.e.getName();
        } catch (Exception unused) {
            name = null;
        }
        return (alias == null || bs3.U(alias)) ? (name == null || bs3.U(name)) ? f() : name : alias;
    }

    public final int k(ez1 ez1Var) {
        if (ez1Var == null) {
            return 0;
        }
        try {
            return ez1Var.c(this.e);
        } catch (SecurityException e) {
            if (mj2.J == null) {
                return 0;
            }
            s42.d(e);
            return 0;
        }
    }

    public final boolean l() {
        synchronized (this.d) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                if (k((ez1) it.next()) == 2) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void m() {
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("bluetooth_message_permission", 0);
        if (sharedPreferences.contains(this.e.getAddress())) {
            if (this.e.getMessageAccessPermission() == 0) {
                int i = sharedPreferences.getInt(this.e.getAddress(), 0);
                if (i == 1) {
                    this.e.setMessageAccessPermission(1);
                } else if (i == 2) {
                    this.e.setMessageAccessPermission(2);
                }
            }
            sharedPreferences.edit().remove(this.e.getAddress()).apply();
        }
    }

    public final void n() {
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("bluetooth_phonebook_permission", 0);
        if (sharedPreferences.contains(this.e.getAddress())) {
            if (this.e.getPhonebookAccessPermission() == 0) {
                int i = sharedPreferences.getInt(this.e.getAddress(), 0);
                if (i == 1) {
                    t(1);
                } else if (i == 2) {
                    t(2);
                }
            }
            sharedPreferences.edit().remove(this.e.getAddress()).apply();
        }
    }

    public final void o(int i, boolean z) {
        if (i == 1) {
            z = this.o != z;
            this.o = z;
        } else if (i == 2) {
            z = this.n != z;
            this.n = z;
        } else if (i != 21) {
            Log.w("CachedBluetoothDevice", "onActiveDeviceChanged: unknown profile " + i + " isActive " + z);
        } else {
            z = this.p != z;
            this.p = z;
        }
        if (z) {
            c();
        }
    }

    public final void p(int i) {
        if (i == 10) {
            synchronized (this.d) {
                this.h.clear();
            }
            t(0);
            this.e.setMessageAccessPermission(0);
            this.e.setSimAccessPermission(0);
        }
        c();
        if (i == 12) {
            boolean zIsBondingInitiatedLocally = this.e.isBondingInitiatedLocally();
            Log.w("CachedBluetoothDevice", "mIsBondingInitiatedLocally " + zIsBondingInitiatedLocally);
            if (zIsBondingInitiatedLocally && d()) {
                this.m = SystemClock.elapsedRealtime();
                b();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(defpackage.ez1 r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "CachedBluetoothDevice"
            android.bluetooth.BluetoothDevice r1 = r6.e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onProfileStateChanged: profile "
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r3 = ", device="
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = ", newProfileState "
            r2.append(r1)
            r2.append(r8)
            java.lang.String r1 = r2.toString()
            android.util.Log.d(r0, r1)
            android.bluetooth.BluetoothAdapter r0 = r6.c
            int r0 = r0.getState()
            r1 = 13
            if (r0 != r1) goto L37
            java.lang.String r6 = "CachedBluetoothDevice"
            java.lang.String r7 = " BT Turninig Off...Profile conn state change ignored..."
            android.util.Log.d(r6, r7)
            return
        L37:
            java.lang.Object r0 = r6.d
            monitor-enter(r0)
            r1 = 2
            r2 = 1
            r3 = 0
            if (r8 != r1) goto L78
            java.util.concurrent.CopyOnWriteArrayList r8 = r6.h     // Catch: java.lang.Throwable -> L76
            boolean r8 = r8.contains(r7)     // Catch: java.lang.Throwable -> L76
            if (r8 != 0) goto Lb5
            java.util.concurrent.CopyOnWriteArrayList r8 = r6.i     // Catch: java.lang.Throwable -> L76
            r8.remove(r7)     // Catch: java.lang.Throwable -> L76
            java.util.concurrent.CopyOnWriteArrayList r8 = r6.h     // Catch: java.lang.Throwable -> L76
            r8.add(r7)     // Catch: java.lang.Throwable -> L76
            boolean r8 = r7 instanceof defpackage.jm2     // Catch: java.lang.Throwable -> L76
            if (r8 == 0) goto Lb5
            jm2 r7 = (defpackage.jm2) r7     // Catch: java.lang.Throwable -> L76
            android.bluetooth.BluetoothDevice r8 = r6.e     // Catch: java.lang.Throwable -> L76
            java.util.HashMap r7 = r7.a     // Catch: java.lang.Throwable -> L76
            boolean r1 = r7.containsKey(r8)     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto L71
            java.lang.Object r7 = r7.get(r8)     // Catch: java.lang.Throwable -> L76
            r7.getClass()     // Catch: java.lang.Throwable -> L76
            java.lang.Number r7 = (java.lang.Number) r7     // Catch: java.lang.Throwable -> L76
            int r7 = r7.intValue()     // Catch: java.lang.Throwable -> L76
            if (r7 != r2) goto L71
            r3 = r2
        L71:
            if (r3 == 0) goto Lb5
            r6.j = r2     // Catch: java.lang.Throwable -> L76
            goto Lb5
        L76:
            r6 = move-exception
            goto Lba
        L78:
            boolean r1 = r6.j     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto Lb5
            boolean r1 = r7 instanceof defpackage.jm2     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto Lb5
            r1 = r7
            jm2 r1 = (defpackage.jm2) r1     // Catch: java.lang.Throwable -> L76
            android.bluetooth.BluetoothDevice r4 = r6.e     // Catch: java.lang.Throwable -> L76
            java.util.HashMap r1 = r1.a     // Catch: java.lang.Throwable -> L76
            boolean r5 = r1.containsKey(r4)     // Catch: java.lang.Throwable -> L76
            if (r5 == 0) goto L9d
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L76
            r1.getClass()     // Catch: java.lang.Throwable -> L76
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L76
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L76
            if (r1 != r2) goto L9d
            goto L9e
        L9d:
            r2 = r3
        L9e:
            if (r2 == 0) goto Lb5
            if (r8 != 0) goto Lb5
            java.lang.String r8 = "CachedBluetoothDevice"
            java.lang.String r1 = "Removing PanProfile from device after NAP disconnect"
            android.util.Log.d(r8, r1)     // Catch: java.lang.Throwable -> L76
            java.util.concurrent.CopyOnWriteArrayList r8 = r6.h     // Catch: java.lang.Throwable -> L76
            r8.remove(r7)     // Catch: java.lang.Throwable -> L76
            java.util.concurrent.CopyOnWriteArrayList r8 = r6.i     // Catch: java.lang.Throwable -> L76
            r8.add(r7)     // Catch: java.lang.Throwable -> L76
            r6.j = r3     // Catch: java.lang.Throwable -> L76
        Lb5:
            monitor-exit(r0)
            r6.e()
            return
        Lba:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy.q(ez1, int):void");
    }

    public final void r() {
        pu puVar = new pu();
        w();
        ParcelUuid[] uuids = this.e.getUuids();
        long j = ArrayUtils.contains(uuids, puVar.j()) ? 30000L : ArrayUtils.contains(uuids, puVar.h()) ? 15000L : 5000L;
        Log.d("CachedBluetoothDevice", "onUuidChanged: Time since last connect=" + (SystemClock.elapsedRealtime() - this.m));
        if (!this.h.isEmpty() && this.m + j > SystemClock.elapsedRealtime()) {
            b();
        }
        c();
    }

    public final void s() {
        if (this.e.getBondState() == 12 && this.e.getPhonebookAccessPermission() == 0) {
            ParcelUuid[] uuids = this.e.getUuids();
            uuids.getClass();
            pu puVar = new pu();
            ParcelUuid parcelUuidD = puVar.d();
            parcelUuidD.getClass();
            ParcelUuid parcelUuidF = puVar.f();
            parcelUuidF.getClass();
            ParcelUuid parcelUuidQ = puVar.q();
            parcelUuidQ.getClass();
            ParcelUuid[] parcelUuidArr = {parcelUuidD, parcelUuidF, parcelUuidQ};
            for (ParcelUuid parcelUuid : uuids) {
                if (bm.U(parcelUuid, parcelUuidArr)) {
                    t(2);
                    return;
                }
            }
        }
    }

    public final void t(int i) {
        try {
            this.e.setPhonebookAccessPermission(i);
        } catch (SecurityException unused) {
        }
    }

    public final String toString() {
        String string = this.e.toString();
        string.getClass();
        return string;
    }

    public final void u() {
        BluetoothDevice bluetoothDevice = this.e;
        short s = this.g;
        boolean z = this.k;
        qy qyVar = this.q;
        qyVar.getClass();
        this.e = qyVar.e;
        this.g = qyVar.g;
        this.k = qyVar.k;
        qyVar.e = bluetoothDevice;
        qyVar.g = s;
        qyVar.k = z;
        e();
    }

    public final void v() {
        BluetoothDevice bluetoothDevice;
        int iH = h();
        if (iH == 11) {
            this.e.cancelBondProcess();
        }
        if (iH == 10 || (bluetoothDevice = this.e) == null || !bluetoothDevice.removeBond()) {
            return;
        }
        Log.d("CachedBluetoothDevice", "Command sent successfully:REMOVE_BOND ".concat("Address:" + this.e));
    }

    public final void w() {
        ParcelUuid[] uuids = this.c.getUuids();
        ParcelUuid[] uuids2 = this.e.getUuids();
        if (uuids2 == null || uuids == null) {
            return;
        }
        s();
        synchronized (this.d) {
            this.b.e(uuids2, uuids, this.h, this.i, this.j, this.e);
        }
        Log.e("CachedBluetoothDevice", "updating profiles for " + this.e.getAlias() + ", " + this.e);
        BluetoothClass bluetoothClass = this.e.getBluetoothClass();
        if (bluetoothClass != null) {
            Log.v("CachedBluetoothDevice", "Class: " + bluetoothClass);
        }
        Log.v("CachedBluetoothDevice", "UUID:");
        for (ParcelUuid parcelUuid : uuids2) {
            Log.v("CachedBluetoothDevice", "  " + parcelUuid);
        }
    }
}
