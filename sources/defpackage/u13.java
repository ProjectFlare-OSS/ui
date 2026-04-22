package defpackage;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u13 {
    public long a;
    public int b;
    public final Object c;
    public Object d;
    public final Serializable e;

    public u13(lx3 lx3Var, int i, long j) {
        lx3Var.getClass();
        TimeUnit timeUnit = TimeUnit.MINUTES;
        timeUnit.getClass();
        this.b = i;
        this.a = timeUnit.toNanos(j);
        this.c = lx3Var.e();
        this.d = new rg1(this, pk4.p(new StringBuilder(), k74.g, " ConnectionPool"));
        this.e = new ConcurrentLinkedQueue();
        if (j > 0) {
            return;
        }
        xw.o(pk4.m(j, "keepAliveDuration <= 0: "));
        throw null;
    }

    public ObjectAnimator a() {
        HashMap map = (HashMap) this.e;
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[map.size()];
        Iterator it = map.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            cq3 cq3Var = (cq3) ((Map.Entry) it.next()).getValue();
            float[] fArr = cq3Var.a;
            Keyframe[] keyframeArr = new Keyframe[fArr.length];
            int i2 = this.b;
            float f = fArr[i2];
            while (true) {
                int i3 = this.b;
                Object[] objArr = cq3Var.c;
                if (i2 < objArr.length + i3) {
                    int i4 = i2 - i3;
                    int length = i2 % objArr.length;
                    float f2 = fArr[length] - f;
                    if (f2 < 0.0f) {
                        f2 += fArr[fArr.length - 1];
                    }
                    if (cq3Var instanceof dq3) {
                        keyframeArr[i4] = Keyframe.ofInt(f2, ((Integer) objArr[length]).intValue());
                    } else if (cq3Var instanceof bq3) {
                        keyframeArr[i4] = Keyframe.ofFloat(f2, ((Float) objArr[length]).floatValue());
                    } else {
                        keyframeArr[i4] = Keyframe.ofObject(f2, objArr[length]);
                    }
                    i2++;
                }
            }
            propertyValuesHolderArr[i] = PropertyValuesHolder.ofKeyframe(cq3Var.b, keyframeArr);
            i++;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder((aq3) this.c, propertyValuesHolderArr);
        objectAnimatorOfPropertyValuesHolder.setDuration(this.a);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        objectAnimatorOfPropertyValuesHolder.setInterpolator((Interpolator) this.d);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0031 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(defpackage.z6 r5, defpackage.q13 r6, java.util.ArrayList r7, boolean r8) {
        /*
            r4 = this;
            java.io.Serializable r4 = r4.e
            java.util.concurrent.ConcurrentLinkedQueue r4 = (java.util.concurrent.ConcurrentLinkedQueue) r4
            java.util.Iterator r4 = r4.iterator()
        L8:
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L35
            java.lang.Object r0 = r4.next()
            t13 r0 = (defpackage.t13) r0
            r0.getClass()
            monitor-enter(r0)
            r2 = 1
            if (r8 == 0) goto L26
            tg1 r3 = r0.g     // Catch: java.lang.Throwable -> L24
            if (r3 == 0) goto L21
            r1 = r2
        L21:
            if (r1 == 0) goto L31
            goto L26
        L24:
            r4 = move-exception
            goto L33
        L26:
            boolean r1 = r0.h(r5, r7)     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L31
            r6.c(r0)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            goto L8
        L33:
            monitor-exit(r0)
            throw r4
        L35:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u13.b(z6, q13, java.util.ArrayList, boolean):boolean");
    }

    public void c(float... fArr) {
        pr1 pr1Var = new pr1(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f), new float[0]);
        pr1Var.b = fArr;
        this.d = pr1Var;
    }

    public void d(float[] fArr, Property property, Float[] fArr2) {
        int length = fArr.length;
        int length2 = fArr2.length;
        if (length == length2) {
            ((HashMap) this.e).put(property.getName(), new bq3(fArr, property, fArr2));
        } else {
            xw.p(String.format(Locale.getDefault(), "The fractions.length must equal values.length, fraction.length[%d], values.length[%d]", Integer.valueOf(length), Integer.valueOf(length2)));
        }
    }

    public void e(float[] fArr, Property property, Integer[] numArr) {
        int length = fArr.length;
        int length2 = numArr.length;
        if (length == length2) {
            ((HashMap) this.e).put(property.getName(), new dq3(fArr, property, numArr));
        } else {
            xw.p(String.format(Locale.getDefault(), "The fractions.length must equal values.length, fraction.length[%d], values.length[%d]", Integer.valueOf(length), Integer.valueOf(length2)));
        }
    }

    public int f(t13 t13Var, long j) {
        byte[] bArr = k74.a;
        ArrayList arrayList = t13Var.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + t13Var.b.a.h + " was leaked. Did you forget to close a response body?";
                us2 us2Var = us2.a;
                us2.a.j(((o13) reference).a, str);
                arrayList.remove(i);
                t13Var.j = true;
                if (arrayList.isEmpty()) {
                    t13Var.q = j - this.a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public u13(aq3 aq3Var) {
        this.a = 2000L;
        this.b = 0;
        this.e = new HashMap();
        this.c = aq3Var;
    }
}
