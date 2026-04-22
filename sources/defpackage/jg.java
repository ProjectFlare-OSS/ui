package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.lang.annotation.Annotation;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jg implements xy0, wy0, ku1 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public jg(Drawable.Callback callback) {
        this.a = 5;
        this.b = new fc2(0);
        this.c = new HashMap();
        this.d = new HashMap();
        this.f = ".ttf";
        if (callback instanceof View) {
            this.e = ((View) callback).getContext().getAssets();
        } else {
            h02.b("LottieDrawable must be inside of a view for images to work.");
            this.e = null;
        }
    }

    public static int[] C(int i, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            m21 m21Var = (m21) obj;
            int i4 = m21Var.a;
            iArr[i2] = i4;
            sparseIntArray.append(i4, m21Var.b);
            i2++;
        }
        return iArr;
    }

    public static jg d(View view) {
        int i = R.id.btn_area;
        if (((LinearLayout) jg0.l(view, R.id.btn_area)) != null) {
            i = R.id.message;
            AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(view, R.id.message);
            if (appCompatTextView != null) {
                i = R.id.negative_btn;
                MaterialButton materialButton = (MaterialButton) jg0.l(view, R.id.negative_btn);
                if (materialButton != null) {
                    i = R.id.positive_btn;
                    MaterialButton materialButton2 = (MaterialButton) jg0.l(view, R.id.positive_btn);
                    if (materialButton2 != null) {
                        i = R.id.title;
                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(view, R.id.title);
                        if (appCompatTextView2 != null) {
                            return new jg((LinearLayout) view, appCompatTextView, materialButton, materialButton2, appCompatTextView2, 11);
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static ArrayList i(List list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        k21 k21Var = new k21();
        k21Var.g = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(k21Var);
            }
            arrayList.add((k21) list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(k21Var);
            }
        }
        return arrayList;
    }

    public void A(Object obj, String str) {
        str.getClass();
        ((LinkedHashMap) this.b).put(str, obj);
        zq3 zq3Var = (zq3) ((LinkedHashMap) this.d).get(str);
        if (zq3Var != null) {
            zq3Var.i(obj);
        }
        zq3 zq3Var2 = (zq3) ((LinkedHashMap) this.e).get(str);
        if (zq3Var2 != null) {
            zq3Var2.i(obj);
        }
    }

    public void B(int i, int i2, k21 k21Var, int i3, int i4, boolean z) {
        float f;
        float f2;
        boolean z2;
        int i5;
        int iMax;
        boolean z3;
        int iZ;
        float f3;
        i21 i21Var = (i21) this.b;
        int i6 = k21Var.e;
        float f4 = k21Var.k;
        float f5 = 0.0f;
        if (f4 <= 0.0f || i3 > i6) {
            return;
        }
        float f6 = (i6 - i3) / f4;
        k21Var.e = i4 + k21Var.f;
        if (!z) {
            k21Var.g = Integer.MIN_VALUE;
        }
        int i7 = 0;
        boolean z4 = false;
        int i8 = 0;
        float f7 = 0.0f;
        while (i7 < k21Var.h) {
            int i9 = k21Var.o + i7;
            View viewB = i21Var.b(i9);
            if (viewB == null || viewB.getVisibility() == 8) {
                f = f5;
                f2 = f6;
                z2 = z4;
                i5 = i7;
            } else {
                j21 j21Var = (j21) viewB.getLayoutParams();
                int flexDirection = i21Var.getFlexDirection();
                f = f5;
                if (flexDirection == 0 || flexDirection == 1) {
                    f2 = f6;
                    z2 = z4;
                    int measuredWidth = viewB.getMeasuredWidth();
                    long[] jArr = (long[]) this.f;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i9];
                    }
                    int measuredHeight = viewB.getMeasuredHeight();
                    long[] jArr2 = (long[]) this.f;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i9] >> 32);
                    }
                    if (((boolean[]) this.c)[i9] || j21Var.k() <= f) {
                        i5 = i7;
                    } else {
                        float fK = measuredWidth - (j21Var.k() * f2);
                        if (i7 == k21Var.h - 1) {
                            fK += f7;
                            f7 = f;
                        }
                        int iRound = Math.round(fK);
                        if (iRound < j21Var.o()) {
                            iRound = j21Var.o();
                            ((boolean[]) this.c)[i9] = true;
                            k21Var.k -= j21Var.k();
                            z2 = true;
                            i5 = i7;
                        } else {
                            float f8 = (fK - iRound) + f7;
                            i5 = i7;
                            double d = f8;
                            if (d > 1.0d) {
                                iRound++;
                                f8 -= 1.0f;
                            } else if (d < -1.0d) {
                                iRound--;
                                f8 += 1.0f;
                            }
                            f7 = f8;
                        }
                        int iS = s(i2, j21Var, k21Var.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewB.measure(iMakeMeasureSpec, iS);
                        int measuredWidth2 = viewB.getMeasuredWidth();
                        int measuredHeight2 = viewB.getMeasuredHeight();
                        H(i9, iMakeMeasureSpec, iS, viewB);
                        i21Var.i(viewB, i9);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i8, i21Var.k(viewB) + j21Var.r() + j21Var.t() + measuredHeight);
                    k21Var.e = j21Var.y() + j21Var.s() + measuredWidth + k21Var.e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewB.getMeasuredHeight();
                    long[] jArr3 = (long[]) this.f;
                    if (jArr3 != null) {
                        f2 = f6;
                        measuredHeight3 = (int) (jArr3[i9] >> 32);
                    } else {
                        f2 = f6;
                    }
                    int measuredWidth3 = viewB.getMeasuredWidth();
                    long[] jArr4 = (long[]) this.f;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i9];
                    }
                    if (((boolean[]) this.c)[i9] || j21Var.k() <= f) {
                        z3 = z4;
                    } else {
                        float fK2 = measuredHeight3 - (j21Var.k() * f2);
                        if (i7 == k21Var.h - 1) {
                            fK2 += f7;
                            f7 = f;
                        }
                        int iRound2 = Math.round(fK2);
                        if (iRound2 < j21Var.z()) {
                            iZ = j21Var.z();
                            ((boolean[]) this.c)[i9] = true;
                            k21Var.k -= j21Var.k();
                            z3 = true;
                        } else {
                            float f9 = (fK2 - iRound2) + f7;
                            boolean z5 = z4;
                            double d2 = f9;
                            if (d2 > 1.0d) {
                                iZ = iRound2 + 1;
                                f3 = f9 - 1.0f;
                            } else if (d2 < -1.0d) {
                                iZ = iRound2 - 1;
                                f3 = f9 + 1.0f;
                            } else {
                                iZ = iRound2;
                                z3 = z5;
                                f7 = f9;
                            }
                            f7 = f3;
                            z3 = z5;
                        }
                        int iT = t(i, j21Var, k21Var.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iZ, 1073741824);
                        viewB.measure(iT, iMakeMeasureSpec2);
                        int measuredWidth4 = viewB.getMeasuredWidth();
                        int measuredHeight4 = viewB.getMeasuredHeight();
                        H(i9, iT, iMakeMeasureSpec2, viewB);
                        i21Var.i(viewB, i9);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i8, i21Var.k(viewB) + j21Var.y() + j21Var.s() + measuredWidth3);
                    k21Var.e = j21Var.r() + j21Var.t() + measuredHeight3 + k21Var.e;
                    z2 = z3;
                    i5 = i7;
                }
                k21Var.g = Math.max(k21Var.g, iMax);
                i8 = iMax;
            }
            i7 = i5 + 1;
            f5 = f;
            z4 = z2;
            f6 = f2;
        }
        if (!z4 || i6 == k21Var.e) {
            return;
        }
        B(i, i2, k21Var, i3, i4, true);
    }

    public void D(View view, int i, int i2) {
        j21 j21Var = (j21) view.getLayoutParams();
        int iS = (i - j21Var.s()) - j21Var.y();
        i21 i21Var = (i21) this.b;
        int iMin = Math.min(Math.max(iS - i21Var.k(view), j21Var.o()), j21Var.E());
        long[] jArr = (long[]) this.f;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i2] >> 32) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        H(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        i21Var.i(view, i2);
    }

    public void E(View view, int i, int i2) {
        j21 j21Var = (j21) view.getLayoutParams();
        int iT = (i - j21Var.t()) - j21Var.r();
        i21 i21Var = (i21) this.b;
        int iMin = Math.min(Math.max(iT - i21Var.k(view), j21Var.z()), j21Var.D());
        long[] jArr = (long[]) this.f;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i2] : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        H(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        i21Var.i(view, i2);
    }

    public void F(int i) {
        View viewB;
        i21 i21Var = (i21) this.b;
        if (i >= i21Var.getFlexItemCount()) {
            return;
        }
        int flexDirection = i21Var.getFlexDirection();
        if (i21Var.getAlignItems() != 4) {
            for (k21 k21Var : i21Var.getFlexLinesInternal()) {
                ArrayList arrayList = k21Var.n;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    Integer num = (Integer) obj;
                    View viewB2 = i21Var.b(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        E(viewB2, k21Var.g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            xw.l(pk4.k(flexDirection, "Invalid flex direction: "));
                            return;
                        }
                        D(viewB2, k21Var.g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = (int[]) this.d;
        List flexLinesInternal = i21Var.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i3 = iArr != null ? iArr[i] : 0; i3 < size2; i3++) {
            k21 k21Var2 = (k21) flexLinesInternal.get(i3);
            int i4 = k21Var2.h;
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = k21Var2.o + i5;
                if (i5 < i21Var.getFlexItemCount() && (viewB = i21Var.b(i6)) != null && viewB.getVisibility() != 8) {
                    j21 j21Var = (j21) viewB.getLayoutParams();
                    if (j21Var.d() == -1 || j21Var.d() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            E(viewB, k21Var2.g, i6);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                xw.l(pk4.k(flexDirection, "Invalid flex direction: "));
                                return;
                            }
                            D(viewB, k21Var2.g, i6);
                        }
                    }
                }
            }
        }
    }

    public void G(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List list = (List) this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ie0) list.get(i)).getClass();
        }
    }

    public void H(int i, int i2, int i3, View view) {
        long[] jArr = (long[]) this.e;
        if (jArr != null) {
            jArr[i] = (((long) i2) & 4294967295L) | (((long) i3) << 32);
        }
        long[] jArr2 = (long[]) this.f;
        if (jArr2 != null) {
            jArr2[i] = (((long) view.getMeasuredHeight()) << 32) | (((long) view.getMeasuredWidth()) & 4294967295L);
        }
    }

    @Override // defpackage.ku1
    public boolean a() {
        return ((ta4) this.f) != null;
    }

    public sz b(op opVar, o81 o81Var) {
        int i;
        int i2;
        int i3;
        t33 t33Var = new t33();
        t33Var.a = -1;
        synchronized (this.b) {
            Throwable th = (Throwable) this.c;
            if (th != null) {
                opVar.b(th);
                return ke1.d;
            }
            qm qmVar = (qm) this.d;
            do {
                i = qmVar.get();
                i2 = i + 1;
            } while (!qmVar.compareAndSet(i, i2));
            int i4 = 0;
            boolean z = (134217727 & i2) == 1;
            t33Var.a = (i2 >>> 27) & 15;
            ((ec2) this.e).a(opVar);
            if (z && o81Var != null) {
                try {
                    o81Var.invoke();
                } catch (Throwable th2) {
                    synchronized (this.b) {
                        try {
                            if (((Throwable) this.c) == null) {
                                this.c = th2;
                                ec2 ec2Var = (ec2) this.e;
                                Object[] objArr = ec2Var.a;
                                int i5 = ec2Var.b;
                                for (int i6 = 0; i6 < i5; i6++) {
                                    ((op) objArr[i6]).b(th2);
                                }
                                ((ec2) this.e).d();
                                qm qmVar2 = (qm) this.d;
                                do {
                                    i3 = qmVar2.get();
                                } while (!qmVar2.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            return new l92(new np(opVar, this, t33Var, i4));
        }
    }

    public void c(List list, k21 k21Var, int i, int i2) {
        k21Var.m = i2;
        ((i21) this.b).h(k21Var);
        k21Var.p = i;
        list.add(k21Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x039a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x039f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(defpackage.l21 r28, int r29, int r30, int r31, int r32, int r33, java.util.List r34) {
        /*
            Method dump skipped, instruction units count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg.e(l21, int, int, int, int, int, java.util.List):void");
    }

    public yy f(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.f;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            yy yyVarA = ((xy) list.get(i)).a(type, annotationArr);
            if (yyVarA != null) {
                return yyVarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((xy) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            j21 r0 = (defpackage.j21) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.o()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.o()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.E()
            if (r1 <= r3) goto L26
            int r1 = r0.E()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.z()
            if (r2 >= r5) goto L32
            int r2 = r0.z()
            goto L3e
        L32:
            int r5 = r0.D()
            if (r2 <= r5) goto L3d
            int r2 = r0.D()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L57
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.H(r8, r1, r0, r7)
            java.lang.Object r6 = r6.b
            i21 r6 = (defpackage.i21) r6
            r6.i(r7, r8)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg.g(android.view.View, int):void");
    }

    @Override // defpackage.zy2
    public Object get() {
        switch (this.a) {
            case 2:
                return new om0((Executor) ((zy2) this.b).get(), (k92) ((zy2) this.c).get(), (bk1) ((jo2) this.d).get(), (qb3) ((zy2) this.e).get(), (qb3) ((zy2) this.f).get());
            case 7:
                return new g53((e04) ((zy2) this.b).get(), (g11) ((zy2) this.c).get(), (hl) ((zy2) this.d).get(), (h53) ((zy2) this.e).get(), (hi3) ((yy2) this.f).get());
            default:
                return new ph3((a11) ((u3) this.b).a, (g11) ((zy2) this.c).get(), (xh3) ((zy2) this.d).get(), (jx0) ((yy2) this.e).get(), (ye0) ((zy2) this.f).get());
        }
    }

    @Override // defpackage.ku1
    public Object getValue() {
        ta4 ta4Var = (ta4) this.f;
        if (ta4Var != null) {
            return ta4Var;
        }
        ya4 ya4Var = (ya4) ((o81) this.c).invoke();
        wa4 wa4Var = (wa4) ((o81) this.d).invoke();
        dg0 dg0Var = (dg0) ((o81) this.e).invoke();
        ya4Var.getClass();
        wa4Var.getClass();
        dg0Var.getClass();
        k24 k24Var = new k24(ya4Var, wa4Var, dg0Var);
        u30 u30Var = (u30) this.b;
        String strB = u30Var.b();
        if (strB == null) {
            xw.l("Local and anonymous classes can not be ViewModels");
            return null;
        }
        ta4 ta4VarB = k24Var.b(u30Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        this.f = ta4VarB;
        return ta4VarB;
    }

    public void h(int i, List list) {
        int i2 = ((int[]) this.d)[i];
        if (i2 == -1) {
            i2 = 0;
        }
        if (list.size() > i2) {
            list.subList(i2, list.size()).clear();
        }
        int[] iArr = (int[]) this.d;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = (long[]) this.e;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    public Object j() {
        if (!s73.class.isInterface()) {
            xw.l("API declarations must be interfaces.");
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(s73.class);
        while (!arrayDeque.isEmpty()) {
            Class cls = (Class) arrayDeque.removeFirst();
            if (cls.getTypeParameters().length != 0) {
                StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                sb.append(cls.getName());
                if (cls != s73.class) {
                    sb.append(" which is an interface of ");
                    sb.append(s73.class.getName());
                }
                throw new IllegalArgumentException(sb.toString());
            }
            Collections.addAll(arrayDeque, cls.getInterfaces());
        }
        return Proxy.newProxyInstance(s73.class.getClassLoader(), new Class[]{s73.class}, new p73(this));
    }

    public ArrayList k(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            j21 j21Var = (j21) ((i21) this.b).e(i2).getLayoutParams();
            m21 m21Var = new m21();
            m21Var.b = j21Var.getOrder();
            m21Var.a = i2;
            arrayList.add(m21Var);
        }
        return arrayList;
    }

    public void l(int i, int i2, int i3) {
        int mode;
        int size;
        i21 i21Var = (i21) this.b;
        int flexDirection = i21Var.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        } else if (flexDirection != 2 && flexDirection != 3) {
            xw.l(pk4.k(flexDirection, "Invalid flex direction: "));
            return;
        } else {
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        }
        List<k21> flexLinesInternal = i21Var.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = i21Var.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                ((k21) flexLinesInternal.get(0)).g = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = i21Var.getAlignContent();
                if (alignContent == 1) {
                    k21 k21Var = new k21();
                    k21Var.g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, k21Var);
                    return;
                }
                if (alignContent == 2) {
                    i21Var.setFlexLines(i(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f = 0.0f;
                    while (i4 < size4) {
                        arrayList.add((k21) flexLinesInternal.get(i4));
                        if (i4 != flexLinesInternal.size() - 1) {
                            k21 k21Var2 = new k21();
                            if (i4 == flexLinesInternal.size() - 2) {
                                k21Var2.g = Math.round(f + size3);
                                f = 0.0f;
                            } else {
                                k21Var2.g = Math.round(size3);
                            }
                            int i5 = k21Var2.g;
                            float f2 = (size3 - i5) + f;
                            if (f2 > 1.0f) {
                                k21Var2.g = i5 + 1;
                                f2 -= 1.0f;
                            } else if (f2 < -1.0f) {
                                k21Var2.g = i5 - 1;
                                f2 += 1.0f;
                            }
                            f = f2;
                            arrayList.add(k21Var2);
                        }
                        i4++;
                    }
                    i21Var.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        i21Var.setFlexLines(i(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    k21 k21Var3 = new k21();
                    k21Var3.g = size5;
                    for (k21 k21Var4 : flexLinesInternal) {
                        arrayList2.add(k21Var3);
                        arrayList2.add(k21Var4);
                        arrayList2.add(k21Var3);
                    }
                    i21Var.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f3 = 0.0f;
                    while (i4 < size7) {
                        k21 k21Var5 = (k21) flexLinesInternal.get(i4);
                        float f4 = k21Var5.g + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f4 += f3;
                            f3 = 0.0f;
                        }
                        int iRound = Math.round(f4);
                        float f5 = (f4 - iRound) + f3;
                        if (f5 > 1.0f) {
                            iRound++;
                            f5 -= 1.0f;
                        } else if (f5 < -1.0f) {
                            iRound--;
                            f5 += 1.0f;
                        }
                        f3 = f5;
                        k21Var5.g = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    public void m(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        jg jgVar;
        int i4;
        int i5;
        i21 i21Var = (i21) this.b;
        int flexItemCount = i21Var.getFlexItemCount();
        boolean[] zArr = (boolean[]) this.c;
        if (zArr == null) {
            this.c = new boolean[Math.max(flexItemCount, 10)];
        } else if (zArr.length < flexItemCount) {
            this.c = new boolean[Math.max(zArr.length * 2, flexItemCount)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i3 >= i21Var.getFlexItemCount()) {
            return;
        }
        int flexDirection = i21Var.getFlexDirection();
        int flexDirection2 = i21Var.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = i21Var.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = i21Var.getPaddingLeft();
            paddingRight = i21Var.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                xw.l(pk4.k(flexDirection, "Invalid flex direction: "));
                return;
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = i21Var.getLargestMainSize();
            }
            paddingLeft = i21Var.getPaddingTop();
            paddingRight = i21Var.getPaddingBottom();
        }
        int i6 = paddingRight + paddingLeft;
        int i7 = size;
        int[] iArr = (int[]) this.d;
        int i8 = iArr != null ? iArr[i3] : 0;
        List flexLinesInternal = i21Var.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i8 < size2) {
            k21 k21Var = (k21) flexLinesInternal.get(i8);
            int i9 = k21Var.e;
            if (i9 >= i7 || !k21Var.q) {
                jgVar = this;
                i4 = i;
                i5 = i2;
                if (i9 > i7 && k21Var.r) {
                    jgVar.B(i4, i5, k21Var, i7, i6, false);
                }
            } else {
                jgVar = this;
                i4 = i;
                i5 = i2;
                jgVar.q(i4, i5, k21Var, i7, i6, false);
            }
            i8++;
            this = jgVar;
            i = i4;
            i2 = i5;
        }
    }

    public void n(int i) {
        int[] iArr = (int[]) this.d;
        if (iArr == null) {
            this.d = new int[Math.max(i, 10)];
        } else if (iArr.length < i) {
            this.d = Arrays.copyOf((int[]) this.d, Math.max(iArr.length * 2, i));
        }
    }

    public void o(int i) {
        long[] jArr = (long[]) this.e;
        if (jArr == null) {
            this.e = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.e = Arrays.copyOf((long[]) this.e, Math.max(jArr.length * 2, i));
        }
    }

    public void p(int i) {
        long[] jArr = (long[]) this.f;
        if (jArr == null) {
            this.f = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.f = Arrays.copyOf((long[]) this.f, Math.max(jArr.length * 2, i));
        }
    }

    public void q(int i, int i2, k21 k21Var, int i3, int i4, boolean z) {
        int i5;
        float f;
        float f2;
        int iMax;
        double d;
        double d2;
        i21 i21Var = (i21) this.b;
        float f3 = k21Var.j;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 < (i5 = k21Var.e)) {
            return;
        }
        float f5 = (i3 - i5) / f3;
        k21Var.e = i4 + k21Var.f;
        if (!z) {
            k21Var.g = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f6 = 0.0f;
        while (i6 < k21Var.h) {
            int i8 = k21Var.o + i6;
            View viewB = i21Var.b(i8);
            if (viewB == null || viewB.getVisibility() == 8) {
                f = f4;
                f2 = f5;
                z2 = z2;
            } else {
                j21 j21Var = (j21) viewB.getLayoutParams();
                int flexDirection = i21Var.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    f2 = f5;
                    boolean z3 = z2;
                    int measuredWidth = viewB.getMeasuredWidth();
                    long[] jArr = (long[]) this.f;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i8];
                    }
                    int measuredHeight = viewB.getMeasuredHeight();
                    long[] jArr2 = (long[]) this.f;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i8] >> 32);
                    }
                    if (((boolean[]) this.c)[i8] || j21Var.v() <= f) {
                        z2 = z3;
                    } else {
                        float fV = (j21Var.v() * f2) + measuredWidth;
                        if (i6 == k21Var.h - 1) {
                            fV += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fV);
                        if (iRound > j21Var.E()) {
                            iRound = j21Var.E();
                            ((boolean[]) this.c)[i8] = true;
                            k21Var.j -= j21Var.v();
                            z2 = true;
                        } else {
                            float f7 = (fV - iRound) + f6;
                            double d3 = f7;
                            if (d3 > 1.0d) {
                                iRound++;
                                d = d3 - 1.0d;
                            } else {
                                if (d3 < -1.0d) {
                                    iRound--;
                                    d = d3 + 1.0d;
                                }
                                f6 = f7;
                                z2 = z3;
                            }
                            f7 = (float) d;
                            f6 = f7;
                            z2 = z3;
                        }
                        int iS = s(i2, j21Var, k21Var.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewB.measure(iMakeMeasureSpec, iS);
                        int measuredWidth2 = viewB.getMeasuredWidth();
                        int measuredHeight2 = viewB.getMeasuredHeight();
                        H(i8, iMakeMeasureSpec, iS, viewB);
                        i21Var.i(viewB, i8);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i7, i21Var.k(viewB) + j21Var.r() + j21Var.t() + measuredHeight);
                    k21Var.e = j21Var.y() + j21Var.s() + measuredWidth + k21Var.e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewB.getMeasuredHeight();
                    long[] jArr3 = (long[]) this.f;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i8] >> 32);
                    }
                    int measuredWidth3 = viewB.getMeasuredWidth();
                    long[] jArr4 = (long[]) this.f;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i8];
                    }
                    if (((boolean[]) this.c)[i8] || j21Var.v() <= f) {
                        f2 = f5;
                        z2 = z2;
                    } else {
                        float fV2 = (j21Var.v() * f5) + measuredHeight3;
                        if (i6 == k21Var.h - 1) {
                            fV2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fV2);
                        if (iRound2 > j21Var.D()) {
                            iRound2 = j21Var.D();
                            ((boolean[]) this.c)[i8] = true;
                            k21Var.j -= j21Var.v();
                            z2 = true;
                            f2 = f5;
                        } else {
                            float f8 = (fV2 - iRound2) + f6;
                            f2 = f5;
                            boolean z4 = z2;
                            double d4 = f8;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d2 = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    iRound2--;
                                    d2 = d4 + 1.0d;
                                }
                                f6 = f8;
                                z2 = z4;
                            }
                            f8 = (float) d2;
                            f6 = f8;
                            z2 = z4;
                        }
                        int iT = t(i, j21Var, k21Var.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewB.measure(iT, iMakeMeasureSpec2);
                        int measuredWidth4 = viewB.getMeasuredWidth();
                        int measuredHeight4 = viewB.getMeasuredHeight();
                        H(i8, iT, iMakeMeasureSpec2, viewB);
                        i21Var.i(viewB, i8);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i7, i21Var.k(viewB) + j21Var.y() + j21Var.s() + measuredWidth3);
                    k21Var.e = j21Var.r() + j21Var.t() + measuredHeight3 + k21Var.e;
                }
                k21Var.g = Math.max(k21Var.g, iMax);
                i7 = iMax;
            }
            i6++;
            f4 = f;
            f5 = f2;
        }
        if (!z2 || i5 == k21Var.e) {
            return;
        }
        q(i, i2, k21Var, i3, i4, true);
    }

    public void r(q81 q81Var) {
        int i;
        synchronized (this.b) {
            try {
                ec2 ec2Var = (ec2) this.e;
                this.e = (ec2) this.f;
                this.f = ec2Var;
                qm qmVar = (qm) this.d;
                do {
                    i = qmVar.get();
                } while (!qmVar.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
                int i2 = ec2Var.b;
                for (int i3 = 0; i3 < i2; i3++) {
                    q81Var.invoke(ec2Var.f(i3));
                }
                ec2Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int s(int i, j21 j21Var, int i2) {
        i21 i21Var = (i21) this.b;
        int iG = i21Var.g(i, j21Var.r() + j21Var.t() + i21Var.getPaddingBottom() + i21Var.getPaddingTop() + i2, j21Var.c());
        int size = View.MeasureSpec.getSize(iG);
        return size > j21Var.D() ? View.MeasureSpec.makeMeasureSpec(j21Var.D(), View.MeasureSpec.getMode(iG)) : size < j21Var.z() ? View.MeasureSpec.makeMeasureSpec(j21Var.z(), View.MeasureSpec.getMode(iG)) : iG;
    }

    public int t(int i, j21 j21Var, int i2) {
        i21 i21Var = (i21) this.b;
        int iC = i21Var.c(i, j21Var.y() + j21Var.s() + i21Var.getPaddingRight() + i21Var.getPaddingLeft() + i2, j21Var.p());
        int size = View.MeasureSpec.getSize(iC);
        return size > j21Var.E() ? View.MeasureSpec.makeMeasureSpec(j21Var.E(), View.MeasureSpec.getMode(iC)) : size < j21Var.o() ? View.MeasureSpec.makeMeasureSpec(j21Var.o(), View.MeasureSpec.getMode(iC)) : iC;
    }

    public int u() {
        ki1 ki1Var = (ki1) this.d;
        if (ki1Var == null) {
            um1.w("currentLockType");
            throw null;
        }
        int iOrdinal = ki1Var.ordinal();
        if (iOrdinal == 0) {
            return R.layout.overlay_corner_premium;
        }
        if (iOrdinal == 1) {
            return R.layout.overlay_corner_rewarded_ad;
        }
        if (iOrdinal != 2) {
            ki4.a();
            return 0;
        }
        ki4.g("This should not happen");
        return 0;
    }

    public void v(View view, k21 k21Var, int i, int i2, int i3, int i4) {
        j21 j21Var = (j21) view.getLayoutParams();
        i21 i21Var = (i21) this.b;
        int alignItems = i21Var.getAlignItems();
        if (j21Var.d() != -1) {
            alignItems = j21Var.d();
        }
        int i5 = k21Var.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (i21Var.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - j21Var.r(), i3, i6 - j21Var.r());
                    return;
                }
                int measuredHeight = view.getMeasuredHeight();
                int iT = j21Var.t() + measuredHeight + (i2 - i5);
                int measuredHeight2 = view.getMeasuredHeight();
                view.layout(i, iT, i3, j21Var.t() + measuredHeight2 + (i4 - i5));
                return;
            }
            if (alignItems == 2) {
                int iT2 = ((j21Var.t() + (i5 - view.getMeasuredHeight())) - j21Var.r()) / 2;
                if (i21Var.getFlexWrap() != 2) {
                    int i7 = i2 + iT2;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - iT2;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                int flexWrap = i21Var.getFlexWrap();
                int i9 = k21Var.l;
                if (flexWrap != 2) {
                    int iMax = Math.max(i9 - view.getBaseline(), j21Var.t());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (i9 - view.getMeasuredHeight()), j21Var.r());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (i21Var.getFlexWrap() != 2) {
            view.layout(i, j21Var.t() + i2, i3, j21Var.t() + i4);
        } else {
            view.layout(i, i2 - j21Var.r(), i3, i4 - j21Var.r());
        }
    }

    public void w(View view, k21 k21Var, boolean z, int i, int i2, int i3, int i4) {
        j21 j21Var = (j21) view.getLayoutParams();
        int alignItems = ((i21) this.b).getAlignItems();
        if (j21Var.d() != -1) {
            alignItems = j21Var.d();
        }
        int i5 = k21Var.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - j21Var.y(), i2, ((i3 + i5) - view.getMeasuredWidth()) - j21Var.y(), i4);
                    return;
                }
                int measuredWidth = view.getMeasuredWidth();
                view.layout(j21Var.s() + measuredWidth + (i - i5), i2, j21Var.s() + view.getMeasuredWidth() + (i3 - i5), i4);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int marginStart = ((marginLayoutParams.getMarginStart() + (i5 - view.getMeasuredWidth())) - marginLayoutParams.getMarginEnd()) / 2;
                if (z) {
                    view.layout(i - marginStart, i2, i3 - marginStart, i4);
                    return;
                } else {
                    view.layout(i + marginStart, i2, i3 + marginStart, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z) {
            view.layout(i - j21Var.y(), i2, i3 - j21Var.y(), i4);
        } else {
            view.layout(j21Var.s() + i, i2, j21Var.s() + i3, i4);
        }
    }

    public void x(li1 li1Var) {
        s42 s42Var = (s42) this.b;
        if (s42Var == null) {
            um1.w("premiumActionListener");
            throw null;
        }
        ki1 ki1Var = (ki1) this.d;
        if (ki1Var == null) {
            um1.w("currentLockType");
            throw null;
        }
        ts3 ts3Var = (ts3) s42Var.b;
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) ts3Var.V();
        int iOrdinal = ki1Var.ordinal();
        if (iOrdinal == 0) {
            styleCreatorActivity.F();
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return;
            }
            ki4.a();
            return;
        }
        String strV = ts3Var.v(R.string.rewarded_ad_title_edit_setting);
        strV.getClass();
        ya0 ya0Var = new ya0(styleCreatorActivity, ts3Var, li1Var, 14);
        co0 co0Var = ((ws3) ts3Var.V.getValue()).j;
        if (co0Var != null) {
            styleCreatorActivity.G(strV, ya0Var, co0Var);
        } else {
            um1.w("styleCreatorRewardedAdController");
            throw null;
        }
    }

    public je0 y(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List list = (List) this.e;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            je0 je0VarA = ((ie0) list.get(i)).a(type);
            if (je0VarA != null) {
                return je0VarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((ie0) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public je0 z(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.e;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            je0 je0VarB = ((ie0) list.get(i)).b(type, annotationArr, this);
            if (je0VarB != null) {
                return je0VarB;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((ie0) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public jg(cg cgVar, dg dgVar, dg dgVar2, dg dgVar3, dg dgVar4) {
        this.a = 3;
        this.b = cgVar;
        this.d = dgVar;
        this.e = dgVar2;
        this.c = dgVar3;
        this.f = dgVar4;
    }

    public jg(Map map) {
        this.a = 9;
        map.getClass();
        this.b = new LinkedHashMap(map);
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new h80(4, this);
    }

    public jg(int i) {
        this.a = i;
        switch (i) {
            case 6:
                this.f = new Handler();
                break;
            default:
                this.b = new Object();
                this.d = new qm(0);
                this.e = new ec2();
                this.f = new ec2();
                break;
        }
    }

    public /* synthetic */ jg(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public jg(u30 u30Var, o81 o81Var, o81 o81Var2) {
        this.a = 12;
        r5 r5Var = new r5(20);
        this.b = u30Var;
        this.c = o81Var;
        this.d = o81Var2;
        this.e = r5Var;
    }

    public jg(sh2 sh2Var, ih1 ih1Var, List list, List list2) {
        this.a = 8;
        this.b = new ConcurrentHashMap();
        this.c = sh2Var;
        this.d = ih1Var;
        this.e = list;
        this.f = list2;
    }

    public jg(i21 i21Var) {
        this.a = 4;
        this.b = i21Var;
    }
}
