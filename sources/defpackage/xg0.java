package defpackage;

import android.animation.Animator;
import android.app.NotificationManager;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.database.Cursor;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class xg0 implements sa2, yy, bz, tz, nv0, n7 {
    public static xg0 d;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public xg0(int i) {
        this.a = i;
        switch (i) {
            case 20:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 26:
                this.b = new w12();
                this.c = null;
                break;
            default:
                this.b = new ArrayList();
                this.c = new ArrayList();
                break;
        }
    }

    public static int H(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[Catch: IOException -> 0x006d, TryCatch #0 {IOException -> 0x006d, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x005b), top: B:30:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.xg0 M(java.lang.String... r12) {
        /*
            int r0 = r12.length     // Catch: java.io.IOException -> L6d
            ly[] r0 = new defpackage.ly[r0]     // Catch: java.io.IOException -> L6d
            ex r1 = new ex     // Catch: java.io.IOException -> L6d
            r1.<init>()     // Catch: java.io.IOException -> L6d
            r2 = 0
            r3 = r2
        La:
            int r4 = r12.length     // Catch: java.io.IOException -> L6d
            if (r3 >= r4) goto L5b
            r4 = r12[r3]     // Catch: java.io.IOException -> L6d
            java.lang.String[] r5 = defpackage.kq1.e     // Catch: java.io.IOException -> L6d
            r6 = 34
            r1.X(r6)     // Catch: java.io.IOException -> L6d
            int r7 = r4.length()     // Catch: java.io.IOException -> L6d
            r8 = r2
            r9 = r8
        L1c:
            if (r8 >= r7) goto L45
            char r10 = r4.charAt(r8)     // Catch: java.io.IOException -> L6d
            r11 = 128(0x80, float:1.8E-43)
            if (r10 >= r11) goto L2b
            r10 = r5[r10]     // Catch: java.io.IOException -> L6d
            if (r10 != 0) goto L38
            goto L42
        L2b:
            r11 = 8232(0x2028, float:1.1535E-41)
            if (r10 != r11) goto L32
            java.lang.String r10 = "\\u2028"
            goto L38
        L32:
            r11 = 8233(0x2029, float:1.1537E-41)
            if (r10 != r11) goto L42
            java.lang.String r10 = "\\u2029"
        L38:
            if (r9 >= r8) goto L3d
            r1.c0(r9, r4, r8)     // Catch: java.io.IOException -> L6d
        L3d:
            r1.d0(r10)     // Catch: java.io.IOException -> L6d
            int r9 = r8 + 1
        L42:
            int r8 = r8 + 1
            goto L1c
        L45:
            if (r9 >= r7) goto L4a
            r1.c0(r9, r4, r7)     // Catch: java.io.IOException -> L6d
        L4a:
            r1.X(r6)     // Catch: java.io.IOException -> L6d
            r1.readByte()     // Catch: java.io.IOException -> L6d
            long r4 = r1.b     // Catch: java.io.IOException -> L6d
            ly r4 = r1.f(r4)     // Catch: java.io.IOException -> L6d
            r0[r3] = r4     // Catch: java.io.IOException -> L6d
            int r3 = r3 + 1
            goto La
        L5b:
            xg0 r1 = new xg0     // Catch: java.io.IOException -> L6d
            java.lang.Object r12 = r12.clone()     // Catch: java.io.IOException -> L6d
            java.lang.String[] r12 = (java.lang.String[]) r12     // Catch: java.io.IOException -> L6d
            gl2 r0 = defpackage.rx.E(r0)     // Catch: java.io.IOException -> L6d
            r2 = 24
            r1.<init>(r2, r12, r0)     // Catch: java.io.IOException -> L6d
            return r1
        L6d:
            r12 = move-exception
            defpackage.xw.i(r12)
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg0.M(java.lang.String[]):xg0");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.xg0 g(android.content.Context r5) {
        /*
            java.lang.String r0 = "generatefid.lock"
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            java.io.File r5 = r5.getFilesDir()     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            r2.<init>(r5, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            java.io.RandomAccessFile r5 = new java.io.RandomAccessFile     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            java.lang.String r0 = "rw"
            r5.<init>(r2, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            java.nio.channels.FileChannel r5 = r5.getChannel()     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            java.nio.channels.FileLock r0 = r5.lock()     // Catch: java.nio.channels.OverlappingFileLockException -> L28 java.lang.Error -> L2b java.io.IOException -> L2d
            xg0 r2 = new xg0     // Catch: java.nio.channels.OverlappingFileLockException -> L22 java.lang.Error -> L24 java.io.IOException -> L26
            r3 = 0
            r2.<init>(r3, r5, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L22 java.lang.Error -> L24 java.io.IOException -> L26
            return r2
        L22:
            r2 = move-exception
            goto L37
        L24:
            r2 = move-exception
            goto L37
        L26:
            r2 = move-exception
            goto L37
        L28:
            r2 = move-exception
        L29:
            r0 = r1
            goto L37
        L2b:
            r2 = move-exception
            goto L29
        L2d:
            r2 = move-exception
            goto L29
        L2f:
            r2 = move-exception
        L30:
            r5 = r1
            r0 = r5
            goto L37
        L33:
            r2 = move-exception
            goto L30
        L35:
            r2 = move-exception
            goto L30
        L37:
            java.lang.String r3 = "CrossProcessLock"
            java.lang.String r4 = "encountered error while creating and acquiring the lock, ignoring"
            android.util.Log.e(r3, r4, r2)
            if (r0 == 0) goto L43
            r0.release()     // Catch: java.io.IOException -> L43
        L43:
            if (r5 == 0) goto L48
            r5.close()     // Catch: java.io.IOException -> L48
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg0.g(android.content.Context):xg0");
    }

    public void A(w61 w61Var, View view, boolean z) {
        w61 w61Var2 = ((m71) this.c).v;
        if (w61Var2 != null) {
            w61Var2.t().l.A(w61Var, view, true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
                m71 m71Var = (m71) this.c;
                if (w61Var == ((w61) xg0Var.b)) {
                    xg0 xg0Var2 = m71Var.l;
                    synchronized (((CopyOnWriteArrayList) xg0Var2.b)) {
                        try {
                            int size = ((CopyOnWriteArrayList) xg0Var2.b).size();
                            int i = 0;
                            while (true) {
                                if (i >= size) {
                                    break;
                                }
                                if (((d71) ((CopyOnWriteArrayList) xg0Var2.b).get(i)).a == xg0Var) {
                                    ((CopyOnWriteArrayList) xg0Var2.b).remove(i);
                                    break;
                                }
                                i++;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    v71.r(view, (FrameLayout) xg0Var.c);
                } else {
                    continue;
                }
            }
        }
    }

    public void B(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.B(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public void C(String str, PrintWriter printWriter) {
        cz1 cz1Var = (cz1) this.c;
        if (cz1Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String strConcat = str.concat("    ");
        int i = 0;
        while (true) {
            jp3 jp3Var = cz1Var.b;
            if (i >= jp3Var.c) {
                return;
            }
            az1 az1Var = (az1) jp3Var.f(i);
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(cz1Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(az1Var.toString());
            printWriter.print(strConcat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(strConcat);
            printWriter.print("mLoader=");
            printWriter.println(az1Var.l);
            g15 g15Var = az1Var.l;
            String strConcat2 = strConcat.concat("  ");
            g15Var.getClass();
            printWriter.print(strConcat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(g15Var.a);
            if (g15Var.b || g15Var.e) {
                printWriter.print(strConcat2);
                printWriter.print("mStarted=");
                printWriter.print(g15Var.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(g15Var.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (g15Var.c || g15Var.d) {
                printWriter.print(strConcat2);
                printWriter.print("mAbandoned=");
                printWriter.print(g15Var.c);
                printWriter.print(" mReset=");
                printWriter.println(g15Var.d);
            }
            if (g15Var.g != null) {
                printWriter.print(strConcat2);
                printWriter.print("mTask=");
                printWriter.print(g15Var.g);
                printWriter.print(" waiting=");
                g15Var.g.getClass();
                printWriter.println(false);
            }
            if (g15Var.h != null) {
                printWriter.print(strConcat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(g15Var.h);
                printWriter.print(" waiting=");
                g15Var.h.getClass();
                printWriter.println(false);
            }
            if (az1Var.n != null) {
                printWriter.print(strConcat);
                printWriter.print("mCallbacks=");
                printWriter.println(az1Var.n);
                bz1 bz1Var = az1Var.n;
                String strConcat3 = strConcat.concat("  ");
                bz1Var.getClass();
                printWriter.print(strConcat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(bz1Var.b);
            }
            printWriter.print(strConcat);
            printWriter.print("mData=");
            g15 g15Var2 = az1Var.l;
            Object objD = az1Var.d();
            g15Var2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (objD == null) {
                sb.append("null");
            } else {
                Class<?> cls = objD.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(strConcat);
            printWriter.print("mStarted=");
            printWriter.println(az1Var.c > 0);
            i++;
        }
    }

    public qy D(qy qyVar) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qy qyVar2 = (qy) obj;
            qy qyVar3 = qyVar2.q;
            if (qyVar2.f != 0 && qyVar3 != null && qyVar3.equals(qyVar)) {
                return qyVar2;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.datatransport.cct.CctBackendFactory E(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg0.E(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public ArrayList F(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        x83 x83VarB = x83.b(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            x83VarB.G(1);
        } else {
            x83VarB.g(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            ArrayList arrayList = new ArrayList(cursorT.getCount());
            while (cursorT.moveToNext()) {
                arrayList.add(cursorT.getString(0));
            }
            return arrayList;
        } finally {
            cursorT.close();
            x83VarB.c();
        }
    }

    public List G() {
        if (((c42) this.c) == null) {
            this.c = new c42(this);
        }
        c42 c42Var = (c42) this.c;
        c42Var.getClass();
        return c42Var;
    }

    public Object I(w12 w12Var) {
        return (vl3) this.c;
    }

    public Object J(float f, float f2, Object obj, Object obj2, float f3, float f4, float f5) {
        w12 w12Var = (w12) this.b;
        w12Var.a = f;
        w12Var.b = f2;
        w12Var.c = obj;
        w12Var.d = obj2;
        w12Var.e = f3;
        w12Var.f = f4;
        w12Var.g = f5;
        return I(w12Var);
    }

    public void K() {
        ((SparseIntArray) this.b).clear();
    }

    public void L() throws IOException {
        String str = (String) this.c;
        if (((FileChannel) this.b) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.b = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = (FileChannel) this.b;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.b = null;
            throw new IllegalStateException(s82.q("Unable to lock file: '", str, "'."), th);
        }
    }

    public void N(long j) {
        qy qyVar;
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        int i = -1;
        while (true) {
            int i2 = size - 1;
            qy qyVar2 = (qy) arrayList.get(size);
            if (qyVar2.f == j) {
                if (i != -1) {
                    if (qyVar2.l()) {
                        qyVar = (qy) arrayList.get(i);
                        size = i;
                    } else {
                        qyVar2 = (qy) arrayList.get(i);
                        qyVar = qyVar2;
                    }
                    qyVar2.q = qyVar;
                    arrayList.remove(size);
                    Log.d("HearingAidDeviceManager", "onHiSyncIdChanged: removed from UI device =" + qyVar + ", with hiSyncId=" + j);
                    ((l35) ((o14) this.b).d).d(qyVar);
                    return;
                }
                i = size;
            }
            if (i2 < 0) {
                return;
            } else {
                size = i2;
            }
        }
    }

    public boolean O(qy qyVar, int i) {
        l35 l35Var = (l35) ((o14) this.b).d;
        if (i == 0) {
            qy qyVarD = D(qyVar);
            if (qyVarD != null) {
                qyVarD.c();
                return true;
            }
            qy qyVar2 = qyVar.q;
            if (qyVar2 == null || !qyVar2.l()) {
                return false;
            }
            l35Var.d(qyVar);
            qyVar.u();
            qyVar.c();
            l35Var.c(qyVar);
            return true;
        }
        if (i != 2) {
            return false;
        }
        N(qyVar.f);
        qy qyVarD2 = D(qyVar);
        if (qyVarD2 == null) {
            return false;
        }
        if (qyVarD2.l()) {
            qyVarD2.c();
            return true;
        }
        l35Var.d(qyVarD2);
        qyVarD2.u();
        qyVarD2.c();
        l35Var.c(qyVarD2);
        return true;
    }

    public void P() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
        }
    }

    public void Q() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qy qyVar = (qy) obj;
            if (qyVar.f == 0) {
                BluetoothDevice bluetoothDevice = qyVar.e;
                je1 je1Var = ((iz1) ((o14) this.b).e).n;
                long jH = je1Var != null ? je1Var.h(bluetoothDevice) : 0L;
                if (jH != 0) {
                    qyVar.f = jH;
                    hashSet.add(Long.valueOf(jH));
                }
            }
        }
        Iterator it = hashSet.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            N(((Number) next).longValue());
        }
    }

    @Override // defpackage.n7
    public void a() {
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) this.b;
        el elVar = styleCreatorActivity.F;
        elVar.a = false;
        v5 v5Var = styleCreatorActivity.E;
        if (v5Var == null) {
            um1.w("binding");
            throw null;
        }
        elVar.a((AppBarLayout) v5Var.f, false);
        styleCreatorActivity.z().x();
    }

    @Override // defpackage.n7
    public void b(int i, boolean z) {
        ((f91) this.c).invoke(Integer.valueOf(i), Boolean.valueOf(z), Boolean.TRUE);
    }

    @Override // defpackage.sa2
    public boolean c() {
        if (((ws3) ((nh0) this.b).d0.getValue()).h()) {
            return true;
        }
        ((StyleCreatorActivity) this.c).F();
        return false;
    }

    @Override // defpackage.nv0
    public Object d() {
        return (l54) this.b;
    }

    @Override // defpackage.nv0
    public boolean e(CharSequence charSequence, int i, int i2, k44 k44Var) {
        if ((k44Var.c & 4) > 0) {
            return true;
        }
        if (((l54) this.b) == null) {
            this.b = new l54(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((xm5) this.c).getClass();
        ((l54) this.b).setSpan(new l44(k44Var), i, i2, 33);
        return true;
    }

    @Override // defpackage.yy
    public Type f() {
        return (Type) this.b;
    }

    @Override // defpackage.yy
    public Object h(qh2 qh2Var) {
        Executor executor = (Executor) this.c;
        return executor == null ? qh2Var : new nl0(executor, qh2Var);
    }

    @Override // defpackage.n7
    public void i(int i) {
        f91 f91Var = (f91) this.c;
        Integer numValueOf = Integer.valueOf(i);
        Boolean bool = Boolean.FALSE;
        f91Var.invoke(numValueOf, bool, bool);
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) this.b;
        el elVar = styleCreatorActivity.F;
        elVar.a = true;
        v5 v5Var = styleCreatorActivity.E;
        if (v5Var == null) {
            um1.w("binding");
            throw null;
        }
        elVar.a((AppBarLayout) v5Var.f, false);
        styleCreatorActivity.z().y();
    }

    public boolean j(long j) {
        Object obj;
        List list = (List) ((l92) this.c).b;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (wx4.y(((qt2) obj).a, j)) {
                break;
            }
            i++;
        }
        qt2 qt2Var = (qt2) obj;
        if (qt2Var != null) {
            return qt2Var.h;
        }
        return false;
    }

    public ys0 k() throws GeneralSecurityException {
        ECPoint eCPoint;
        ct0 ct0Var = (ct0) this.b;
        if (ct0Var == null) {
            ki4.s("Cannot build without a ecdsa public key");
            return null;
        }
        vm2 vm2Var = (vm2) this.c;
        if (vm2Var == null) {
            ki4.s("Cannot build without a private value");
            return null;
        }
        BigInteger bigInteger = (BigInteger) vm2Var.b;
        ECPoint eCPoint2 = ct0Var.p;
        ts0 ts0Var = ct0Var.o.b;
        BigInteger order = ts0Var.b.getOrder();
        if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
            ki4.s("Invalid private value");
            return null;
        }
        ECParameterSpec eCParameterSpec = ts0Var.b;
        if (!wu0.f(eCParameterSpec, wu0.a) && !wu0.f(eCParameterSpec, wu0.b) && !wu0.f(eCParameterSpec, wu0.c)) {
            ki4.s("spec must be NIST P256, P384 or P521");
            return null;
        }
        if (bigInteger.signum() != 1) {
            ki4.s("k must be positive");
            return null;
        }
        if (bigInteger.compareTo(eCParameterSpec.getOrder()) >= 0) {
            ki4.s("k must be smaller than the order of the generator");
            return null;
        }
        EllipticCurve curve = eCParameterSpec.getCurve();
        ECPoint generator = eCParameterSpec.getGenerator();
        wu0.b(generator, curve);
        BigInteger a = eCParameterSpec.getCurve().getA();
        BigInteger bigIntegerD = wu0.d(curve);
        vu0 vu0VarG = wu0.g(ECPoint.POINT_INFINITY, bigIntegerD);
        vu0 vu0VarG2 = wu0.g(generator, bigIntegerD);
        for (int iBitLength = bigInteger.bitLength(); iBitLength >= 0; iBitLength--) {
            if (bigInteger.testBit(iBitLength)) {
                vu0VarG = wu0.a(vu0VarG, vu0VarG2, a, bigIntegerD);
                vu0VarG2 = wu0.c(vu0VarG2, a, bigIntegerD);
            } else {
                vu0VarG2 = wu0.a(vu0VarG, vu0VarG2, a, bigIntegerD);
                vu0VarG = wu0.c(vu0VarG, a, bigIntegerD);
            }
        }
        if (vu0VarG.c.equals(BigInteger.ZERO)) {
            eCPoint = ECPoint.POINT_INFINITY;
        } else {
            BigInteger bigIntegerModInverse = vu0VarG.c.modInverse(bigIntegerD);
            BigInteger bigIntegerMod = bigIntegerModInverse.multiply(bigIntegerModInverse).mod(bigIntegerD);
            eCPoint = new ECPoint(vu0VarG.a.multiply(bigIntegerMod).mod(bigIntegerD), vu0VarG.b.multiply(bigIntegerMod).mod(bigIntegerD).multiply(bigIntegerModInverse).mod(bigIntegerD));
        }
        wu0.b(eCPoint, curve);
        if (eCPoint.equals(eCPoint2)) {
            return new ys0((ct0) this.b, (vm2) this.c);
        }
        ki4.s("Invalid private value");
        return null;
    }

    public bk1 l() {
        final bk1 bk1Var = new bk1((CoordinatorLayout) this.b);
        final g22 g22Var = (g22) this.c;
        q7 q7Var = (q7) bk1Var.c;
        String str = g22Var.a;
        if (str != null) {
            ((TextView) q7Var.f).setText(str);
        }
        String str2 = g22Var.b;
        if (str2 != null) {
            ((Button) q7Var.e).setText(str2);
        }
        Button button = (Button) q7Var.e;
        Button button2 = (Button) q7Var.d;
        final int i = 0;
        button.setOnClickListener(new View.OnClickListener() { // from class: f22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                bk1 bk1Var2 = bk1Var;
                g22 g22Var2 = g22Var;
                switch (i2) {
                    case 0:
                        Runnable runnable = g22Var2.d;
                        if (runnable != null) {
                            runnable.run();
                        }
                        ((CardView) bk1Var2.d).startAnimation(bk1.u(new d5(28, bk1Var2), 0.0f, 1.0f, true));
                        break;
                    default:
                        Runnable runnable2 = g22Var2.e;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                        ((CardView) bk1Var2.d).startAnimation(bk1.u(new d5(28, bk1Var2), 0.0f, 1.0f, true));
                        break;
                }
            }
        });
        String str3 = g22Var.c;
        if (str3 != null) {
            button2.setText(str3);
        }
        final int i2 = 1;
        button2.setOnClickListener(new View.OnClickListener() { // from class: f22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i2;
                bk1 bk1Var2 = bk1Var;
                g22 g22Var2 = g22Var;
                switch (i22) {
                    case 0:
                        Runnable runnable = g22Var2.d;
                        if (runnable != null) {
                            runnable.run();
                        }
                        ((CardView) bk1Var2.d).startAnimation(bk1.u(new d5(28, bk1Var2), 0.0f, 1.0f, true));
                        break;
                    default:
                        Runnable runnable2 = g22Var2.e;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                        ((CardView) bk1Var2.d).startAnimation(bk1.u(new d5(28, bk1Var2), 0.0f, 1.0f, true));
                        break;
                }
            }
        });
        ((TextView) q7Var.f).setTextColor(g22Var.g);
        ((CardView) bk1Var.d).setCardBackgroundColor(g22Var.h);
        ((CardView) q7Var.b).setCardBackgroundColor(g22Var.f);
        ((AppCompatImageView) q7Var.c).setImageDrawable(g22Var.i);
        return bk1Var;
    }

    @Override // defpackage.bz
    public void m(vy vyVar, z63 z63Var) {
        ((nl0) this.c).a.execute(new ya0(this, (bz) this.b, z63Var, 2));
    }

    public void n(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.n(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public void o(boolean z) {
        m71 m71Var = (m71) this.c;
        z61 z61Var = m71Var.t.g;
        w61 w61Var = m71Var.v;
        if (w61Var != null) {
            w61Var.t().l.o(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    @Override // defpackage.tz
    public void onCancel() {
        ((Animator) this.b).end();
        if (m71.H(2)) {
            Log.v("FragmentManager", "Animator from operation " + ((kp3) this.c) + " has been canceled.");
        }
    }

    @Override // defpackage.bz
    public void p(vy vyVar, Throwable th) {
        ((nl0) this.c).a.execute(new ya0(this, (bz) this.b, th, 3));
    }

    public void q(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.q(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public void r(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.r(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public void s(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.s(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public void t(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.t(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 25:
                StringBuilder sb = new StringBuilder(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((bw1) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(boolean z) {
        m71 m71Var = (m71) this.c;
        z61 z61Var = m71Var.t.g;
        w61 w61Var = m71Var.v;
        if (w61Var != null) {
            w61Var.t().l.u(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public void v(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.v(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public void w(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.w(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public void x(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.x(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public void y(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.y(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public void z(boolean z) {
        w61 w61Var = ((m71) this.c).v;
        if (w61Var != null) {
            w61Var.t().l.z(true);
        }
        for (d71 d71Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                d71Var.getClass();
            } else {
                xg0 xg0Var = d71Var.a;
            }
        }
    }

    public /* synthetic */ xg0(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ xg0(int i, boolean z) {
        this.a = i;
    }

    public /* synthetic */ xg0(Object obj, Object obj2, ViewGroup viewGroup, int i) {
        this.a = i;
        this.b = obj2;
        this.c = viewGroup;
    }

    public xg0(Context context) {
        this.a = 8;
        this.b = new CopyOnWriteArrayList();
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        this.c = (NotificationManager) systemService;
    }

    public xg0(WorkDatabase_Impl workDatabase_Impl) {
        this.a = 5;
        this.b = workDatabase_Impl;
        this.c = new bo0(workDatabase_Impl, 0);
    }

    public xg0(String str) {
        this.a = 14;
        this.c = str.concat(".lck");
    }

    public xg0(vl3 vl3Var) {
        this.a = 26;
        this.b = new w12();
        this.c = vl3Var;
    }

    public xg0(bw1 bw1Var, ya4 ya4Var) {
        this.a = 25;
        this.b = bw1Var;
        ya4Var.getClass();
        cg0 cg0Var = cg0.b;
        cg0Var.getClass();
        k24 k24Var = new k24(ya4Var, cz1.d, cg0Var);
        u30 u30VarA = x33.a(cz1.class);
        String strB = u30VarA.b();
        if (strB != null) {
            this.c = (cz1) k24Var.b(u30VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        } else {
            xw.l("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public xg0(m71 m71Var) {
        this.a = 17;
        this.b = new CopyOnWriteArrayList();
        this.c = m71Var;
    }

    public xg0(nl0 nl0Var, bz bzVar) {
        this.a = 3;
        this.c = nl0Var;
        this.b = bzVar;
    }

    public /* synthetic */ xg0(int i, Object obj) {
        this.a = i;
        this.b = obj;
        this.c = null;
    }

    public xg0(CoordinatorLayout coordinatorLayout) {
        this.a = 27;
        this.b = coordinatorLayout;
        g22 g22Var = new g22();
        g22Var.a = null;
        g22Var.b = null;
        g22Var.c = null;
        g22Var.d = null;
        g22Var.e = null;
        g22Var.f = -1;
        g22Var.g = -16777216;
        g22Var.h = -16776961;
        g22Var.i = null;
        this.c = g22Var;
    }

    public xg0(Animator animator) {
        this.a = 16;
        this.b = null;
        this.c = animator;
    }

    public xg0(EditText editText) {
        this.a = 11;
        this.b = editText;
        uv0 uv0Var = new uv0(editText);
        this.c = uv0Var;
        editText.addTextChangedListener(uv0Var);
        if (hv0.b == null) {
            synchronized (hv0.a) {
                try {
                    if (hv0.b == null) {
                        hv0 hv0Var = new hv0();
                        try {
                            hv0.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, hv0.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        hv0.b = hv0Var;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(hv0.b);
    }

    public xg0(Matcher matcher, String str) {
        this.a = 28;
        this.b = matcher;
    }
}
