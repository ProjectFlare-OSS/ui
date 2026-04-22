package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yt implements il {
    public int a;
    public int b;
    public Object c;

    public yt(Context context, XmlResourceParser xmlResourceParser) {
        this.c = new ArrayList();
        this.b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m03.h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.a = typedArrayObtainStyledAttributes.getResourceId(index, this.a);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                this.b = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new yc0().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // defpackage.il
    public void a(int i, Object obj) {
        ((il) this.c).a(i + (this.b == 0 ? this.a : 0), obj);
    }

    @Override // defpackage.il
    public void b(Object obj) {
        this.b++;
        ((il) this.c).b(obj);
    }

    @Override // defpackage.il
    public void c() {
        ((il) this.c).c();
    }

    @Override // defpackage.il
    public void d(int i, int i2, int i3) {
        int i4 = this.b == 0 ? this.a : 0;
        ((il) this.c).d(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.il
    public void e(Object obj, e91 e91Var) {
        ((il) this.c).e(obj, e91Var);
    }

    @Override // defpackage.il
    public void f(int i, int i2) {
        ((il) this.c).f(i + (this.b == 0 ? this.a : 0), i2);
    }

    public zt g() {
        zt ztVar = new zt();
        ztVar.a = this.a;
        ztVar.b = this.b;
        ztVar.c = (String) this.c;
        return ztVar;
    }

    @Override // defpackage.il
    public void h() {
        if (this.b <= 0) {
            s90.a("OffsetApplier up called with no corresponding down");
        }
        this.b--;
        ((il) this.c).h();
    }

    @Override // defpackage.il
    public void k(int i, Object obj) {
        ((il) this.c).k(i + (this.b == 0 ? this.a : 0), obj);
    }

    @Override // defpackage.il
    public Object m() {
        return ((il) this.c).m();
    }

    public yt() {
        this.c = new yt[256];
        this.a = 0;
        this.b = 0;
    }
}
