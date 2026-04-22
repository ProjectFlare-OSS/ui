package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ad0;
import defpackage.bd0;
import defpackage.ed0;
import defpackage.hd1;
import defpackage.jk3;
import defpackage.lc0;
import defpackage.ly2;
import defpackage.m03;
import defpackage.mc0;
import defpackage.nc0;
import defpackage.oc0;
import defpackage.pc0;
import defpackage.yc0;
import defpackage.yt;
import defpackage.zw1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static jk3 p;
    public final SparseArray a;
    public final ArrayList b;
    public final bd0 c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public int i;
    public yc0 j;
    public ly2 k;
    public int l;
    public HashMap m;
    public final SparseArray n;
    public final oc0 o;

    public ConstraintLayout(Context context) {
        super(context);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new bd0();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.g = Integer.MAX_VALUE;
        this.h = true;
        this.i = 257;
        this.j = null;
        this.k = null;
        this.l = -1;
        this.m = new HashMap();
        this.n = new SparseArray();
        this.o = new oc0(this, this);
        k(null, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static jk3 getSharedValues() {
        if (p == null) {
            jk3 jk3Var = new jk3();
            new SparseIntArray();
            new HashMap();
            p = jk3Var;
        }
        return p;
    }

    public static nc0 i() {
        nc0 nc0Var = new nc0(-2, -2);
        nc0Var.a = -1;
        nc0Var.b = -1;
        nc0Var.c = -1.0f;
        nc0Var.d = true;
        nc0Var.e = -1;
        nc0Var.f = -1;
        nc0Var.g = -1;
        nc0Var.h = -1;
        nc0Var.i = -1;
        nc0Var.j = -1;
        nc0Var.k = -1;
        nc0Var.l = -1;
        nc0Var.m = -1;
        nc0Var.n = -1;
        nc0Var.o = -1;
        nc0Var.p = -1;
        nc0Var.q = 0;
        nc0Var.r = 0.0f;
        nc0Var.s = -1;
        nc0Var.t = -1;
        nc0Var.u = -1;
        nc0Var.v = -1;
        nc0Var.w = Integer.MIN_VALUE;
        nc0Var.x = Integer.MIN_VALUE;
        nc0Var.y = Integer.MIN_VALUE;
        nc0Var.z = Integer.MIN_VALUE;
        nc0Var.A = Integer.MIN_VALUE;
        nc0Var.B = Integer.MIN_VALUE;
        nc0Var.C = Integer.MIN_VALUE;
        nc0Var.D = 0;
        nc0Var.E = 0.5f;
        nc0Var.F = 0.5f;
        nc0Var.G = null;
        nc0Var.H = -1.0f;
        nc0Var.I = -1.0f;
        nc0Var.J = 0;
        nc0Var.K = 0;
        nc0Var.L = 0;
        nc0Var.M = 0;
        nc0Var.N = 0;
        nc0Var.O = 0;
        nc0Var.P = 0;
        nc0Var.Q = 0;
        nc0Var.R = 1.0f;
        nc0Var.S = 1.0f;
        nc0Var.T = -1;
        nc0Var.U = -1;
        nc0Var.V = -1;
        nc0Var.W = false;
        nc0Var.X = false;
        nc0Var.Y = null;
        nc0Var.Z = 0;
        nc0Var.a0 = true;
        nc0Var.b0 = true;
        nc0Var.c0 = false;
        nc0Var.d0 = false;
        nc0Var.e0 = false;
        nc0Var.f0 = -1;
        nc0Var.g0 = -1;
        nc0Var.h0 = -1;
        nc0Var.i0 = -1;
        nc0Var.j0 = Integer.MIN_VALUE;
        nc0Var.k0 = Integer.MIN_VALUE;
        nc0Var.l0 = 0.5f;
        nc0Var.p0 = new ad0();
        return nc0Var;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof nc0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((lc0) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.h = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return i();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        nc0 nc0Var = new nc0(context, attributeSet);
        nc0Var.a = -1;
        nc0Var.b = -1;
        nc0Var.c = -1.0f;
        nc0Var.d = true;
        nc0Var.e = -1;
        nc0Var.f = -1;
        nc0Var.g = -1;
        nc0Var.h = -1;
        nc0Var.i = -1;
        nc0Var.j = -1;
        nc0Var.k = -1;
        nc0Var.l = -1;
        nc0Var.m = -1;
        nc0Var.n = -1;
        nc0Var.o = -1;
        nc0Var.p = -1;
        nc0Var.q = 0;
        nc0Var.r = 0.0f;
        nc0Var.s = -1;
        nc0Var.t = -1;
        nc0Var.u = -1;
        nc0Var.v = -1;
        nc0Var.w = Integer.MIN_VALUE;
        nc0Var.x = Integer.MIN_VALUE;
        nc0Var.y = Integer.MIN_VALUE;
        nc0Var.z = Integer.MIN_VALUE;
        nc0Var.A = Integer.MIN_VALUE;
        nc0Var.B = Integer.MIN_VALUE;
        nc0Var.C = Integer.MIN_VALUE;
        nc0Var.D = 0;
        nc0Var.E = 0.5f;
        nc0Var.F = 0.5f;
        nc0Var.G = null;
        nc0Var.H = -1.0f;
        nc0Var.I = -1.0f;
        nc0Var.J = 0;
        nc0Var.K = 0;
        nc0Var.L = 0;
        nc0Var.M = 0;
        nc0Var.N = 0;
        nc0Var.O = 0;
        nc0Var.P = 0;
        nc0Var.Q = 0;
        nc0Var.R = 1.0f;
        nc0Var.S = 1.0f;
        nc0Var.T = -1;
        nc0Var.U = -1;
        nc0Var.V = -1;
        nc0Var.W = false;
        nc0Var.X = false;
        nc0Var.Y = null;
        nc0Var.Z = 0;
        nc0Var.a0 = true;
        nc0Var.b0 = true;
        nc0Var.c0 = false;
        nc0Var.d0 = false;
        nc0Var.e0 = false;
        nc0Var.f0 = -1;
        nc0Var.g0 = -1;
        nc0Var.h0 = -1;
        nc0Var.i0 = -1;
        nc0Var.j0 = Integer.MIN_VALUE;
        nc0Var.k0 = Integer.MIN_VALUE;
        nc0Var.l0 = 0.5f;
        nc0Var.p0 = new ad0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m03.b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = mc0.a.get(index);
            switch (i2) {
                case 1:
                    nc0Var.V = typedArrayObtainStyledAttributes.getInt(index, nc0Var.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.p);
                    nc0Var.p = resourceId;
                    if (resourceId == -1) {
                        nc0Var.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    nc0Var.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.q);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, nc0Var.r) % 360.0f;
                    nc0Var.r = f;
                    if (f < 0.0f) {
                        nc0Var.r = (360.0f - f) % 360.0f;
                    }
                    break;
                case 5:
                    nc0Var.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, nc0Var.a);
                    break;
                case 6:
                    nc0Var.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, nc0Var.b);
                    break;
                case 7:
                    nc0Var.c = typedArrayObtainStyledAttributes.getFloat(index, nc0Var.c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.e);
                    nc0Var.e = resourceId2;
                    if (resourceId2 == -1) {
                        nc0Var.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.f);
                    nc0Var.f = resourceId3;
                    if (resourceId3 == -1) {
                        nc0Var.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.g);
                    nc0Var.g = resourceId4;
                    if (resourceId4 == -1) {
                        nc0Var.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.h);
                    nc0Var.h = resourceId5;
                    if (resourceId5 == -1) {
                        nc0Var.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.i);
                    nc0Var.i = resourceId6;
                    if (resourceId6 == -1) {
                        nc0Var.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.j);
                    nc0Var.j = resourceId7;
                    if (resourceId7 == -1) {
                        nc0Var.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.k);
                    nc0Var.k = resourceId8;
                    if (resourceId8 == -1) {
                        nc0Var.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.l);
                    nc0Var.l = resourceId9;
                    if (resourceId9 == -1) {
                        nc0Var.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.m);
                    nc0Var.m = resourceId10;
                    if (resourceId10 == -1) {
                        nc0Var.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.s);
                    nc0Var.s = resourceId11;
                    if (resourceId11 == -1) {
                        nc0Var.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.t);
                    nc0Var.t = resourceId12;
                    if (resourceId12 == -1) {
                        nc0Var.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.u);
                    nc0Var.u = resourceId13;
                    if (resourceId13 == -1) {
                        nc0Var.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.v);
                    nc0Var.v = resourceId14;
                    if (resourceId14 == -1) {
                        nc0Var.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    nc0Var.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.w);
                    break;
                case 22:
                    nc0Var.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.x);
                    break;
                case 23:
                    nc0Var.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.y);
                    break;
                case 24:
                    nc0Var.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.z);
                    break;
                case 25:
                    nc0Var.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.A);
                    break;
                case 26:
                    nc0Var.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.B);
                    break;
                case 27:
                    nc0Var.W = typedArrayObtainStyledAttributes.getBoolean(index, nc0Var.W);
                    break;
                case 28:
                    nc0Var.X = typedArrayObtainStyledAttributes.getBoolean(index, nc0Var.X);
                    break;
                case 29:
                    nc0Var.E = typedArrayObtainStyledAttributes.getFloat(index, nc0Var.E);
                    break;
                case 30:
                    nc0Var.F = typedArrayObtainStyledAttributes.getFloat(index, nc0Var.F);
                    break;
                case 31:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    nc0Var.L = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    nc0Var.M = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        nc0Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, nc0Var.N) == -2) {
                            nc0Var.N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        nc0Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, nc0Var.P) == -2) {
                            nc0Var.P = -2;
                        }
                    }
                    break;
                case 35:
                    nc0Var.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, nc0Var.R));
                    nc0Var.L = 2;
                    break;
                case 36:
                    try {
                        nc0Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, nc0Var.O) == -2) {
                            nc0Var.O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        nc0Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, nc0Var.Q) == -2) {
                            nc0Var.Q = -2;
                        }
                    }
                    break;
                case 38:
                    nc0Var.S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, nc0Var.S));
                    nc0Var.M = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            yc0.i(nc0Var, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            nc0Var.H = typedArrayObtainStyledAttributes.getFloat(index, nc0Var.H);
                            break;
                        case 46:
                            nc0Var.I = typedArrayObtainStyledAttributes.getFloat(index, nc0Var.I);
                            break;
                        case 47:
                            nc0Var.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            nc0Var.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            nc0Var.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, nc0Var.T);
                            break;
                        case 50:
                            nc0Var.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, nc0Var.U);
                            break;
                        case 51:
                            nc0Var.Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.n);
                            nc0Var.n = resourceId15;
                            if (resourceId15 == -1) {
                                nc0Var.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, nc0Var.o);
                            nc0Var.o = resourceId16;
                            if (resourceId16 == -1) {
                                nc0Var.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            nc0Var.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.D);
                            break;
                        case 55:
                            nc0Var.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, nc0Var.C);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    yc0.h(nc0Var, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    yc0.h(nc0Var, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    nc0Var.Z = typedArrayObtainStyledAttributes.getInt(index, nc0Var.Z);
                                    break;
                                case 67:
                                    nc0Var.d = typedArrayObtainStyledAttributes.getBoolean(index, nc0Var.d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        nc0Var.a();
        return nc0Var;
    }

    public int getMaxHeight() {
        return this.g;
    }

    public int getMaxWidth() {
        return this.f;
    }

    public int getMinHeight() {
        return this.e;
    }

    public int getMinWidth() {
        return this.d;
    }

    public int getOptimizationLevel() {
        return this.c.C0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        bd0 bd0Var = this.c;
        if (bd0Var.j == null) {
            int id2 = getId();
            if (id2 != -1) {
                bd0Var.j = getContext().getResources().getResourceEntryName(id2);
            } else {
                bd0Var.j = "parent";
            }
        }
        if (bd0Var.g0 == null) {
            bd0Var.g0 = bd0Var.j;
            Log.v("ConstraintLayout", " setDebugName " + bd0Var.g0);
        }
        ArrayList arrayList = bd0Var.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ad0 ad0Var = (ad0) obj;
            View view = ad0Var.e0;
            if (view != null) {
                if (ad0Var.j == null && (id = view.getId()) != -1) {
                    ad0Var.j = getContext().getResources().getResourceEntryName(id);
                }
                if (ad0Var.g0 == null) {
                    ad0Var.g0 = ad0Var.j;
                    Log.v("ConstraintLayout", " setDebugName " + ad0Var.g0);
                }
            }
        }
        bd0Var.l(sb);
        return sb.toString();
    }

    public final ad0 j(View view) {
        if (view == this) {
            return this.c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof nc0) {
            return ((nc0) view.getLayoutParams()).p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof nc0) {
            return ((nc0) view.getLayoutParams()).p0;
        }
        return null;
    }

    public final void k(AttributeSet attributeSet, int i, int i2) {
        bd0 bd0Var = this.c;
        bd0Var.e0 = this;
        oc0 oc0Var = this.o;
        bd0Var.t0 = oc0Var;
        bd0Var.r0.g = oc0Var;
        this.a.put(getId(), this);
        this.j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m03.b, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 16) {
                    this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.d);
                } else if (index == 17) {
                    this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.e);
                } else if (index == 14) {
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                } else if (index == 15) {
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                } else if (index == 113) {
                    this.i = typedArrayObtainStyledAttributes.getInt(index, this.i);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            l(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.k = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        yc0 yc0Var = new yc0();
                        this.j = yc0Var;
                        yc0Var.f(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.j = null;
                    }
                    this.l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        bd0Var.C0 = this.i;
        zw1.q = bd0Var.S(512);
    }

    public final void l(int i) {
        String str;
        Context context = getContext();
        ly2 ly2Var = new ly2(28, false);
        ly2Var.b = new SparseArray();
        ly2Var.c = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            yt ytVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                ly2Var.u(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                yt ytVar2 = new yt(context, xml);
                                ((SparseArray) ly2Var.b).put(ytVar2.a, ytVar2);
                                ytVar = ytVar2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                pc0 pc0Var = new pc0(context, xml);
                                if (ytVar != null) {
                                    ((ArrayList) ytVar.c).add(pc0Var);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e2);
        }
        this.k = ly2Var;
    }

    public final void m(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        oc0 oc0Var = this.o;
        int i5 = oc0Var.e;
        int iResolveSizeAndState = View.resolveSizeAndState(i3 + oc0Var.d, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i4 + i5, i2, 0) & 16777215;
        int iMin = Math.min(this.f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.g, iResolveSizeAndState2);
        if (z) {
            iMin |= 16777216;
        }
        if (z2) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    public final void n(ad0 ad0Var, nc0 nc0Var, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.a.get(i);
        ad0 ad0Var2 = (ad0) sparseArray.get(i);
        if (ad0Var2 == null || view == null || !(view.getLayoutParams() instanceof nc0)) {
            return;
        }
        nc0Var.c0 = true;
        if (i2 == 6) {
            nc0 nc0Var2 = (nc0) view.getLayoutParams();
            nc0Var2.c0 = true;
            nc0Var2.p0.E = true;
        }
        ad0Var.g(6).a(ad0Var2.g(i2), nc0Var.D, nc0Var.C);
        ad0Var.E = true;
        ad0Var.g(3).g();
        ad0Var.g(5).g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            nc0 nc0Var = (nc0) childAt.getLayoutParams();
            ad0 ad0Var = nc0Var.p0;
            if (childAt.getVisibility() != 8 || nc0Var.d0 || nc0Var.e0 || zIsInEditMode) {
                int iP = ad0Var.p();
                int iQ = ad0Var.q();
                childAt.layout(iP, iQ, ad0Var.o() + iP, ad0Var.i() + iQ);
            }
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((lc0) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x07e9 A[PHI: r1 r5
      0x07e9: PHI (r1v12 boolean) = (r1v11 boolean), (r1v70 boolean) binds: [B:397:0x0783, B:727:0x07e9] A[DONT_GENERATE, DONT_INLINE]
      0x07e9: PHI (r5v3 int[]) = (r5v2 int[]), (r5v37 int[]) binds: [B:397:0x0783, B:727:0x07e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x07f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x07f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:437:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0a72  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0a7e  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0aa2  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0b1e  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0b56  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0b5b  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x0b22 A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r37, int r38) {
        /*
            Method dump skipped, instruction units count: 3240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        ad0 ad0VarJ = j(view);
        if ((view instanceof Guideline) && !(ad0VarJ instanceof hd1)) {
            nc0 nc0Var = (nc0) view.getLayoutParams();
            hd1 hd1Var = new hd1();
            nc0Var.p0 = hd1Var;
            nc0Var.d0 = true;
            hd1Var.O(nc0Var.V);
        }
        if (view instanceof lc0) {
            lc0 lc0Var = (lc0) view;
            lc0Var.e();
            ((nc0) view.getLayoutParams()).e0 = true;
            ArrayList arrayList = this.b;
            if (!arrayList.contains(lc0Var)) {
                arrayList.add(lc0Var);
            }
        }
        this.a.put(view.getId(), view);
        this.h = true;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.a.remove(view.getId());
        ad0 ad0VarJ = j(view);
        this.c.p0.remove(ad0VarJ);
        ad0VarJ.A();
        this.b.remove(view);
        this.h = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.h = true;
        super.requestLayout();
    }

    public void setConstraintSet(yc0 yc0Var) {
        this.j = yc0Var;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.a;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f) {
            return;
        }
        this.f = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.e) {
            return;
        }
        this.e = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.d) {
            return;
        }
        this.d = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(ed0 ed0Var) {
        ly2 ly2Var = this.k;
        if (ly2Var != null) {
            ly2Var.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.i = i;
        bd0 bd0Var = this.c;
        bd0Var.C0 = i;
        zw1.q = bd0Var.S(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new bd0();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.g = Integer.MAX_VALUE;
        this.h = true;
        this.i = 257;
        this.j = null;
        this.k = null;
        this.l = -1;
        this.m = new HashMap();
        this.n = new SparseArray();
        this.o = new oc0(this, this);
        k(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new bd0();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.g = Integer.MAX_VALUE;
        this.h = true;
        this.i = 257;
        this.j = null;
        this.k = null;
        this.l = -1;
        this.m = new HashMap();
        this.n = new SparseArray();
        this.o = new oc0(this, this);
        k(attributeSet, i, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new bd0();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.g = Integer.MAX_VALUE;
        this.h = true;
        this.i = 257;
        this.j = null;
        this.k = null;
        this.l = -1;
        this.m = new HashMap();
        this.n = new SparseArray();
        this.o = new oc0(this, this);
        k(attributeSet, i, i2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        nc0 nc0Var = new nc0(layoutParams);
        nc0Var.a = -1;
        nc0Var.b = -1;
        nc0Var.c = -1.0f;
        nc0Var.d = true;
        nc0Var.e = -1;
        nc0Var.f = -1;
        nc0Var.g = -1;
        nc0Var.h = -1;
        nc0Var.i = -1;
        nc0Var.j = -1;
        nc0Var.k = -1;
        nc0Var.l = -1;
        nc0Var.m = -1;
        nc0Var.n = -1;
        nc0Var.o = -1;
        nc0Var.p = -1;
        nc0Var.q = 0;
        nc0Var.r = 0.0f;
        nc0Var.s = -1;
        nc0Var.t = -1;
        nc0Var.u = -1;
        nc0Var.v = -1;
        nc0Var.w = Integer.MIN_VALUE;
        nc0Var.x = Integer.MIN_VALUE;
        nc0Var.y = Integer.MIN_VALUE;
        nc0Var.z = Integer.MIN_VALUE;
        nc0Var.A = Integer.MIN_VALUE;
        nc0Var.B = Integer.MIN_VALUE;
        nc0Var.C = Integer.MIN_VALUE;
        nc0Var.D = 0;
        nc0Var.E = 0.5f;
        nc0Var.F = 0.5f;
        nc0Var.G = null;
        nc0Var.H = -1.0f;
        nc0Var.I = -1.0f;
        nc0Var.J = 0;
        nc0Var.K = 0;
        nc0Var.L = 0;
        nc0Var.M = 0;
        nc0Var.N = 0;
        nc0Var.O = 0;
        nc0Var.P = 0;
        nc0Var.Q = 0;
        nc0Var.R = 1.0f;
        nc0Var.S = 1.0f;
        nc0Var.T = -1;
        nc0Var.U = -1;
        nc0Var.V = -1;
        nc0Var.W = false;
        nc0Var.X = false;
        nc0Var.Y = null;
        nc0Var.Z = 0;
        nc0Var.a0 = true;
        nc0Var.b0 = true;
        nc0Var.c0 = false;
        nc0Var.d0 = false;
        nc0Var.e0 = false;
        nc0Var.f0 = -1;
        nc0Var.g0 = -1;
        nc0Var.h0 = -1;
        nc0Var.i0 = -1;
        nc0Var.j0 = Integer.MIN_VALUE;
        nc0Var.k0 = Integer.MIN_VALUE;
        nc0Var.l0 = 0.5f;
        nc0Var.p0 = new ad0();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) nc0Var).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) nc0Var).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) nc0Var).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) nc0Var).bottomMargin = marginLayoutParams.bottomMargin;
            nc0Var.setMarginStart(marginLayoutParams.getMarginStart());
            nc0Var.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof nc0)) {
            return nc0Var;
        }
        nc0 nc0Var2 = (nc0) layoutParams;
        nc0Var.a = nc0Var2.a;
        nc0Var.b = nc0Var2.b;
        nc0Var.c = nc0Var2.c;
        nc0Var.d = nc0Var2.d;
        nc0Var.e = nc0Var2.e;
        nc0Var.f = nc0Var2.f;
        nc0Var.g = nc0Var2.g;
        nc0Var.h = nc0Var2.h;
        nc0Var.i = nc0Var2.i;
        nc0Var.j = nc0Var2.j;
        nc0Var.k = nc0Var2.k;
        nc0Var.l = nc0Var2.l;
        nc0Var.m = nc0Var2.m;
        nc0Var.n = nc0Var2.n;
        nc0Var.o = nc0Var2.o;
        nc0Var.p = nc0Var2.p;
        nc0Var.q = nc0Var2.q;
        nc0Var.r = nc0Var2.r;
        nc0Var.s = nc0Var2.s;
        nc0Var.t = nc0Var2.t;
        nc0Var.u = nc0Var2.u;
        nc0Var.v = nc0Var2.v;
        nc0Var.w = nc0Var2.w;
        nc0Var.x = nc0Var2.x;
        nc0Var.y = nc0Var2.y;
        nc0Var.z = nc0Var2.z;
        nc0Var.A = nc0Var2.A;
        nc0Var.B = nc0Var2.B;
        nc0Var.C = nc0Var2.C;
        nc0Var.D = nc0Var2.D;
        nc0Var.E = nc0Var2.E;
        nc0Var.F = nc0Var2.F;
        nc0Var.G = nc0Var2.G;
        nc0Var.H = nc0Var2.H;
        nc0Var.I = nc0Var2.I;
        nc0Var.J = nc0Var2.J;
        nc0Var.K = nc0Var2.K;
        nc0Var.W = nc0Var2.W;
        nc0Var.X = nc0Var2.X;
        nc0Var.L = nc0Var2.L;
        nc0Var.M = nc0Var2.M;
        nc0Var.N = nc0Var2.N;
        nc0Var.P = nc0Var2.P;
        nc0Var.O = nc0Var2.O;
        nc0Var.Q = nc0Var2.Q;
        nc0Var.R = nc0Var2.R;
        nc0Var.S = nc0Var2.S;
        nc0Var.T = nc0Var2.T;
        nc0Var.U = nc0Var2.U;
        nc0Var.V = nc0Var2.V;
        nc0Var.a0 = nc0Var2.a0;
        nc0Var.b0 = nc0Var2.b0;
        nc0Var.c0 = nc0Var2.c0;
        nc0Var.d0 = nc0Var2.d0;
        nc0Var.f0 = nc0Var2.f0;
        nc0Var.g0 = nc0Var2.g0;
        nc0Var.h0 = nc0Var2.h0;
        nc0Var.i0 = nc0Var2.i0;
        nc0Var.j0 = nc0Var2.j0;
        nc0Var.k0 = nc0Var2.k0;
        nc0Var.l0 = nc0Var2.l0;
        nc0Var.Y = nc0Var2.Y;
        nc0Var.Z = nc0Var2.Z;
        nc0Var.p0 = nc0Var2.p0;
        return nc0Var;
    }
}
