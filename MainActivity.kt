package com.nabdh.trading

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nabdh.trading.ui.theme.AppOnPrimary
import com.nabdh.trading.ui.theme.AppPrimary
import com.nabdh.trading.ui.theme.AppSecondary
import com.nabdh.trading.ui.theme.AppTheme
import kotlinx.coroutines.launch

/**
 * نبض التداول — v4.0 Hyper — ذكاء جماعي تكيّفي وتحقق سباعي وإدارة مخاطر مؤسسية لصفقات الدقيقة
 *
 * نبض التداول v4.0 Hyper: قفزة خارقة بمحرك ذكاء جماعي تكيّفي من 12 نموذجًا ومتعلم فوقي، وتحليل ميكروي للتيك ودفتر الأوامر والسيولة، وتنبؤ بالتقلب والانزلاق، ومشاعر أخبار لحظية، ومطابقة أسعار من 7 مصادر، ومعايرة ثقة حية وكشف انحراف وShadow. يختار الاستراتيجية حسب نظام السوق والأصل والجلسة، ولا ينفذ إلا بعد 16 فحصًا للسعر والسبريد والانزلاق والتزامن والأخبار والمخاطر، مع هدف ربح وحد خسارة يختارهما المستخدم وBacktesting وMonte Carlo وسجل تدقيق بسلسلة بصمات. APK موقّع وAAB مع SHA-256 وQR. التداول عالي المخاطر ولا يضمن الربح.
 *
 * وُلّد هذا المشروع من فكرة مكتوبة، وبنيته بيانات الشاشات في appScreens:
 * عدّل النصوص والعناصر هناك أو استبدل كل شاشة بمكوّنات مخصصة عند التوسع.
 */

private data class ItemSpec(val title: String, val subtitle: String)

private data class ElementSpec(
    val type: String,
    val title: String,
    val items: List<ItemSpec>,
)

private data class ScreenSpec(
    val id: String,
    val title: String,
    val icon: String,
    val elements: List<ElementSpec>,
)

private const val APP_NAME = "نبض التداول"
private const val APP_TAGLINE = "v4.0 Hyper — ذكاء جماعي تكيّفي وتحقق سباعي وإدارة مخاطر مؤسسية لصفقات الدقيقة"
private const val IS_RTL = true

private val appScreens: List<ScreenSpec> = listOf(
    ScreenSpec(
        id = "home",
        title = "الرئيسية",
        icon = "home",
        elements = listOf(
            ElementSpec(
                type = "hero",
                title = "Hyper v4.0 — إشارة الدقيقة بذكاء جماعي تكيّفي مُتحقق",
                items = listOf(
                ItemSpec("APK v4.0 Hyper جاهز للتحميل والتثبيت", "نسخة موقّعة للتحميل المباشر • QR وبصمة SHA-256 • AAB لمتجر Play"),
                ItemSpec("EUR/USD • شراء • ثقة معايرة 88%", "الدخول 1.0842 • الانتهاء 00:47 • العائد 82% • إجماع 10 من 12 نموذجًا"),
                ItemSpec("قرار قابل للتفسير بالكامل ✓", "ترند وزخم وتدفق أوامر وسيولة مؤكدة • لا أخبار مؤثرة خلال 15 دقيقة"),
                ItemSpec("جودة تنفيذ مؤسسية", "انحراف 0.1 نقطة • 7 مصادر متفقة • زمن استجابة 48 مللي ثانية"),
                ),
            ),
            ElementSpec(
                type = "stats",
                title = "هدف اليوم وصحة المحرك لحظيًا",
                items = listOf(
                ItemSpec("هدف الربح اليومي: 42.50\$ من 50\$", "أُنجز 85% • يتبقى 7.50\$ • إيقاف وقفل ربح فور بلوغ الهدف"),
                ItemSpec("حد خسارتك: 3% من الرصيد", "يعادل 30\$ اليوم • الخسارة الحالية 0\$ • إيقاف فوري عند الحد"),
                ItemSpec("منفذة / مرفوضة وقائيًا", "18 منفذة • 21 مرفوضة لضعف الإجماع أو خلل السعر أو الأخبار"),
                ItemSpec("نجاح تجريبي ومعايرة الثقة", "74.8% تجريبيًا • خطأ معايرة 2.1% • ليست وعدًا بنتائج مستقبلية"),
                ItemSpec("صحة النماذج والانحراف", "12 نموذجًا سليمًا • لا انحراف سوقي • Shadow يراقب بلا تنفيذ"),
                ),
            ),
            ElementSpec(
                type = "chips",
                title = "الأصول مرتبة بجودة الفرصة والتنفيذ",
                items = listOf(
                ItemSpec("EUR/USD", "عائد 82% • انحراف 0.1 • إجماع 10/12 • سيولة وتقلب مثاليان"),
                ItemSpec("GBP/USD", "عائد 80% • انحراف 0.2 • سيولة وتدفق أوامر مرتفعان"),
                ItemSpec("الذهب", "عائد 78% • انحراف 0.3 • حذر: تقلب مرتفع وحجم مخفّض"),
                ItemSpec("BTC/USD", "عائد 75% • انحراف 0.4 • يعمل على مدار الساعة"),
                ),
            ),
            ElementSpec(
                type = "list",
                title = "أقوى الإشارات الآن مع سبب كل قرار",
                items = listOf(
                ItemSpec("GBP/JPY • بيع • ثقة 86%", "رفض مقاومة مرتين + تدفق بيعي • توافق 7 مصادر • بعد 12 ثانية"),
                ItemSpec("الذهب • شراء • ثقة 83%", "اختراق موثّق بحجم وسيولة • تحذير تقلب وخفض حجم الصفقة"),
                ItemSpec("USD/CHF • انتظار ذكي", "إجماع 7/12 فقط دون عتبة 9/12 • لن تُنفذ تلقائيًا"),
                ),
            ),
            ElementSpec(
                type = "button",
                title = "بدء التداول التلقائي الآمن",
                items = listOf(
                ItemSpec("بدء هدف اليوم بـHyper", "تجريبي افتراضيًا • إشارات مجمعة فقط حتى هدف 50\$ أو خسارة 3%"),
                ),
            ),
        ),
    ),
    ScreenSpec(
        id = "auto",
        title = "التداول التلقائي",
        icon = "timer",
        elements = listOf(
            ElementSpec(
                type = "stats",
                title = "الذكاء الجماعي التكيّفي وهدف اليوم",
                items = listOf(
                ItemSpec("نظام السوق الحالي", "ترند صاعد هادئ بثقة 93% • استراتيجية مكيّفة للأصل والجلسة"),
                ItemSpec("إجماع 12 نموذجًا ومتعلم فوقي", "ترند وزخم وشموع وتدفق وسيولة وتقلب وأخبار وارتباط وميكرو تيك"),
                ItemSpec("مشاعر الأخبار والتقلب المتوقع", "مشاعر محايدة • تقلب متوقع 0.03% آمن • لا خبر عالي التأثير قريبًا"),
                ItemSpec("جودة البيانات من 7 مصادر", "7 مصادر متفقة • انحراف 0.1 نقطة • تأخير 48 مللي ثانية"),
                ItemSpec("تقدم هدف الربح اليومي", "+42.50\$ من 50\$ • قرب الهدف: ثقة ≥88% وحجم مخفّض"),
                ),
            ),
            ElementSpec(
                type = "list",
                title = "بوابة التنفيذ: 16 فحصًا قبل كل صفقة",
                items = listOf(
                ItemSpec("إجماع النماذج ومعايرة الثقة", "تنفيذ فقط عند إجماع 9/12 على الأقل وثقة معايرة فوق العتبة"),
                ItemSpec("مطابقة الأسعار سباعية المصادر", "رفض فوري عند تجاوز انحراف المنصة عن المرجع 0.8 نقطة"),
                ItemSpec("تزامن الشمعة والانتهاء والساعة", "محاذاة الجهاز والمنصة والدخول في الشمعة الصحيحة فقط"),
                ItemSpec("السبريد والانزلاق المتوقع والعائد", "إلغاء عند اتساع السبريد أو توقع انزلاق أو هبوط العائد دون الحد"),
                ItemSpec("الأخبار والتقلب والارتباط والمخاطر", "حظر حول الأخبار ومنع تعرض مترابط وفحص الهدف وحد الخسارة وVaR"),
                ),
            ),
            ElementSpec(
                type = "form",
                title = "هدف الربح وإعدادات التنفيذ الذكية",
                items = listOf(
                ItemSpec("هدف الربح اليومي", "50\$ أو 5% من رصيد بداية اليوم • إيقاف وقفل ربح عند بلوغه"),
                ItemSpec("حد الخسارة الذي تختاره", "3% من رصيد بداية اليوم = 30\$ • عدّلها بنفسك • إيقاف فوري"),
                ItemSpec("حجم صفقة تكيّفي آمن", "5\$ أساسي بلا مارتينجال • كيلي جزئي مقيّد ويُخفّض مع التقلب والخسارة"),
                ItemSpec("عتبات ذكية لكل أصل وجلسة", "ثقة 83% أساسية ترتفع قرب الهدف أو عند ضعف أداء الأصل"),
                ItemSpec("أقصى صفقات وحدود التنفيذ", "2 إجمالًا و1 للمترابطة • انحراف ≤0.8 • تأخير ≤300ms • عائد ≥75%"),
                ItemSpec("وضع Shadow والتعلم الآمن", "نماذج جديدة تراقب وتُقيّم تجريبيًا قبل اعتمادها للتنفيذ"),
                ),
            ),
            ElementSpec(
                type = "grid",
                title = "استراتيجيات ومعمارية Hyper",
                items = listOf(
                ItemSpec("ذكاء جماعي متعدد الأطر", "12 نموذجًا على 1 و5 و15 دقيقة بتصويت مرجّح بالأداء الحديث"),
                ItemSpec("ميكرو التيك وتدفق الأوامر والسيولة", "اختلال دفتر الأوامر وسرعة التيك وامتصاص السيولة لحظيًا"),
                ItemSpec("تنبؤ بالتقلب والانزلاق والتنفيذ", "تقدير المخاطر قبل الدخول واختيار التوقيت والحجم الأنسب"),
                ItemSpec("أخبار ومشاعر لحظية", "تحليل عناوين وتقويم اقتصادي وحظر تلقائي حول الصدمات"),
                ItemSpec("كشف انحراف وإعادة معايرة", "رصد تغيّر السوق وخفض وزن النماذج المتراجعة تلقائيًا"),
                ItemSpec("Clean Architecture + MVVM", "وحدات مستقلة وHilt وRoom وCoroutines وFlow قابلة للاختبار"),
                ),
            ),
            ElementSpec(
                type = "button",
                title = "حفظ وتفعيل الروبوت",
                items = listOf(
                ItemSpec("حفظ الهدف وتفعيل Hyper", "يتوقف عند الهدف أو حد الخسارة أو 3 خسائر أو فشل أي فحص"),
                ),
            ),
        ),
    ),
    ScreenSpec(
        id = "platforms",
        title = "المنصات",
        icon = "explore",
        elements = listOf(
            ElementSpec(
                type = "search",
                title = "ابحث عن منصة تداول أو أصل مالي",
                items = listOf(
                ),
            ),
            ElementSpec(
                type = "list",
                title = "المنصات والتحقق من الربط الرسمي",
                items = listOf(
                ItemSpec("IQ Option", "متصل تجريبيًا • 9,842.50\$ • حقيقي فقط بطريقة رسمية مسموحة"),
                ItemSpec("Pocket Option", "غير مرتبط • مراجعة الشروط وAPI الرسمي قبل أي تفعيل"),
                ItemSpec("Quotex", "غير مرتبط • لا ربط دون وسيلة رسمية موثقة ومسموح بها"),
                ItemSpec("Olymp Trade", "قيد المراجعة القانونية • الحقيقي مقفل حتى اعتماد الربط"),
                ),
            ),
            ElementSpec(
                type = "grid",
                title = "مركز صحة الاتصال ومزامنة الأسعار",
                items = listOf(
                ItemSpec("زمن الاستجابة", "48 مللي ثانية • مستقر آخر 60 دقيقة • قناة احتياطية جاهزة"),
                ItemSpec("انحراف السعر", "0.1 نقطة عن المرجع • ضمن حد 0.8 • فحص كل تيك"),
                ItemSpec("انحراف الساعة", "0.03 ثانية • متزامنة مع المنصة وخادم الوقت"),
                ItemSpec("7 مصادر أسعار مستقلة", "المنصة و6 مراجع • آخر مزامنة قبل ثانيتين • تصويت بالأغلبية"),
                ),
            ),
            ElementSpec(
                type = "stats",
                title = "جودة التنفيذ والموثوقية",
                items = listOf(
                ItemSpec("متوسط الانزلاق", "0.1 نقطة • الأفضل على EUR/USD • تتبع لكل منصة وأصل"),
                ItemSpec("إشارات مرفوضة اليوم", "21 • أغلبها لضعف الإجماع أو انخفاض العائد أو قرب خبر"),
                ItemSpec("استقرار الجلسة والشفاء الذاتي", "99.97% اليوم • تبديل قناة تلقائي وتنبيه فوري عند الانقطاع"),
                ItemSpec("حالة الامتثال", "فحص شروط كل منصة وتوثيق الربط قبل التنفيذ الحقيقي"),
                ),
            ),
            ElementSpec(
                type = "button",
                title = "ربط منصة جديدة",
                items = listOf(
                ItemSpec("ربط منصة جديدة", "API أو تسجيل دخول رسمي فقط • لا تُحفظ كلمة المرور بالتطبيق"),
                ),
            ),
        ),
    ),
    ScreenSpec(
        id = "history",
        title = "السجل والتحليل",
        icon = "chart",
        elements = listOf(
            ElementSpec(
                type = "stats",
                title = "ملخص آخر 7 أيام بلا تجميل",
                items = listOf(
                ItemSpec("أيام بلوغ هدف الربح", "5 من 7 أيام • متوسط زمن الإنجاز ساعة و47 دقيقة"),
                ItemSpec("أيام إيقاف حد الخسارة", "يوم واحد عند حد 3% • توقف فوري دون مطاردة أو تعويض"),
                ItemSpec("إجمالي الصفقات", "132 منفذة • 64 إشارة مرفوضة وقائيًا قبل التنفيذ"),
                ItemSpec("النجاح والتعادل والمعايرة", "71.2% تجريبيًا • التعادل عند عائد 80% يحتاج 55.6%"),
                ItemSpec("صافي النتيجة وعامل الربح", "+256.40\$ تجريبيًا • عامل ربح 1.84 • أقصى تراجع -48.00\$"),
                ),
            ),
            ElementSpec(
                type = "chips",
                title = "تصفية ومراجعة القرارات",
                items = listOf(
                ItemSpec("اليوم", "18 صفقة"),
                ItemSpec("هذا الأسبوع", "132 صفقة"),
                ItemSpec("الناجحة / الخاسرة", "94 / 38"),
                ItemSpec("المرفوضة وقائيًا", "64 إشارة مع سبب الرفض"),
                ItemSpec("أيام الهدف / حد الخسارة", "5 أيام هدف • يوم حد خسارة"),
                ),
            ),
            ElementSpec(
                type = "list",
                title = "أحدث الصفقات مع تدقيق التنفيذ",
                items = listOf(
                ItemSpec("EUR/USD • شراء • +4.10\$", "14:32 • دخول 1.0836 وخروج 1.0842 • إجماع 10/12 • ثقة 88%"),
                ItemSpec("الذهب • بيع • -4.00\$", "14:27 • حجم مخفّض للتقلب • سبب الخسارة: انعكاس زخم"),
                ItemSpec("GBP/USD • شراء • +4.00\$", "14:21 • دخول 1.2718 وخروج 1.2725 • سعر موثّق من 7 مصادر"),
                ItemSpec("BTC/USD • بيع • +3.75\$", "14:15 • دخول 97,420 وخروج 97,355 • تأخير 52 مللي ثانية"),
                ),
            ),
            ElementSpec(
                type = "grid",
                title = "الأداء واختبارات متقدمة",
                items = listOf(
                ItemSpec("EUR/USD", "نجاح 77% • 44 صفقة • انحراف 0.1 نقطة"),
                ItemSpec("الذهب", "نجاح 68% • 29 صفقة • أضعف وقت الأخبار"),
                ItemSpec("الذكاء الجماعي والمتعلم الفوقي", "أداء كل نموذج ووزنه ومساهمته في كل قرار"),
                ItemSpec("Walk-Forward وMonte Carlo", "اختبار متدحرج وآلاف السيناريوهات للهدف وحد الخسارة"),
                ItemSpec("محاكاة تكاليف واقعية", "سبريد وانزلاق وتأخير وانحراف وأخبار واختلاف منصات"),
                ItemSpec("معايرة وكشف انحراف", "مقارنة الثقة بالنتائج وتراجع النماذج قبل الإصدار العام"),
                ),
            ),
            ElementSpec(
                type = "button",
                title = "تشغيل اختبار تاريخي وتصدير التقرير",
                items = listOf(
                ItemSpec("Backtesting Hyper وتصدير CSV/PDF", "Walk-Forward وMonte Carlo وتكاليف تنفيذ وأخبار ومنصات"),
                ),
            ),
        ),
    ),
    ScreenSpec(
        id = "settings",
        title = "الإعدادات وAPK",
        icon = "settings",
        elements = listOf(
            ElementSpec(
                type = "hero",
                title = "الحساب وإصدار Hyper v4.0.0",
                items = listOf(
                ItemSpec("APK موقّع جاهز للتحميل والتثبيت", "v4.0.0 مباشر • AAB لمتجر Play • SHA-256 ورمز QR للتحقق"),
                ItemSpec("الوضع التجريبي مفعّل", "9,842.50\$ • IQ Option • أسعار متزامنة من 7 مصادر"),
                ItemSpec("هدف اليوم 50\$ • حد خسارتك 3%", "فرص مجمعة فقط حتى بلوغ أحدهما ثم إيقاف تلقائي"),
                ItemSpec("الحساب الحقيقي مقفل افتراضيًا", "يتطلب ربطًا رسميًا ومراجعة تجريبية وبصمة وتأكيدًا صريحًا"),
                ),
            ),
            ElementSpec(
                type = "list",
                title = "إدارة المخاطر والإيقاف الفوري",
                items = listOf(
                ItemSpec("إيقاف عند هدف الربح اليومي", "قفل الربح وإلغاء المعلق وإشعارك • لا تشغيل إلا يدويًا"),
                ItemSpec("إيقاف عند نسبة خسارتك", "3% افتراضيًا من رصيد اليوم • قابلة للتعديل قبل الجلسة فقط"),
                ItemSpec("Kill Switch وقاطع دائرة ذكي", "إيقاف فوري عند الخطر أو الخلل أو سلسلة خسائر غير معتادة"),
                ItemSpec("إيقاف عند الخسائر المتتالية", "3 خسائر • إعادة تفعيل يدويًا بعد مراجعة السبب"),
                ItemSpec("إيقاف عند خلل السعر أو الاتصال", "تعليق فوري عند تجاوز الانحراف أو التأخير أو فقدان مصدر"),
                ItemSpec("حظر حول الأخبار والصدمات", "15 دقيقة قبل وبعد الأخبار عالية التأثير افتراضيًا"),
                ),
            ),
            ElementSpec(
                type = "form",
                title = "مركز تحميل APK v4.0.0 والتثبيت",
                items = listOf(
                ItemSpec("تحميل APK الجاهز للتثبيت", "رابط مباشر للنسخة الموقّعة v4.0.0 ورمز QR للتثبيت"),
                ItemSpec("خطوات التثبيت الآمن", "اسمح بمصدر التحميل عند الطلب ثم ثبّت وافتح بالوضع التجريبي"),
                ItemSpec("بصمة SHA-256", "قارن البصمة وتأكد من com.nabdh.trading قبل التثبيت"),
                ItemSpec("حزمة AAB لمتجر Play", "بناء Release موقّع من نفس الكود والإصدار لرفعه للمتجر"),
                ItemSpec("سجل التغييرات والرجوع الآمن", "ملاحظات v4.0.0 وخطة رجوع دون فقدان الإعدادات والسجل"),
                ItemSpec("التوافق والحجم", "Android 8.0 فأحدث • targetSdk 35 • حجم مستهدف أقل من 35MB"),
                ),
            ),
            ElementSpec(
                type = "grid",
                title = "الهندسة والجودة والامتثال",
                items = listOf(
                ItemSpec("Clean Architecture وMVVM", "وحدات بيانات ومجال وواجهة مع Hilt وRoom وWebSocket مزدوج"),
                ItemSpec("اختبارات شاملة وR8", "وحدة وتكامل وواجهة وأداء وتقليص وتعتيم كود الإصدار"),
                ItemSpec("مراقبة أعطال وأداء", "تتبع اختياري للأعطال وزمن البدء والبطارية والموارد"),
                ItemSpec("تشفير وبصمة وسجل موقّع", "جلسات مشفرة ولا كلمات مرور وسجل تدقيق بسلسلة بصمات"),
                ItemSpec("ربط رسمي فقط", "التحقق من شروط كل منصة وحظر أي تنفيذ حقيقي غير مسموح"),
                ItemSpec("إطلاق تجريبي مغلق وShadow", "أجهزة متنوعة ومعايرة نماذج قبل أي إصدار عام"),
                ),
            ),
            ElementSpec(
                type = "button",
                title = "تحميل APK الجاهز للتثبيت",
                items = listOf(
                ItemSpec("تحميل APK Hyper موقّع الآن", "Release v4.0.0 • رابط وQR • SHA-256 • تثبيت آمن خطوة بخطوة"),
                ),
            ),
        ),
    ),
)

private fun iconFor(name: String): ImageVector = when (name) {
    "home" -> Icons.Default.Home
    "search" -> Icons.Default.Search
    "person" -> Icons.Default.Person
    "settings" -> Icons.Default.Settings
    "favorite" -> Icons.Default.Favorite
    "star" -> Icons.Default.Star
    "shopping_cart" -> Icons.Default.ShoppingCart
    "calendar" -> Icons.Default.CalendarMonth
    "chat" -> Icons.Default.Chat
    "notifications" -> Icons.Default.Notifications
    "add" -> Icons.Default.Add
    "list" -> Icons.Default.List
    "info" -> Icons.Default.Info
    "location" -> Icons.Default.LocationOn
    "phone" -> Icons.Default.Phone
    "email" -> Icons.Default.Email
    "lock" -> Icons.Default.Lock
    "account" -> Icons.Default.AccountCircle
    "chart" -> Icons.Default.BarChart
    "water_drop" -> Icons.Default.WaterDrop
    "fitness" -> Icons.Default.FitnessCenter
    "restaurant" -> Icons.Default.Restaurant
    "school" -> Icons.Default.School
    "work" -> Icons.Default.Work
    "wallet" -> Icons.Default.AccountBalanceWallet
    "map" -> Icons.Default.Map
    "music" -> Icons.Default.MusicNote
    "photo" -> Icons.Default.PhotoCamera
    "health" -> Icons.Default.HealthAndSafety
    "book" -> Icons.Default.MenuBook
    "timer" -> Icons.Default.Timer
    "check" -> Icons.Default.CheckCircle
    "explore" -> Icons.Default.Explore
    "dashboard" -> Icons.Default.Dashboard
    "receipt" -> Icons.Default.Receipt
    "pets" -> Icons.Default.Pets
    "travel" -> Icons.Default.Flight
    else -> Icons.Default.Star
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                val direction = if (IS_RTL) LayoutDirection.Rtl else LayoutDirection.Ltr
                CompositionLocalProvider(LocalLayoutDirection provides direction) {
                    AppRoot()
                }
            }
        }
    }
}

@Composable
private fun AppRoot() {
    var selected by remember { mutableIntStateOf(0) }
    var detail by remember { mutableStateOf<ItemSpec?>(null) }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val screen = appScreens[selected.coerceIn(0, appScreens.lastIndex)]

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            NavigationBar {
                appScreens.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        icon = { Icon(iconFor(item.icon), contentDescription = item.title) },
                        label = { Text(item.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    )
                }
            }
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background),
        ) {
            AppHeader(screenTitle = screen.title)
            key(screen.id) {
                ScreenContent(
                    screen = screen,
                    onItemClick = { detail = it },
                    onAction = { message ->
                        scope.launch { snackbar.showSnackbar(message) }
                    },
                )
            }
        }
    }

    detail?.let { item ->
        AlertDialog(
            onDismissRequest = { detail = null },
            title = { Text(item.title) },
            text = { Text(item.subtitle) },
            confirmButton = {
                TextButton(onClick = { detail = null }) {
                    Text(if (IS_RTL) "حسنًا" else "OK")
                }
            },
        )
    }
}

@Composable
private fun AppHeader(screenTitle: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Brush.linearGradient(listOf(AppPrimary, AppSecondary))),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = APP_NAME.take(1),
                color = AppOnPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(APP_NAME, fontSize = 18.sp, fontWeight = FontWeight.Bold, maxLines = 1)
            Text(
                APP_TAGLINE,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Surface(
            shape = RoundedCornerShape(50),
            color = MaterialTheme.colorScheme.primaryContainer,
        ) {
            Text(
                screenTitle,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
    }
}

@Composable
private fun ScreenContent(
    screen: ScreenSpec,
    onItemClick: (ItemSpec) -> Unit,
    onAction: (String) -> Unit,
) {
    var query by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        screen.elements.forEach { element ->
            ElementView(
                element = element,
                screenIcon = screen.icon,
                query = query,
                onQueryChange = { query = it },
                onItemClick = onItemClick,
                onAction = onAction,
            )
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold)
}

@Composable
private fun ElementView(
    element: ElementSpec,
    screenIcon: String,
    query: String,
    onQueryChange: (String) -> Unit,
    onItemClick: (ItemSpec) -> Unit,
    onAction: (String) -> Unit,
) {
    when (element.type) {
        "hero" -> HeroElement(element)
        "search" -> OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(element.title) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
        )
        "chips" -> ChipsElement(element)
        "list" -> ListElement(element, screenIcon, query, onItemClick)
        "grid" -> GridElement(element, screenIcon, onItemClick)
        "stats" -> StatsElement(element)
        "form" -> FormElement(element)
        "button" -> ButtonElement(element, onAction)
        else -> ListElement(element, screenIcon, query, onItemClick)
    }
}

@Composable
private fun HeroElement(element: ElementSpec) {
    val first = element.items.firstOrNull()
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(AppPrimary, AppSecondary)))
            .padding(22.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(element.title, color = AppOnPrimary.copy(alpha = 0.85f), fontSize = 13.sp)
            if (first != null) {
                Text(
                    first.title,
                    color = AppOnPrimary,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                )
                if (first.subtitle.isNotBlank()) {
                    Text(first.subtitle, color = AppOnPrimary.copy(alpha = 0.9f), fontSize = 14.sp)
                }
            }
            element.items.drop(1).forEach { item ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = AppOnPrimary,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        item.title + if (item.subtitle.isBlank()) "" else " — " + item.subtitle,
                        color = AppOnPrimary,
                        fontSize = 13.sp,
                    )
                }
            }
        }
    }
}

@Composable
private fun ChipsElement(element: ElementSpec) {
    var selected by remember(element.title) { mutableStateOf(setOf(0)) }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionTitle(element.title)
        element.items.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { item ->
                    val index = element.items.indexOf(item)
                    val isSelected = index in selected
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (isSelected) AppPrimary else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.clickable {
                            selected = if (isSelected) selected - index else selected + index
                        },
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                item.title,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isSelected) AppOnPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            if (item.subtitle.isNotBlank()) {
                                Text(
                                    item.subtitle,
                                    fontSize = 11.sp,
                                    color = if (isSelected) AppOnPrimary.copy(alpha = 0.85f)
                                    else MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ListElement(
    element: ElementSpec,
    screenIcon: String,
    query: String,
    onItemClick: (ItemSpec) -> Unit,
) {
    val items = if (query.isBlank()) element.items else element.items.filter {
        it.title.contains(query, ignoreCase = true) ||
            it.subtitle.contains(query, ignoreCase = true)
    }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionTitle(element.title)
        if (items.isEmpty()) {
            Text(
                if (IS_RTL) "لا توجد نتائج مطابقة" else "No matching results",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 14.sp,
            )
        }
        items.forEach { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onItemClick(item) },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ),
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(AppPrimary.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(iconFor(screenIcon), contentDescription = null, tint = AppPrimary)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(item.title, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                        if (item.subtitle.isNotBlank()) {
                            Text(
                                item.subtitle,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GridElement(
    element: ElementSpec,
    screenIcon: String,
    onItemClick: (ItemSpec) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionTitle(element.title)
        element.items.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { item ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onItemClick(item) },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        ),
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(AppSecondary.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(iconFor(screenIcon), contentDescription = null, tint = AppSecondary)
                            }
                            Text(item.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            if (item.subtitle.isNotBlank()) {
                                Text(
                                    item.subtitle,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun StatsElement(element: ElementSpec) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionTitle(element.title)
        element.items.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { item ->
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                        ),
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                item.subtitle.ifBlank { item.title },
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                            Text(
                                item.title,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                            )
                        }
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun FormElement(element: ElementSpec) {
    val values = remember(element.title) {
        mutableStateMapOf<Int, String>().apply {
            element.items.forEachIndexed { index, item -> put(index, item.subtitle) }
        }
    }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionTitle(element.title)
        element.items.forEachIndexed { index, item ->
            OutlinedTextField(
                value = values[index] ?: "",
                onValueChange = { values[index] = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(item.title) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
            )
        }
    }
}

@Composable
private fun ButtonElement(element: ElementSpec, onAction: (String) -> Unit) {
    val item = element.items.firstOrNull()
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Button(
            onClick = {
                onAction(item?.subtitle?.ifBlank { item.title } ?: element.title)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
        ) {
            Text(item?.title ?: element.title, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        if (item != null && item.subtitle.isNotBlank()) {
            Text(
                item.subtitle,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 4.dp),
            )
        }
    }
}
