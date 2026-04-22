package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.tombayley.volumepanel.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iq {
    public final hq a;
    public final hq b = new hq();
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;

    public iq(Context context) {
        AttributeSet attributeSetAsAttributeSet;
        int styleAttribute;
        int next;
        hq hqVar = new hq();
        int i = hqVar.a;
        if (i != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSetAsAttributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayW = jw.w(context, attributeSetAsAttributeSet, zz2.c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.c = typedArrayW.getDimensionPixelSize(5, -1);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayW.getDimensionPixelSize(15, -1);
        this.e = typedArrayW.getDimension(13, resources.getDimension(R.dimen.m3_badge_size));
        this.g = typedArrayW.getDimension(18, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f = typedArrayW.getDimension(4, resources.getDimension(R.dimen.m3_badge_size));
        this.h = typedArrayW.getDimension(14, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.k = typedArrayW.getInt(25, 1);
        this.l = typedArrayW.getInt(2, 0);
        hq hqVar2 = this.b;
        int i2 = hqVar.i;
        hqVar2.i = i2 == -2 ? 255 : i2;
        int i3 = hqVar.k;
        if (i3 != -2) {
            hqVar2.k = i3;
        } else {
            boolean zHasValue = typedArrayW.hasValue(24);
            hq hqVar3 = this.b;
            if (zHasValue) {
                hqVar3.k = typedArrayW.getInt(24, 0);
            } else {
                hqVar3.k = -1;
            }
        }
        String str = hqVar.j;
        if (str != null) {
            this.b.j = str;
        } else if (typedArrayW.hasValue(8)) {
            this.b.j = typedArrayW.getString(8);
        }
        hq hqVar4 = this.b;
        hqVar4.o = hqVar.o;
        CharSequence charSequence = hqVar.p;
        hqVar4.p = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        hq hqVar5 = this.b;
        int i4 = hqVar.q;
        hqVar5.q = i4 == 0 ? R.plurals.mtrl_badge_content_description : i4;
        int i5 = hqVar.r;
        hqVar5.r = i5 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i5;
        Boolean bool = hqVar.t;
        hqVar5.t = Boolean.valueOf(bool == null || bool.booleanValue());
        hq hqVar6 = this.b;
        int i6 = hqVar.l;
        hqVar6.l = i6 == -2 ? typedArrayW.getInt(22, -2) : i6;
        hq hqVar7 = this.b;
        int i7 = hqVar.m;
        hqVar7.m = i7 == -2 ? typedArrayW.getInt(23, -2) : i7;
        hq hqVar8 = this.b;
        Integer num = hqVar.e;
        hqVar8.e = Integer.valueOf(num == null ? typedArrayW.getResourceId(6, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        hq hqVar9 = this.b;
        Integer num2 = hqVar.f;
        hqVar9.f = Integer.valueOf(num2 == null ? typedArrayW.getResourceId(7, 0) : num2.intValue());
        hq hqVar10 = this.b;
        Integer num3 = hqVar.g;
        hqVar10.g = Integer.valueOf(num3 == null ? typedArrayW.getResourceId(16, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        hq hqVar11 = this.b;
        Integer num4 = hqVar.h;
        hqVar11.h = Integer.valueOf(num4 == null ? typedArrayW.getResourceId(17, 0) : num4.intValue());
        hq hqVar12 = this.b;
        Integer num5 = hqVar.b;
        hqVar12.b = Integer.valueOf(num5 == null ? mk5.H(context, typedArrayW, 1).getDefaultColor() : num5.intValue());
        hq hqVar13 = this.b;
        Integer num6 = hqVar.d;
        hqVar13.d = Integer.valueOf(num6 == null ? typedArrayW.getResourceId(9, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = hqVar.c;
        if (num7 != null) {
            this.b.c = num7;
        } else {
            boolean zHasValue2 = typedArrayW.hasValue(10);
            hq hqVar14 = this.b;
            if (zHasValue2) {
                hqVar14.c = Integer.valueOf(mk5.H(context, typedArrayW, 10).getDefaultColor());
            } else {
                this.b.c = Integer.valueOf(new sx3(context, hqVar14.d.intValue()).k.getDefaultColor());
            }
        }
        hq hqVar15 = this.b;
        Integer num8 = hqVar.s;
        hqVar15.s = Integer.valueOf(num8 == null ? typedArrayW.getInt(3, 8388661) : num8.intValue());
        hq hqVar16 = this.b;
        Integer num9 = hqVar.u;
        hqVar16.u = Integer.valueOf(num9 == null ? typedArrayW.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        hq hqVar17 = this.b;
        Integer num10 = hqVar.v;
        hqVar17.v = Integer.valueOf(num10 == null ? typedArrayW.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        hq hqVar18 = this.b;
        Integer num11 = hqVar.w;
        hqVar18.w = Integer.valueOf(num11 == null ? typedArrayW.getDimensionPixelOffset(19, 0) : num11.intValue());
        hq hqVar19 = this.b;
        Integer num12 = hqVar.x;
        hqVar19.x = Integer.valueOf(num12 == null ? typedArrayW.getDimensionPixelOffset(26, 0) : num12.intValue());
        hq hqVar20 = this.b;
        Integer num13 = hqVar.y;
        hqVar20.y = Integer.valueOf(num13 == null ? typedArrayW.getDimensionPixelOffset(20, hqVar20.w.intValue()) : num13.intValue());
        hq hqVar21 = this.b;
        Integer num14 = hqVar.z;
        hqVar21.z = Integer.valueOf(num14 == null ? typedArrayW.getDimensionPixelOffset(27, hqVar21.x.intValue()) : num14.intValue());
        hq hqVar22 = this.b;
        Integer num15 = hqVar.C;
        hqVar22.C = Integer.valueOf(num15 == null ? typedArrayW.getDimensionPixelOffset(21, 0) : num15.intValue());
        hq hqVar23 = this.b;
        Integer num16 = hqVar.A;
        hqVar23.A = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        hq hqVar24 = this.b;
        Integer num17 = hqVar.B;
        hqVar24.B = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        hq hqVar25 = this.b;
        Boolean bool2 = hqVar.D;
        hqVar25.D = Boolean.valueOf(bool2 == null ? typedArrayW.getBoolean(0, false) : bool2.booleanValue());
        typedArrayW.recycle();
        Locale locale = hqVar.n;
        hq hqVar26 = this.b;
        if (locale == null) {
            hqVar26.n = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            hqVar26.n = locale;
        }
        this.a = hqVar;
    }
}
