package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.ParcelUuid;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iz1 {
    public final Context a;
    public final dz1 b;
    public final o14 c;
    public final l35 d;
    public final pu e;
    public d f;
    public f g;
    public he1 h;
    public xe1 i;
    public j32 j;
    public ze1 k;
    public cl2 l;
    public jm2 m;
    public je1 n;
    public dc3 o;
    public final HashMap p;
    public final CopyOnWriteArrayList q;

    public iz1(Context context, dz1 dz1Var, o14 o14Var, l35 l35Var) {
        dz1Var.getClass();
        this.a = context;
        this.b = dz1Var;
        this.c = o14Var;
        this.d = l35Var;
        this.e = new pu();
        this.p = new HashMap();
        this.q = new CopyOnWriteArrayList();
        dz1Var.b = this;
    }

    public final void a(ez1 ez1Var, String str, String str2) {
        this.d.b(str2, new hz1(this, ez1Var));
        this.p.put(str, ez1Var);
    }

    public final void b() {
        ArrayList arrayList = new ArrayList(this.q);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ku kuVar = (ku) obj;
            kuVar.i();
            kuVar.c.sendEmptyMessage(1);
        }
    }

    public final void c() {
        ArrayList arrayList = new ArrayList(this.q);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ku) obj).getClass();
        }
    }

    public final void d() {
        ParcelUuid[] parcelUuidArrB = this.b.b();
        ParcelUuid parcelUuid = pu.s;
        pu puVar = this.e;
        boolean zV = y25.v(parcelUuidArrB, puVar.c());
        o14 o14Var = this.c;
        Context context = this.a;
        if (zV) {
            d dVar = new d(context, o14Var, this);
            this.f = dVar;
            a(dVar, "A2DP", "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        }
        boolean zV2 = y25.v(parcelUuidArrB, puVar.g());
        l35 l35Var = this.d;
        HashMap map = this.p;
        if (zV2 || y25.v(parcelUuidArrB, puVar.e())) {
            he1 he1Var = new he1(context, o14Var, this);
            this.h = he1Var;
            fz1 fz1Var = new fz1(this, he1Var, "android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED", 10);
            l35Var.b("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED", fz1Var);
            l35Var.b("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED", fz1Var);
            map.put("HEADSET", he1Var);
        }
        if (y25.v(parcelUuidArrB, puVar.h())) {
            je1 je1Var = new je1(context, o14Var, this);
            this.n = je1Var;
            a(je1Var, "HearingAid", "android.bluetooth.hearingaid.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (y25.v(parcelUuidArrB, puVar.b())) {
            f fVar = new f(context, o14Var, this);
            this.g = fVar;
            a(fVar, "A2DPSink", "android.bluetooth.a2dp-sink.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (y25.v(parcelUuidArrB, puVar.f())) {
            xe1 xe1Var = new xe1(context, o14Var, this);
            this.i = xe1Var;
            fz1 fz1Var2 = new fz1(this, xe1Var, "android.bluetooth.headsetclient.profile.action.AUDIO_STATE_CHANGED", 0);
            l35Var.b("android.bluetooth.headsetclient.profile.action.CONNECTION_STATE_CHANGED", fz1Var2);
            l35Var.b("android.bluetooth.headsetclient.profile.action.AUDIO_STATE_CHANGED", fz1Var2);
            map.put("HEADSET_CLIENT", xe1Var);
        }
        if (y25.v(parcelUuidArrB, puVar.m()) || y25.v(parcelUuidArrB, puVar.k()) || y25.v(parcelUuidArrB, puVar.l())) {
            j32 j32Var = new j32(context, o14Var, this);
            this.j = j32Var;
            a(j32Var, "MAP Client", "android.bluetooth.mapmce.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (y25.v(parcelUuidArrB, puVar.o())) {
            cl2 cl2Var = new cl2();
            this.l = cl2Var;
            map.put("OPP", cl2Var);
        }
        if (y25.v(parcelUuidArrB, puVar.i())) {
            ze1 ze1Var = new ze1(context, o14Var, this);
            this.k = ze1Var;
            a(ze1Var, "HID", "android.bluetooth.input.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.m == null && y25.v(parcelUuidArrB, puVar.p())) {
            jm2 jm2Var = new jm2(context);
            this.m = jm2Var;
            l35Var.b("android.bluetooth.pan.profile.action.CONNECTION_STATE_CHANGED", new gz1(this, jm2Var));
            map.put("PAN", jm2Var);
        }
        if (y25.v(parcelUuidArrB, puVar.r())) {
            dc3 dc3Var = new dc3(context, o14Var, this);
            this.o = dc3Var;
            a(dc3Var, "SAP", "android.bluetooth.sap.profile.action.CONNECTION_STATE_CHANGED");
        }
        l35Var.p((ni) l35Var.h, (IntentFilter) l35Var.i);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d5 A[Catch: all -> 0x001f, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0017, B:16:0x002b, B:18:0x0039, B:25:0x005f, B:20:0x0045, B:22:0x0051, B:26:0x006c, B:28:0x0070, B:30:0x007c, B:32:0x0088, B:33:0x0095, B:35:0x0099, B:43:0x00a9, B:46:0x00c8, B:47:0x00d5, B:49:0x00f2, B:51:0x00f6, B:52:0x00fe, B:54:0x010a, B:56:0x010e, B:57:0x0116, B:59:0x0122, B:64:0x013a, B:66:0x0146, B:69:0x014c, B:70:0x0159, B:72:0x015d, B:73:0x0165, B:75:0x0171, B:77:0x0175, B:78:0x017d, B:80:0x0181, B:82:0x018d, B:61:0x012e, B:63:0x0132, B:39:0x00a1, B:41:0x00a5, B:12:0x0023, B:14:0x0027), top: B:94:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0146 A[Catch: all -> 0x001f, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0017, B:16:0x002b, B:18:0x0039, B:25:0x005f, B:20:0x0045, B:22:0x0051, B:26:0x006c, B:28:0x0070, B:30:0x007c, B:32:0x0088, B:33:0x0095, B:35:0x0099, B:43:0x00a9, B:46:0x00c8, B:47:0x00d5, B:49:0x00f2, B:51:0x00f6, B:52:0x00fe, B:54:0x010a, B:56:0x010e, B:57:0x0116, B:59:0x0122, B:64:0x013a, B:66:0x0146, B:69:0x014c, B:70:0x0159, B:72:0x015d, B:73:0x0165, B:75:0x0171, B:77:0x0175, B:78:0x017d, B:80:0x0181, B:82:0x018d, B:61:0x012e, B:63:0x0132, B:39:0x00a1, B:41:0x00a5, B:12:0x0023, B:14:0x0027), top: B:94:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015d A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0017, B:16:0x002b, B:18:0x0039, B:25:0x005f, B:20:0x0045, B:22:0x0051, B:26:0x006c, B:28:0x0070, B:30:0x007c, B:32:0x0088, B:33:0x0095, B:35:0x0099, B:43:0x00a9, B:46:0x00c8, B:47:0x00d5, B:49:0x00f2, B:51:0x00f6, B:52:0x00fe, B:54:0x010a, B:56:0x010e, B:57:0x0116, B:59:0x0122, B:64:0x013a, B:66:0x0146, B:69:0x014c, B:70:0x0159, B:72:0x015d, B:73:0x0165, B:75:0x0171, B:77:0x0175, B:78:0x017d, B:80:0x0181, B:82:0x018d, B:61:0x012e, B:63:0x0132, B:39:0x00a1, B:41:0x00a5, B:12:0x0023, B:14:0x0027), top: B:94:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0171 A[Catch: all -> 0x001f, TRY_ENTER, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0017, B:16:0x002b, B:18:0x0039, B:25:0x005f, B:20:0x0045, B:22:0x0051, B:26:0x006c, B:28:0x0070, B:30:0x007c, B:32:0x0088, B:33:0x0095, B:35:0x0099, B:43:0x00a9, B:46:0x00c8, B:47:0x00d5, B:49:0x00f2, B:51:0x00f6, B:52:0x00fe, B:54:0x010a, B:56:0x010e, B:57:0x0116, B:59:0x0122, B:64:0x013a, B:66:0x0146, B:69:0x014c, B:70:0x0159, B:72:0x015d, B:73:0x0165, B:75:0x0171, B:77:0x0175, B:78:0x017d, B:80:0x0181, B:82:0x018d, B:61:0x012e, B:63:0x0132, B:39:0x00a1, B:41:0x00a5, B:12:0x0023, B:14:0x0027), top: B:94:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0181 A[Catch: all -> 0x001f, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0017, B:16:0x002b, B:18:0x0039, B:25:0x005f, B:20:0x0045, B:22:0x0051, B:26:0x006c, B:28:0x0070, B:30:0x007c, B:32:0x0088, B:33:0x0095, B:35:0x0099, B:43:0x00a9, B:46:0x00c8, B:47:0x00d5, B:49:0x00f2, B:51:0x00f6, B:52:0x00fe, B:54:0x010a, B:56:0x010e, B:57:0x0116, B:59:0x0122, B:64:0x013a, B:66:0x0146, B:69:0x014c, B:70:0x0159, B:72:0x015d, B:73:0x0165, B:75:0x0171, B:77:0x0175, B:78:0x017d, B:80:0x0181, B:82:0x018d, B:61:0x012e, B:63:0x0132, B:39:0x00a1, B:41:0x00a5, B:12:0x0023, B:14:0x0027), top: B:94:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void e(android.os.ParcelUuid[] r6, android.os.ParcelUuid[] r7, java.util.concurrent.CopyOnWriteArrayList r8, java.util.concurrent.CopyOnWriteArrayList r9, boolean r10, android.bluetooth.BluetoothDevice r11) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz1.e(android.os.ParcelUuid[], android.os.ParcelUuid[], java.util.concurrent.CopyOnWriteArrayList, java.util.concurrent.CopyOnWriteArrayList, boolean, android.bluetooth.BluetoothDevice):void");
    }
}
