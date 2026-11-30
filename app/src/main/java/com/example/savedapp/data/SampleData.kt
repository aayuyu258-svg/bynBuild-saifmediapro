package com.example.savedapp.data

import com.example.savedapp.model.SavedItem

/**
 * بيانات وهمية (Mock Data) لعرض التطبيق أثناء التطوير.
 * لاحقاً: استبدل هذا الكائن بطبقة Repository تتصل بـ API حقيقي
 * (Retrofit / Ktor) بنفس شكل SavedItem كي لا تحتاج تغيير الواجهات.
 */
object SampleData {

    val items: List<SavedItem> = listOf(
        SavedItem(
            id = 1,
            title = "A mix of our favorite shots and behind the scenes",
            authorName = "Creative Studio",
            authorAvatarUrl = "https://i.pravatar.cc/150?img=12",
            imageUrl = "https://picsum.photos/seed/saw1/600/800",
            duration = "6/11",
            category = "فيديوهات"
        ),
        SavedItem(
            id = 2,
            title = "لا تبدأ مشروعًا قبل أن تفهم هذه المفاهيم الأساسية",
            authorName = "مساحة وعي",
            authorAvatarUrl = "https://i.pravatar.cc/150?img=5",
            imageUrl = "https://picsum.photos/seed/book2/600/800",
            pageCount = 13,
            category = "كتب"
        ),
        SavedItem(
            id = 3,
            title = "احفظ هذا المنشور لأنهك كل مرة تحتاج صورة لمشروعك",
            authorName = "Mohamed Benyounes",
            authorAvatarUrl = "https://i.pravatar.cc/150?img=8",
            imageUrl = "https://picsum.photos/seed/cat3/600/800",
            pageCount = 10,
            category = "تصميم"
        ),
        SavedItem(
            id = 4,
            title = "جولة مسائية في الشارع",
            authorName = "عُسكُريّ",
            authorAvatarUrl = "https://i.pravatar.cc/150?img=15",
            imageUrl = "https://picsum.photos/seed/drive4/600/800",
            duration = "0:42",
            category = "فيديوهات"
        ),
        SavedItem(
            id = 5,
            title = "ديكور غرفة المعيشة بالستائر الزرقاء",
            authorName = "Home Style",
            authorAvatarUrl = "https://i.pravatar.cc/150?img=20",
            imageUrl = "https://picsum.photos/seed/room5/600/800",
            category = "منزل"
        ),
        SavedItem(
            id = 6,
            title = "نصائح برمجية سريعة للمبتدئين",
            authorName = "Dev Tips",
            authorAvatarUrl = "https://i.pravatar.cc/150?img=33",
            imageUrl = "https://picsum.photos/seed/code6/600/800",
            pageCount = 7,
            category = "برمجة"
        )
    )
}
