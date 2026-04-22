package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import com.tombayley.volumepanel.R;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cr3 implements ni3 {
    public final int a;
    public final oi3 b;
    public final int[][] c;
    public final oi3[] d;
    public final br3 e;
    public final br3 f;
    public final br3 g;
    public final br3 h;

    public cr3(hh1 hh1Var) {
        this.a = hh1Var.b;
        this.b = (oi3) hh1Var.c;
        this.c = (int[][]) hh1Var.d;
        this.d = (oi3[]) hh1Var.e;
        this.e = (br3) hh1Var.f;
        this.f = (br3) hh1Var.g;
        this.g = (br3) hh1Var.h;
        this.h = (br3) hh1Var.i;
    }

    public static void f(hh1 hh1Var, Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = zz2.w;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                oi3 oi3VarA = oi3.f(context, typedArrayObtainAttributes.getResourceId(0, 0), typedArrayObtainAttributes.getResourceId(1, 0), new x(0.0f)).a();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != R.attr.shapeAppearance && attributeNameResource != R.attr.shapeAppearanceOverlay) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i] = attributeNameResource;
                        i = i3;
                    }
                }
                hh1Var.a(StateSet.trimStateSet(iArr2, i), oi3VarA);
            }
        }
    }

    public static cr3 g(Context context, TypedArray typedArray, int i) {
        XmlResourceParser xml;
        int next;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0 || !Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return null;
        }
        hh1 hh1Var = new hh1(1);
        hh1Var.d();
        try {
            xml = context.getResources().getXml(resourceId);
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            hh1Var.d();
        }
        try {
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (xml.getName().equals("selector")) {
                f(hh1Var, context, xml, attributeSetAsAttributeSet, context.getTheme());
            }
            xml.close();
            if (hh1Var.b == 0) {
                return null;
            }
            return new cr3(hh1Var);
        } catch (Throwable th) {
            if (xml != null) {
                try {
                    xml.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.ni3
    public final oi3 a(float f) {
        return h().a(f);
    }

    @Override // defpackage.ni3
    public final oi3 b(int[] iArr) {
        int i;
        int i2;
        int[][] iArr2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = -1;
            i2 = this.a;
            iArr2 = this.c;
            if (i4 >= i2) {
                i4 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i4], iArr)) {
                break;
            }
            i4++;
        }
        if (i4 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                if (StateSet.stateSetMatches(iArr2[i3], iArr3)) {
                    i = i3;
                    break;
                }
                i3++;
            }
            i4 = i;
        }
        oi3[] oi3VarArr = this.d;
        br3 br3Var = this.h;
        br3 br3Var2 = this.g;
        br3 br3Var3 = this.f;
        br3 br3Var4 = this.e;
        if (br3Var4 == null && br3Var3 == null && br3Var2 == null && br3Var == null) {
            return oi3VarArr[i4];
        }
        j5 j5VarJ = oi3VarArr[i4].j();
        if (br3Var4 != null) {
            j5VarJ.e = br3Var4.c(iArr);
        }
        if (br3Var3 != null) {
            j5VarJ.f = br3Var3.c(iArr);
        }
        if (br3Var2 != null) {
            j5VarJ.h = br3Var2.c(iArr);
        }
        if (br3Var != null) {
            j5VarJ.g = br3Var.c(iArr);
        }
        return j5VarJ.a();
    }

    @Override // defpackage.ni3
    public final oi3[] c() {
        return this.d;
    }

    @Override // defpackage.ni3
    public final oi3 d() {
        return h();
    }

    @Override // defpackage.ni3
    public final boolean e() {
        br3 br3Var;
        br3 br3Var2;
        br3 br3Var3;
        br3 br3Var4;
        return this.a > 1 || ((br3Var = this.e) != null && br3Var.a > 1) || (((br3Var2 = this.f) != null && br3Var2.a > 1) || (((br3Var3 = this.g) != null && br3Var3.a > 1) || ((br3Var4 = this.h) != null && br3Var4.a > 1)));
    }

    public final oi3 h() {
        oi3 oi3Var = this.b;
        br3 br3Var = this.h;
        br3 br3Var2 = this.g;
        br3 br3Var3 = this.f;
        br3 br3Var4 = this.e;
        if (br3Var4 == null && br3Var3 == null && br3Var2 == null && br3Var == null) {
            return oi3Var;
        }
        j5 j5VarJ = oi3Var.j();
        if (br3Var4 != null) {
            j5VarJ.e = br3Var4.b;
        }
        if (br3Var3 != null) {
            j5VarJ.f = br3Var3.b;
        }
        if (br3Var2 != null) {
            j5VarJ.h = br3Var2.b;
        }
        if (br3Var != null) {
            j5VarJ.g = br3Var.b;
        }
        return j5VarJ.a();
    }
}
