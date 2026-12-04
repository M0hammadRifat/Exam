package com.example.data

import com.example.model.KhaSubject
import com.example.model.McqQuestion
import com.example.model.ModelTestExam
import com.example.model.WrittenPromptItem

object Du100MarkExamBank {

    // 45 Curated Dhaka University 'Kha' Unit Standard Bangla Questions (1st Paper + 2nd Paper)
    val banglaPool: List<McqQuestion> = listOf(
        McqQuestion("du_bn_01", KhaSubject.BANGLA, "বাংলা ১ম • অপরিচিতা", "‘অপরিচিতা’ গল্পে অনুপমের মামা অনুপমের চেয়ে কত বছরের বড় ছিলেন?", listOf("প্রায় চার বছরের", "প্রায় ছয় বছরের", "প্রায় আট বছরের", "প্রায় দশ বছরের"), 1, "অনুপমের মামা অনুপমের চেয়ে প্রায় ছয় বছরের বড় ছিলেন।"),
        McqQuestion("du_bn_02", KhaSubject.BANGLA, "বাংলা ১ম • বিদ্রোহী", "কাজী নজরুল ইসলামের ‘বিদ্রোহী’ কবিতাটি প্রথম কোন পত্রিকায় প্রকাশিত হয়?", listOf("সওগাত", "বিজলী", "ধূমকেতু", "কল্লোল"), 1, "১৯২২ সালের জানুয়ারিতে সাপ্তাহিক ‘বিজলী’ পত্রিকায় ‘বিদ্রোহী’ কবিতাটি প্রথম প্রকাশিত হয়।"),
        McqQuestion("du_bn_03", KhaSubject.BANGLA, "বাংলা ২য় • ধ্বনিতত্ত্ব", "বাংলা বর্ণমালায় মাত্রাহীন বর্ণ কয়টি?", listOf("৮টি", "১০টি", "১১টি", "৩২টি"), 1, "বাংলা বর্ণমালায় মাত্রাহীন বর্ণ ১০টি (স্বরবর্ণ ৪টি ও ব্যঞ্জনবর্ণ ৬টি)।"),
        McqQuestion("du_bn_04", KhaSubject.BANGLA, "বাংলা ২য় • বাগধারা", "‘অরণ্যে রোদন’ বাগধারাটির সঠিক অর্থ কোনটি?", listOf("বৃথা চেষ্টা বা নিষ্ফল আবেদন", "বনে গিয়ে কান্না করা", "গভীর মনোযোগ", "অসম্ভব কল্পনা"), 0, "‘অরণ্যে রোদন’ অর্থ নিষ্ফল আবেদন বা বৃথা চেষ্টা।"),
        McqQuestion("du_bn_05", KhaSubject.BANGLA, "বাংলা ২য় • সমাস", "‘জায়া ও পতি = দম্পতি’ — এটি কোন সমাসের উদাহরণ?", listOf("বহুব্রীহি সমাস", "দ্বন্দ্ব সমাস", "কর্মধারয় সমাস", "অব্যয়ীভাব সমাস"), 1, "উভয় পদের অর্থ প্রধান থাকায় ‘দম্পতি’ দ্বন্দ্ব সমাস।"),
        McqQuestion("du_bn_06", KhaSubject.BANGLA, "বাংলা ১ম • সোনার তরী", "‘সোনার তরী’ কবিতায় ‘সোনার ধান’ কিসের প্রতীক?", listOf("কৃষকের সম্পদ", "মানুষের সৃষ্টিকর্ম ও শিল্পসৃষ্টি", "নদীর স্রোত", "মহাকালের প্রতীক"), 1, "‘সোনার ধান’ মানুষের আজীবনের মহৎ সৃষ্টিকর্মের প্রতীক।"),
        McqQuestion("du_bn_07", KhaSubject.BANGLA, "বাংলা ২য় • বানান শুদ্ধিকরণ", "নিচের কোন বানানগুচ্ছটি সম্পূর্ণ শুদ্ধ?", listOf("মুহুর্মুহু, সান্ত্বনা, বিভীষিকা", "মুহূর্মুহু, সান্তনা, বিভীষিকা", "মুহুর্মুহূ, সান্ত্বনা, বিভিষীকা", "মূর্হুমুহু, স্বান্তনা, বিভীষিকা"), 0, "শুদ্ধ বানান: মুহুর্মুহু, সান্ত্বনা (ন+ত+ব), বিভীষিকা।"),
        McqQuestion("du_bn_08", KhaSubject.BANGLA, "বাংলা ১ম • সিরাজউদ্দৌলা", "‘বাংলার ভাগ্যাকাশে আজ দুর্যোগের ঘনঘটা’ — সংলাপটি কার?", listOf("সিরাজউদ্দৌলা", "মোহনলাল", "মীরমদন", "রায়দুর্লভ"), 0, "‘সিরাজউদ্দৌলা’ নাটকের প্রথম অঙ্কে নবাব সিরাজউদ্দৌলার সংলাপ এটি।"),
        McqQuestion("du_bn_09", KhaSubject.BANGLA, "বাংলা ১ম • বিলাসী", "‘বিলাসী’ গল্পে মৃত্যুঞ্জয় কোন ক্লাসে পড়ত?", listOf("সেকেন্ড ক্লাসে", "থার্ড ক্লাসে", "ফার্স্ট ক্লাসে", "ফোর্থ ক্লাসে"), 1, "মৃত্যুঞ্জয় গ্রামের এম.ই. স্কুলের থার্ড ক্লাসে পড়ত।"),
        McqQuestion("du_bn_10", KhaSubject.BANGLA, "বাংলা ১ম • আমার পথ", "কাজী নজরুল ইসলামের মতে কোনটি মানুষকে ধর্ম ও সত্যের পথে নিয়ে যায়?", listOf("ভয় ও সংকোচ", "আত্মাকে চেনা ও আত্মবিশ্বাস", "অন্ধ অনুকরণ", "বিনয় ও তোষামোদ"), 1, "‘আমার পথ’ প্রবন্ধে নজরুল বলেছেন আত্মাকে চিনলেই মানুষের ভয় দূর হয় এবং সত্যের পথে চলা যায়।"),
        McqQuestion("du_bn_11", KhaSubject.BANGLA, "বাংলা ১ম • মানব-কল্যাণ", "আবুল ফজলের ‘মানব-কল্যাণ’ প্রবন্ধ অনুযায়ী প্রকৃত মানব-কল্যাণ কী?", listOf("ভিক্ষা বা দান-খয়রাত", "মানুষের মর্যাদা বৃদ্ধি ও মনুষ্যত্বের বিকাশ", "দয়া প্রদর্শন", "অনুগ্রহ বিতরণ"), 1, "মানব-কল্যাণ হলো মানুষের সামগ্রিক মর্যাদা বৃদ্ধি ও আত্মমর্যাদাবোধ জাগ্রত করা।"),
        McqQuestion("du_bn_12", KhaSubject.BANGLA, "বাংলা ১ম • মাসি-পিসি", "মানিক বন্দ্যোপাধ্যায়ের ‘মাসি-পিসি’ গল্পটি প্রথম কোন পত্রিকায় প্রকাশিত হয়?", listOf("পূর্বাশা", "পরিচয়", "কল্লোল", "কালিকলম"), 0, "‘মাসি-পিসি’ গল্পটি প্রথম প্রকাশিত হয় ‘পূর্বাশা’ পত্রিকায় (১৩৫২ বঙ্গাব্দ)।"),
        McqQuestion("du_bn_13", KhaSubject.BANGLA, "বাংলা ১ম • বায়ান্নর দিনগুলো", "‘বায়ান্নর দিনগুলো’ রচনায় বঙ্গবন্ধুকে ঢাকা কেন্দ্রীয় কারাগার থেকে কোন কারাগারে স্থানান্তর করা হয়?", listOf("কুমিল্লা কারাগার", "ফরিদপুর কারাগার", "রাজশাহী কারাগার", "যশোর কারাগার"), 1, "১৯৫২ সালের ১৫ ফেব্রুয়ারি বঙ্গবন্ধুকে ঢাকা থেকে ফরিদপুর কারাগারে নিয়ে যাওয়া হয়।"),
        McqQuestion("du_bn_14", KhaSubject.BANGLA, "বাংলা ১ম • রেইনকোট", "আখতারুজ্জামান ইলিয়াসের ‘রেইনকোট’ গল্পে নূরুল হুদা কোন বিষয়ের লেকচারার ছিলেন?", listOf("পদার্থবিজ্ঞান", "রসায়ন (Chemistry)", "ইতিহাস", "বাংলা"), 1, "নূরুল হুদা ঢাকা কলেজের রসায়ন (Chemistry) বিভাগের লেকচারার ছিলেন।"),
        McqQuestion("du_bn_15", KhaSubject.BANGLA, "বাংলা ১ম • প্রতিদান", "জসীমউদ্দীনের ‘প্রতিদান’ কবিতাটি কোন কাব্যগ্রন্থ থেকে সংকলিত?", listOf("রাখালী", "বালুচর", "নকশী কাঁথার মাঠ", "সোজন বাদিয়ার ঘাট"), 1, "‘প্রতিদান’ কবিতাটি জসীমউদ্দীনের ‘বালুচর’ কাব্যগ্রন্থের অন্তর্গত।"),
        McqQuestion("du_bn_16", KhaSubject.BANGLA, "বাংলা ১ম • তাহারেই পড়ে মনে", "সুফিয়া কামালের ‘তাহারেই পড়ে মনে’ কবিতাটি কোন রীতিতে রচিত?", listOf("মহাকাব্যিক রীতিতে", "নাটকীয় সংলাপ নির্ভর রীতিতে", "সনেট বা চতুর্দশপদী রীতিতে", "লোকগীতি রীতিতে"), 1, "কবি ও কবিভক্তের নাটকীয় সংলাপের মাধ্যমে ‘তাহারেই পড়ে মনে’ কবিতাটি রচিত।"),
        McqQuestion("du_bn_17", KhaSubject.BANGLA, "বাংলা ১ম • আঠারো বছর বয়স", "সুকান্ত ভট্টাচার্যের ‘আঠারো বছর বয়স’ কবিতাটি কোন ছন্দে রচিত?", listOf("স্বরবৃত্ত ছন্দ", "মাত্রাবৃত্ত ছন্দ", "অক্ষরবৃত্ত ছন্দ", "গদ্যছন্দ"), 1, "‘আঠারো বছর বয়স’ কবিতাটি ৬ মাত্রার মাত্রাবৃত্ত ছন্দে রচিত।"),
        McqQuestion("du_bn_18", KhaSubject.BANGLA, "বাংলা ১ম • ফেব্রুয়ারি ১৯৬৯", "শামসুর রাহমানের ‘ফেব্রুয়ারি ১৯৬৯’ কবিতায় কোন শহীদের রক্তের বুদ্বুদ কৃষ্ণচূড়া ফুল হয়ে ফোটে?", listOf("রফিক", "সালাম", "বরকত", "আসাদ"), 1, "কবিতায় উল্লেখ আছে: ‘সালামের চোখ আজ আলোচিত ঢাকা, সালামের মুখ আজ তরুণ শ্যামল পূর্ব বাংলা’ ও বরকতের রক্ত গাঢ় লাল।"),
        McqQuestion("du_bn_19", KhaSubject.BANGLA, "বাংলা ১ম • আমি কিংবদন্তির কথা বলছি", "আবু জাফর ওবায়দুল্লাহর ‘আমি কিংবদন্তির কথা বলছি’ কবিতায় ‘জিহ্বায় উচ্চারিত প্রতিটি সত্য শব্দ’ কী?", listOf("ইতিহাস", "কবিতা", "বিপ্লব", "স্বাধীনতা"), 1, "কবিতার বিখ্যাত পঙক্তি: ‘জিহ্বায় উচ্চারিত প্রতিটি সত্য শব্দ কবিতা, কর্ষিত জমির প্রতিটি শস্যদানা কবিতা।’"),
        McqQuestion("du_bn_20", KhaSubject.BANGLA, "বাংলা ১ম • লালসালু", "সৈয়দ ওয়ালীউল্লাহর ‘লালসালু’ উপন্যাসে মজিদ কোন এলাকার মানুষ ছিল?", listOf("নোয়াখালী", "ময়মনসিংহ", "রংপুর", "গারো পাহাড়"), 0, "মজিদের আদি নিবাস ছিল শস্যহীন ঘনবসতিপূর্ণ নোয়াখালী অঞ্চলে।"),
        McqQuestion("du_bn_21", KhaSubject.BANGLA, "বাংলা ২য় • সন্ধি", "‘গবেষণা’ শব্দের সঠিক সন্ধি বিচ্ছেদ কোনটি?", listOf("গব + এষণা", "গো + এষণা", "গৌ + এষণা", "গবে + ষণা"), 1, "গো + এষণা = গবেষণা (নিপাতনে বা স্বরসন্ধির নিয়মে ও-কারের পর এ থাকলে ‘অব’ হয়)।"),
        McqQuestion("du_bn_22", KhaSubject.BANGLA, "বাংলা ২য় • উপসর্গ", "খাঁটি বাংলা উপসর্গ মোট কয়টি?", listOf("২০টি", "২১টি", "১৯টি", "২২টি"), 1, "খাঁটি বাংলা উপসর্গ ২১টি এবং সংস্কৃত বা তৎসম উপসর্গ ২০টি।"),
        McqQuestion("du_bn_23", KhaSubject.BANGLA, "বাংলা ২য় • প্রকৃতি ও প্রত্যয়", "‘শ্রবণ’ শব্দের সঠিক প্রকৃতি ও প্রত্যয় কোনটি?", listOf("√শ্রু + অন (ল্যুট)", "√শ্রব + অন", "√শ্রী + অন", "√শ্রু + অক"), 0, "√শ্রু + অন (ল্যুট) = শ্রবণ (কৃৎ প্রত্যয়)।"),
        McqQuestion("du_bn_24", KhaSubject.BANGLA, "বাংলা ২য় • কারক ও বিভক্তি", "‘তিলে তৈল হয়’ — এখানে ‘তিলে’ কোন কারকে কোন বিভক্তি?", listOf("অধিকরণে সপ্তমী", "অপাদানে সপ্তমী", "করণে সপ্তমী", "কর্মে সপ্তমী"), 1, "যাহা হইতে কিছু উৎপন্ন বা বিচ্যুত হয় তা অপাদান কারক (‘তিলে তৈল হয়’ = অপাদানে ৭মী); কিন্তু ‘তিলে তৈল আছে’ = অধিকরণে ৭মী।"),
        McqQuestion("du_bn_25", KhaSubject.BANGLA, "বাংলা ২য় • বাক্যতত্ত্ব", "‘যিনি বিদ্বান, তিনি সর্বত্র আদরণীয়’ — এটি কোন ধরনের বাক্য?", listOf("সরল বাক্য", "জটিল বা মিশ্র বাক্য", "যৌগিক বাক্য", "খণ্ড বাক্য"), 1, "সাপেক্ষ সর্বনাম (যিনি–তিনি) যুক্ত থাকায় এটি জটিল বা মিশ্র বাক্য।"),
        McqQuestion("du_bn_26", KhaSubject.BANGLA, "বাংলা ২য় • সমার্থক শব্দ", "‘পর্বত’ শব্দের সমার্থক শব্দ নয় কোনটি?", listOf("অদ্রি", "ভূধর", "অবনী", "শৈল"), 2, "‘অবনী’ শব্দের অর্থ পৃথিবী; অদ্রি, ভূধর, শৈল ও নগ শব্দের অর্থ পর্বত।"),
        McqQuestion("du_bn_27", KhaSubject.BANGLA, "বাংলা ২য় • বিপরীত শব্দ", "‘জঙ্গম’ শব্দের সঠিক বিপরীত শব্দ কোনটি?", listOf("স্থাবর", "অরণ্য", "চঞ্চল", "নশ্বর"), 0, "‘জঙ্গম’ অর্থ গতিশীল; এর বিপরীত শব্দ ‘স্থাবর’ (স্থির)।"),
        McqQuestion("du_bn_28", KhaSubject.BANGLA, "বাংলা ২য় • এক কথায় প্রকাশ", "‘যা সহজে অতিক্রম করা যায় না’ — এক কথায় কী হবে?", listOf("অনতিক্রম্য", "দুরতিক্রম্য", "অগম্য", "দুর্গম"), 1, "যা সহজে অতিক্রম করা যায় না = দুরতিক্রম্য; আর যা অতিক্রম করা যায় না = অনতিক্রম্য।"),
        McqQuestion("du_bn_29", KhaSubject.BANGLA, "বাংলা ২য় • শব্দভাণ্ডার", "‘আনারস’ ও ‘চাবি’ কোন ভাষা থেকে আগত শব্দ?", listOf("ফারসি", "পর্তুগিজ", "তুর্কি", "ওলন্দাজ"), 1, "আনারস, আলপিন, আলমারি, চাবি, পাউরুটি, বালতি — পর্তুগিজ শব্দ।"),
        McqQuestion("du_bn_30", KhaSubject.BANGLA, "বাংলা ২য় • ণত্ব ও ষত্ব বিধান", "নিচের কোন শব্দে স্বভাবতই ‘ণ’ হয়েছে?", listOf("রামায়ণ", "লবণ", "কৃপণ", "হরিণ"), 1, "চাণক্য মাণিক্য গণ... লবণ বিপণি বণিক গুণ — এই শব্দগুলোতে স্বভাবতই মূর্ধন্য-ণ হয়।"),
        McqQuestion("du_bn_31", KhaSubject.BANGLA, "বাংলা ২য় • বাচ্য", "‘বাঁশি বাজে ঐ মধুর লগনে’ — এটি কোন বাচ্যের উদাহরণ?", listOf("কর্তৃবাচ্য", "কর্মবাচ্য", "ভাববাচ্য", "কর্মকর্তৃবাচ্য"), 3, "যে বাক্যে কর্মপদই কর্তার মতো ক্রিয়া সম্পাদন করে তাকে কর্মকর্তৃবাচ্য বলে (বাঁশি বাজে)।"),
        McqQuestion("du_bn_32", KhaSubject.BANGLA, "বাংলা ২য় • সমাস", "‘উপকণ্ঠ’ বা ‘উপকূল’ কোন সমাসের উদাহরণ?", listOf("দ্বিগু সমাস", "অব্যয়ীভাব সমাস", "প্রাদি সমাস", "নিত্য সমাস"), 1, "সামীপ্য অর্থে অব্যয় পদ পূর্বে বসে অব্যয়ীভাব সমাস হয়েছে (কণ্ঠের সমীপে = উপকণ্ঠ)।"),
        McqQuestion("du_bn_33", KhaSubject.BANGLA, "বাংলা ২য় • ধ্বনি পরিবর্তন", "‘রিকশা > রিসকা’ অথবা ‘বাক্স > বাসক’ ধ্বনি পরিবর্তনের কোন প্রক্রিয়া?", listOf("অভিশ্রুতি", "ধ্বনি বিপর্যয়", "অপিনিহিতি", "সমীভবন"), 1, "শব্দের মধ্যে দুটি ব্যঞ্জনের পরস্পর স্থান বদল ঘটলে তাকে ধ্বনি বিপর্যয় বলে।"),
        McqQuestion("du_bn_34", KhaSubject.BANGLA, "বাংলা ২য় • বিরামচিহ্ন", "যৌগিক ও মিশ্র বাক্যে পৃথক ভাবাপন্ন দুই বা ততোধিক বাক্যের সমন্বয় বা সংযোগ বোঝাতে কোন চিহ্ন বসে?", listOf("কমা (,)", "সেমিকোলন (;)", "ড্যাশ (—)", "কোলন (:)"), 2, "যৌগিক ও মিশ্র বাক্যে পৃথক ভাবাপন্ন বাক্যের সমন্বয় বোঝাতে ড্যাশ (—) আর ঘনিষ্ঠ সম্বন্ধ থাকলে সেমিকোলন (;) বসে।"),
        McqQuestion("du_bn_35", KhaSubject.BANGLA, "বাংলা ১ম • সুচেতনা", "জীবনানন্দ দাশের ‘সুচেতনা’ কবিতায় সুচেতনাকে কিসের সাথে তুলনা করা হয়েছে?", listOf("দূরতর দ্বীপের সাথে", "ভোরের শিশিরের সাথে", "শান্ত নদীর সাথে", "নক্ষত্রের সাথে"), 0, "কবিতার চরণ: ‘সুচেতনা, তুমি এক দূরতর দ্বীপ / বিকেলের নক্ষত্রের কাছে।’"),
        McqQuestion("du_bn_36", KhaSubject.BANGLA, "বাংলা ১ম • পদ্মা নদীর মাঝি", "মানিক বন্দ্যোপাধ্যায়ের রচিত বিখ্যাত উপন্যাস কোনটি?", listOf("পথের পাঁচালী", "পুতুলনাচের ইতিকথা", "গণদেবতা", "হাঁসুলী বাঁকের উপকথা"), 1, "‘পুতুলনাচের ইতিকথা’, ‘পদ্মা নদীর মাঝি’ ও ‘দিবারাত্রির কাব্য’ মানিক বন্দ্যোপাধ্যায়ের বিখ্যাত উপন্যাস।"),
        McqQuestion("du_bn_37", KhaSubject.BANGLA, "বাংলা ২য় • বাগধারা", "‘গড্ডলিকা প্রবাহ’ বাগধারাটির অর্থ কী?", listOf("অন্ধ অনুকরণ", "প্রবল স্রোত", "অহেতুক রাগ", "সুসময়ের বন্ধু"), 0, "‘গড্ডলিকা প্রবাহ’ অর্থ ভালো-মন্দ বিচার না করে অন্ধ অনুকরণ।"),
        McqQuestion("du_bn_38", KhaSubject.BANGLA, "বাংলা ২য় • পদ প্রকরণ", "‘নিশীথ রাতে বাজছে বাঁশি’ — এখানে ‘নিশীথ’ কোন পদ?", listOf("বিশেষ্য", "বিশেষণ", "ক্রিয়া বিশেষণ", "অব্যয়"), 1, "‘নিশীথ রাত’—রাত বিশেষ্যকে বিশেষিত করায় এখানে ‘নিশীথ’ বিশেষণ পদ।"),
        McqQuestion("du_bn_39", KhaSubject.BANGLA, "বাংলা ২য় • সন্ধি", "‘সংবাদ’ শব্দের সঠিক সন্ধি বিচ্ছেদ কোনটি?", listOf("সং + বাদ", "সম্ + বাদ", "সঃ + বাদ", "সন + বাদ"), 1, "সম্ + বাদ = সংবাদ (ম্-এর পর ব থাকলে ম্ স্থানে অনুস্বার হয়)।"),
        McqQuestion("du_bn_40", KhaSubject.BANGLA, "বাংলা ১ম • লালসালু", "‘শস্যের চেয়ে টুপি বেশি, ধর্মের আগাছা বেশি’ — উক্তিটি কোন রচনার?", listOf("সিরাজউদ্দৌলা", "লালসালু", "বিলাসী", "আমার পথ"), 1, "সৈয়দ ওয়ালীউল্লাহর ‘লালসালু’ উপন্যাসের সূচনা অংশের বিখ্যাত উক্তি এটি।"),
        McqQuestion("du_bn_41", KhaSubject.BANGLA, "বাংলা ২য় • সমাস", "‘আশীবিষ’ কোন বহুব্রীহি সমাসের উদাহরণ?", listOf("সমানাধিকরণ বহুব্রীহি", "ব্যাধিকরণ বহুব্রীহি", "ব্যতিহার বহুব্রীহি", "প্রত্যয়ান্ত বহুব্রীহি"), 1, "আশীতে (দাঁতে) বিষ যার = আশীবিষ (সাপ)—বিশেষ্য পদ ও সপ্তমী বিভক্তি থাকায় এটি ব্যাধিকরণ বহুব্রীহি।"),
        McqQuestion("du_bn_42", KhaSubject.BANGLA, "বাংলা ২য় • শুদ্ধ প্রয়োগ", "নিচের কোন বাক্যটি শুদ্ধ?", listOf("কেবলমাত্র তুমিই যাবে।", "দৈন্যতা সর্বদা মহত্বের লক্ষণ নয়।", "দারিদ্র্য আমাদের প্রধান সমস্যা।", "সকল ছাত্রগণ উপস্থিত ছিল।"), 2, "‘দৈন্য’ অথবা ‘দারিদ্র্য’ শুদ্ধ; ‘দৈন্যতা’ বা ‘দারিদ্রতা’ অশুদ্ধ।"),
        McqQuestion("du_bn_43", KhaSubject.BANGLA, "বাংলা ২য় • দ্বিরুক্ত শব্দ", "‘বৃষ্টি পড়ছে টাপুর টুপুর’ — এখানে ‘টাপুর টুপুর’ কোন ধরনের দ্বিরুক্তি?", listOf("শব্দের দ্বিরুক্তি", "পদের দ্বিরুক্তি", "অনুকার বা ধ্বন্যাত্মক দ্বিরুক্তি", "যুগ্মরীতির দ্বিরুক্তি"), 2, "বৃষ্টির শব্দের অনুকরণ হওয়ায় ‘টাপুর টুপুর’ ধ্বন্যাত্মক দ্বিরুক্তি।"),
        McqQuestion("du_bn_44", KhaSubject.BANGLA, "বাংলা ১ম • বিদ্রোহী", "‘বিদ্রোহী’ কবিতায় অর্ফিয়াসের বাঁশির সুরে কে ঘুমিয়ে পড়ে?", listOf("ইন্দ্রাণী-সুত", "মহা-সিন্ধু", "ইস্রাফিল", "নটরাজ"), 1, "কবিতার পঙক্তি: ‘মম এক হাতে বাঁকা বাঁশের বাঁশরী আর হাতে রণ-তূর্য’ এবং অর্ফিয়াসের বাঁশরী মহা-সিন্ধুকে ঘুম পাড়ায়।"),
        McqQuestion("du_bn_45", KhaSubject.BANGLA, "বাংলা ২য় • পারিভাষিক শব্দ", "‘Autonomous’ শব্দের সঠিক বাংলা পরিভাষা কোনটি?", listOf("স্বৈরতান্ত্রিক", "স্বায়ত্তশাসিত", "সার্বভৌম", "অন্তর্বর্তীকালীন"), 1, "Autonomous শব্দের বাংলা পরিভাষা স্বায়ত্তশাসিত।")
    )

    // 45 Curated Dhaka University 'Kha' Unit Standard English Questions (EFT Textbook + Grammar & Vocabulary)
    val englishPool: List<McqQuestion> = listOf(
        McqQuestion("du_en_01", KhaSubject.ENGLISH, "English 2nd • Preposition", "Choose the correct preposition: 'The committee consists ___ ten members, and morale consists ___ integrity.'", listOf("of, in", "in, of", "with, by", "of, with"), 0, "Consist of = গঠিত হওয়া; Consist in = নিহিত থাকা।"),
        McqQuestion("du_en_02", KhaSubject.ENGLISH, "English 1st • Nelson Mandela", "In the EFT textbook passage on Nelson Mandela, 'emancipation' is closest in meaning to:", listOf("Imprisonment", "Liberation from restriction", "Reconciliation", "Segregation"), 1, "Emancipation অর্থ মুক্তি বা বন্ধনহীনতা (liberation)।"),
        McqQuestion("du_en_03", KhaSubject.ENGLISH, "English 2nd • Right Form of Verbs", "It is high time we ___ our study habits for the DU admission exam.", listOf("change", "changed", "have changed", "will change"), 1, "'It is high time + subject' থাকলে পরের verb-টি Past Indefinite (changed) হয়।"),
        McqQuestion("du_en_04", KhaSubject.ENGLISH, "English 1st • Dreams (Poem)", "In Langston Hughes' poem 'Dreams', life without dreams is compared to a:", listOf("broken-winged bird and barren field", "sinking ship in a storm", "wilted flower in autumn", "river without water"), 0, "স্বপ্নহীন জীবনকে 'broken-winged bird' ও 'barren field frozen with snow'-এর সাথে তুলনা করা হয়েছে।"),
        McqQuestion("du_en_05", KhaSubject.ENGLISH, "English 2nd • Group Verbs", "The fire brigade managed to ___ the fire after two hours.", listOf("put off", "put out", "put up with", "put down"), 1, "Put out = আগুন নেভানো (extinguish); Put off = স্থগিত করা।"),
        McqQuestion("du_en_06", KhaSubject.ENGLISH, "English 2nd • Conditionals", "Had I known about the negative marking earlier, I ___ random bubbles on the OMR sheet.", listOf("would not fill", "would not have filled", "will not fill", "did not fill"), 1, "3rd Conditional: 'Had + Subject + V3' থাকলে ফলাফলে 'would have + V3' বসে।"),
        McqQuestion("du_en_07", KhaSubject.ENGLISH, "English 1st • Vocabulary", "What is the antonym of the word 'Ephemeral'?", listOf("Transient", "Perpetual", "Fragile", "Fleeting"), 1, "Ephemeral অর্থ ক্ষণস্থায়ী; এর বিপরীত শব্দ Perpetual বা Eternal (চিরস্থায়ী)।"),
        McqQuestion("du_en_08", KhaSubject.ENGLISH, "English 2nd • Subject-Verb Agreement", "Neither the teacher nor the students ___ present in the seminar yesterday.", listOf("was", "were", "is", "has been"), 1, "Neither...nor থাকলে কাছের subject (the students) অনুযায়ী plural verb (were) বসে।"),
        McqQuestion("du_en_09", KhaSubject.ENGLISH, "English 1st • The Unforgettable History", "In the 7th March Speech (EFT Unit 1), what phrase is used to mean 'transferred or handed over'?", listOf("Prorogued", "Passed on", "Trampled", "Waded"), 0, "7th March Speech-এ 'The Assembly's session was prorogued' (অধিবেশন স্থগিত করা হয়েছিল) ব্যবহৃত হয়েছে।"),
        McqQuestion("du_en_10", KhaSubject.ENGLISH, "English 1st • Adolescence", "According to the EFT textbook unit on Adolescence, which period marks the transition from childhood to adulthood?", listOf("Infancy", "Adolescence (ages 13 to 18/19)", "Senescence", "Toddlerhood"), 1, "WHO ও EFT টেক্সটবুক অনুযায়ী কৈশোর বা Adolescence শৈশব ও প্রাপ্তবয়স্কতার মধ্যবর্তী ধাপ।"),
        McqQuestion("du_en_11", KhaSubject.ENGLISH, "English 1st • Amerigo, a Street Child", "In the EFT lesson 'Amerigo, a Street Child', how old is Amerigo?", listOf("10 years old", "13 years old", "15 years old", "9 years old"), 1, "টেক্সটবুক অনুযায়ী পথশিশু আমেরিগোর বয়স ১৩ বছর ('My name is Amerigo. I am 13 years old')।"),
        McqQuestion("du_en_12", KhaSubject.ENGLISH, "English 1st • Hakaluki Haor", "Why was Hakaluki Haor declared an Ecologically Critical Area (ECA)?", listOf("In 1999, due to rapid degradation of its ecosystem", "In 2005, for coal mining", "In 1995, for tourism", "In 2010, for deep sea fishing"), 0, "১৯৯৯ সালে বাংলাদেশ সরকার হাকালুকি হাওরকে Ecologically Critical Area (ECA) ঘোষণা করে।"),
        McqQuestion("du_en_13", KhaSubject.ENGLISH, "English 1st • Kuakata", "Kuakata is locally known as 'Sagar Kannya' because:", listOf("It offers a full view of both sunrise and sunset from the same beach", "It is the longest beach in the world", "It is an island in the Bay of Bengal", "It has coral reefs"), 0, "কুয়াকাটা সমুদ্রসৈকত থেকে সূর্যোদয় ও সূর্যাস্ত দুটিই দেখা যায় এবং একে ‘সাগরকন্যা’ বলা হয়।"),
        McqQuestion("du_en_14", KhaSubject.ENGLISH, "English 1st • The Giant Panda", "In the EFT passage on Giant Pandas, what is their primary source of food that makes up 99% of their diet?", listOf("Eucalyptus leaves", "Bamboo", "Acacia", "Fern"), 1, "Giant Panda-র খাদ্যের ৯৯% হলো বাঁশ (Bamboo)।"),
        McqQuestion("du_en_15", KhaSubject.ENGLISH, "English 1st • Craft & Folk Art", "According to EFT 'Folk Music', Bhatiyali songs are traditionally sung by:", listOf("Boatmen on rivers", "Cart drivers", "Tea garden workers", "Bauls in desert regions"), 0, "ভাটিয়ালি গান প্রধানত মাঝিমাল্লা ও নদীমাতৃক অঞ্চলের গান।"),
        McqQuestion("du_en_16", KhaSubject.ENGLISH, "English 2nd • Subjunctive Mood", "The university authority insisted that every candidate ___ the OMR instructions carefully.", listOf("reads", "read", "reading", "to read"), 1, "Subjunctive verb (insist, suggest, recommend + that) থাকলে পরের clause-এ verb-এর base form (read) বসে।"),
        McqQuestion("du_en_17", KhaSubject.ENGLISH, "English 2nd • Dangling Modifier", "Choose the grammatically correct sentence without a dangling modifier:", listOf("Walking through Curzon Hall, the red brick buildings amazed me.", "Walking through Curzon Hall, I was amazed by the red brick buildings.", "Walked through Curzon Hall, the buildings looked grand.", "While walking through Curzon Hall, the trees were green."), 1, "Modifier-এর কাজ যে করে (I), কমার পরে সেই কর্তা বসতে হবে।"),
        McqQuestion("du_en_18", KhaSubject.ENGLISH, "English 2nd • Inversion", "Hardly had we entered the exam hall ___ the bell rang.", listOf("than", "when", "then", "after"), 1, "Hardly/Scarcely... when বসে; আর No sooner... than বসে।"),
        McqQuestion("du_en_19", KhaSubject.ENGLISH, "English 2nd • Spelling", "Identify the correctly spelled word:", listOf("Accomodation", "Accommodation", "Acommodation", "Acomodation"), 1, "শুদ্ধ বানান Accommodation (দুটি c এবং দুটি m)।"),
        McqQuestion("du_en_20", KhaSubject.ENGLISH, "English 2nd • Spelling", "Which of the following words is spelled correctly?", listOf("Questionnaire", "Questionaire", "Questionnair", "Questioneer"), 0, "শুদ্ধ বানান Questionnaire (দুটি n এবং শেষে e)।"),
        McqQuestion("du_en_21", KhaSubject.ENGLISH, "English 2nd • Preposition", "He was acquitted ___ the charge of plagiarism.", listOf("from", "of", "by", "with"), 1, "Acquit of = কোনো অভিযোগ থেকে বেকসুর খালাস দেওয়া।"),
        McqQuestion("du_en_22", KhaSubject.ENGLISH, "English 2nd • Preposition", "Many students are indifferent ___ their health during final exam weeks.", listOf("to", "in", "for", "at"), 0, "Indifferent to = উদাসীন।"),
        McqQuestion("du_en_23", KhaSubject.ENGLISH, "English 2nd • Idioms & Phrases", "What does the idiom 'A bolt from the blue' mean?", listOf("A heavy thunderstorm", "A sudden and unexpected shock", "A pleasant surprise", "An expected outcome"), 1, "'A bolt from the blue' অর্থ বিনা মেঘে বজ্রপাত বা সম্পূর্ণ অপ্রত্যাশিত বিপদ।"),
        McqQuestion("du_en_24", KhaSubject.ENGLISH, "English 2nd • Idioms & Phrases", "The phrase 'Achilles' heel' refers to:", listOf("A fatal weakness or vulnerable point", "A fast runner", "A strong shield", "An ancient Greek weapon"), 0, "'Achilles' heel' অর্থ কোনো ব্যক্তির দুর্বলতম স্থান (vulnerable point)।"),
        McqQuestion("du_en_25", KhaSubject.ENGLISH, "English 2nd • Voice Change", "Choose the correct passive form of: 'Who taught you English?'", listOf("By whom were you taught English?", "By whom you were taught English?", "Who was taught English by you?", "By who were you taught English?"), 0, "প্রশ্নবোধক বাক্যে Passive: 'By whom + auxiliary verb (were) + subject (you) + V3?'"),
        McqQuestion("du_en_26", KhaSubject.ENGLISH, "English 2nd • Narration", "He said to me, 'May you succeed in the DU Kha admission test.' (Indirect):", listOf("He wished that I might succeed in the DU Kha admission test.", "He asked that I may succeed in the DU Kha admission test.", "He told me that I might succeed in the DU Kha admission test.", "He prayed me to succeed in the DU Kha admission test."), 0, "Optative sentence-এ Indirect Narration-এ wished/prayed that + subject + might বসে।"),
        McqQuestion("du_en_27", KhaSubject.ENGLISH, "English 2nd • Clauses", "In 'I know the place where he was born', the underlined clause 'where he was born' is:", listOf("An Adverbial Clause", "An Adjective Clause modifying 'the place'", "A Noun Clause", "A Coordinate Clause"), 1, "পূর্ববর্তী Noun ('the place')-কে বিশেষিত করায় এটি Adjective Clause।"),
        McqQuestion("du_en_28", KhaSubject.ENGLISH, "English 2nd • Participle vs Gerund", "'Reading classic literature enriches the mind.' Here 'Reading' is a:", listOf("Participle", "Gerund", "Infinitive", "Finite Verb"), 1, "Verb+ing যখন Noun ও Verb উভয়ের কাজ করে এবং Subject হিসেবে বসে, তখন তা Gerund।"),
        McqQuestion("du_en_29", KhaSubject.ENGLISH, "English 1st • Vocabulary", "Choose the synonym of 'Meticulous':", listOf("Careless", "Painstaking and thorough", "Hasty", "Vague"), 1, "Meticulous অর্থ অত্যন্ত সূক্ষ্মদর্শী ও যত্নশীল (painstaking/thorough)।"),
        McqQuestion("du_en_30", KhaSubject.ENGLISH, "English 1st • Vocabulary", "The word 'Ubiquitous' means:", listOf("Rare and scarce", "Present or found everywhere", "Ancient and forgotten", "Ambiguous"), 1, "Ubiquitous অর্থ সর্বব্যাপী বা যা সব জায়গায় দেখা যায় (omnipresent)।"),
        McqQuestion("du_en_31", KhaSubject.ENGLISH, "English 2nd • Parallelism", "She likes reading books, writing essays, and ___ in debates.", listOf("to participate", "participating", "participate", "participation"), 1, "Parallel structure অনুযায়ী reading, writing-এর সাথে participating বসবে।"),
        McqQuestion("du_en_32", KhaSubject.ENGLISH, "English 2nd • Causative Verbs", "The teacher made the student ___ the entire translation twice.", listOf("to rewrite", "rewrite", "rewrote", "rewriting"), 1, "Causative verb 'make + person' থাকলে পরের verb-এর base form (rewrite) বসে।"),
        McqQuestion("du_en_33", KhaSubject.ENGLISH, "English 2nd • Tag Question", "Let's revise the Mistake Notebook tonight, ___?", listOf("will we", "shall we", "don't we", "aren't we"), 1, "'Let's / Let us' দিয়ে বাক্য শুরু হলে Tag Question হয় 'shall we?'"),
        McqQuestion("du_en_34", KhaSubject.ENGLISH, "English 2nd • Determiners", "There is ___ water left in the pitcher, so it is not enough for anyone.", listOf("a little", "little", "few", "a few"), 1, "Uncountable noun-এর পূর্বে নেতিবাচক (প্রায় নেই বললেই চলে) অর্থে 'little' বসে।"),
        McqQuestion("du_en_35", KhaSubject.ENGLISH, "English 1st • Conflict (EFT)", "In the EFT textbook unit on 'Peace and Conflict', conflict is described as:", listOf("An inevitable opposition of needs, values, and interests", "Always peaceful agreement", "Only military warfare", "A synonym for harmony"), 0, "টেক্সটবুক অনুযায়ী Conflict হলো মানুষের চাহিদা, মূল্যবোধ ও স্বার্থের দ্বন্দ্ব।"),
        McqQuestion("du_en_36", KhaSubject.ENGLISH, "English 2nd • Group Verbs", "Please do not ___ the poor.", listOf("look after", "look down upon", "look into", "look for"), 1, "Look down upon = ঘৃণা বা তুচ্ছতাচ্ছিল্য করা।"),
        McqQuestion("du_en_37", KhaSubject.ENGLISH, "English 2nd • Appropriate Preposition", "Bangladesh is endowed ___ natural beauty and fertile rivers.", listOf("with", "by", "in", "of"), 0, "Endowed with = কোনো প্রাকৃতিক গুণ বা সম্পদে ভূষিত।"),
        McqQuestion("du_en_38", KhaSubject.ENGLISH, "English 2nd • Analogies", "AUTHOR : NOVEL ::", listOf("Sculptor : Statue", "Doctor : Medicine", "Reader : Library", "Actor : Audience"), 0, "লেখক যেমন উপন্যাস সৃষ্টি করেন, ভাস্কর (Sculptor) তেমনি ভাস্কর্য (Statue) সৃষ্টি করেন।"),
        McqQuestion("du_en_39", KhaSubject.ENGLISH, "English 1st • Traffic Capital (EFT)", "In the EFT passage on Dhaka's traffic, what paradox is highlighted?", listOf("It has the world's highest population density yet lowest road network share", "It has too many subways", "It has zero rickshaws", "It has empty highways"), 0, "ঢাকার যানজট বিষয়ক প্যাসেজে ঘনবসতি ও অপর্যাপ্ত সড়ক অবকাঠামোর বৈপরীত্য তুলে ধরা হয়েছে।"),
        McqQuestion("du_en_40", KhaSubject.ENGLISH, "English 2nd • Affirmative/Negative Agreement", "I have not read a new book in the last 15 days, and ___.", listOf("neither has my friend", "neither my friend has", "so has my friend", "either has my friend"), 0, "Negative agreement: 'neither/nor + auxiliary verb + subject' (neither has my friend)।"),
        McqQuestion("du_en_41", KhaSubject.ENGLISH, "English 2nd • Modal Perfect", "You ___ the question more carefully before filling the OMR bubble.", listOf("should read", "should have read", "must read", "ought read"), 1, "অতীতে কোনো কাজ করা উচিত ছিল কিন্তু করা হয়নি বোঝাতে 'should have + V3' বসে।"),
        McqQuestion("du_en_42", KhaSubject.ENGLISH, "English 1st • Vocabulary", "What is the meaning of 'Pragmatic'?", listOf("Idealistic and impractical", "Practical and realistic", "Dogmatic", "Emotional"), 1, "Pragmatic অর্থ বাস্তবমুখী বা প্রায়োগিক (practical and realistic)।"),
        McqQuestion("du_en_43", KhaSubject.ENGLISH, "English 2nd • Preposition", "The candidate succeeded ___ dint of hard work.", listOf("by", "on", "with", "in"), 0, "By dint of = বদৌলতে বা গুণে (by means of)।"),
        McqQuestion("du_en_44", KhaSubject.ENGLISH, "English 2nd • Parts of Speech", "Which of the following is the Noun form of the verb 'Compel'?", listOf("Compulsive", "Compulsion", "Compulsory", "Compelling"), 1, "Compel (বাধ্য করা)-এর Noun রূপ হলো Compulsion (বাধ্যবাধকতা)।"),
        McqQuestion("du_en_45", KhaSubject.ENGLISH, "English 1st • Literary Terms", "A fourteen-line poem with a fixed rhyme scheme is called a:", listOf("Ballad", "Sonnet", "Elegy", "Ode"), 1, "১৪ চরণের বিশেষ অন্ত্যমিলযুক্ত কবিতাকে Sonnet (চতুর্দশপদী কবিতা) বলে।")
    )

    // 90 Curated Dhaka University 'Kha' Unit Standard General Knowledge Questions (Bangladesh, International & Recent Affairs)
    val gkPool: List<McqQuestion> = listOf(
        McqQuestion("du_gk_01", KhaSubject.GK, "বাংলাদেশ • ঢাকা বিশ্ববিদ্যালয়", "ঢাকা বিশ্ববিদ্যালয় কত সালে প্রতিষ্ঠিত হয় এবং এর প্রথম উপাচার্য কে ছিলেন?", listOf("১৯২১ সালে, স্যার পি. জে. হার্টগ", "১৯২০ সালে, ড. রমেশচন্দ্র মজুমদার", "১৯২১ সালে, স্যার এ. এফ. রহমান", "১৯১৯ সালে, লর্ড কার্জন"), 0, "১৯২১ সালের ১ জুলাই ঢাবি প্রতিষ্ঠিত হয়; প্রথম উপাচার্য স্যার পি. জে. হার্টগ।"),
        McqQuestion("du_gk_02", KhaSubject.GK, "বাংলাদেশ • সংবিধান", "বাংলাদেশের সংবিধানের কোন অনুচ্ছেদে ‘আইনের দৃষ্টিতে সমতা’ নিশ্চিত করা হয়েছে?", listOf("২৬ নং অনুচ্ছেদ", "২৭ নং অনুচ্ছেদ", "২৮ নং অনুচ্ছেদ", "৩২ নং অনুচ্ছেদ"), 1, "সংবিধানের ২৭ নং অনুচ্ছেদে ‘আইনের দৃষ্টিতে সমতা’ বর্ণিত হয়েছে।"),
        McqQuestion("du_gk_03", KhaSubject.GK, "বাংলাদেশ • মুক্তিযুদ্ধ ১৯৭১", "মুক্তিযুদ্ধের সময় ঢাকা শহর কোন সেক্টরের অধীনে ছিল?", listOf("১ নং সেক্টর", "২ নং সেক্টর", "৩ নং সেক্টর", "১১ নং সেক্টর"), 1, "মুক্তিযুদ্ধে ঢাকা শহর ২ নং সেক্টরের অধীনে ছিল।"),
        McqQuestion("du_gk_04", KhaSubject.GK, "আন্তর্জাতিক • জাতিসংঘ", "আন্তর্জাতিক বিচার আদালত (ICJ)-এর সদর দপ্তর কোথায় অবস্থিত?", listOf("জেনেভা", "দ্য হেগ, নেদারল্যান্ডস", "নিউইয়র্ক", "ভিয়েনা"), 1, "ICJ ও ICC উভয়ের সদর দপ্তর নেদারল্যান্ডসের দ্য হেগ শহরে।"),
        McqQuestion("du_gk_05", KhaSubject.GK, "আন্তর্জাতিক • প্রণালি", "লোহিত সাগর ও এডেন উপসাগরকে যুক্ত করেছে কোন প্রণালি?", listOf("হরমুজ প্রণালি", "বাব-এল-মান্দেব প্রণালি", "জিব্রাল্টার প্রণালি", "মালাক্কা প্রণালি"), 1, "বাব-এল-মান্দেব প্রণালি লোহিত সাগর ও এডেন উপসাগরকে যুক্ত করেছে।"),
        McqQuestion("du_gk_06", KhaSubject.GK, "বাংলাদেশ • জিআই (GI) পণ্য", "বাংলাদেশের প্রথম ভৌগোলিক নির্দেশক (GI) পণ্য কোনটি?", listOf("ইলিশ মাছ", "জামদানি শাড়ি", "ক্ষীরশাপাতি আম", "টাঙ্গাইল শাড়ি"), 1, "২০১৬ সালে জামদানি শাড়ি বাংলাদেশের প্রথম GI পণ্যের স্বীকৃতি পায়।"),
        McqQuestion("du_gk_07", KhaSubject.GK, "আন্তর্জাতিক • জলবায়ু", "ঐতিহাসিক ‘প্যারিস জলবায়ু চুক্তি’ কত সালে স্বাক্ষরিত হয়?", listOf("২০১৪ সালে", "২০১৫ সালে", "২০১৮ সালে", "২০২০ সালে"), 1, "২০১৫ সালের ডিসেম্বরে COP21 সম্মেলনে প্যারিস জলবায়ু চুক্তি গৃহীত হয়।"),
        McqQuestion("du_gk_08", KhaSubject.GK, "বাংলাদেশ • নদ-নদী", "পদ্মা ও যমুনা নদী কোথায় মিলিত হয়েছে?", listOf("চাঁদপুর", "গোয়ালন্দ", "ভৈরব বাজার", "মোহনগঞ্জ"), 1, "পদ্মা ও যমুনা রাজবাড়ীর গোয়ালন্দে মিলিত হয়েছে।"),
        McqQuestion("du_gk_09", KhaSubject.GK, "বাংলাদেশ • প্রাচীন ইতিহাস", "প্রাচীন বাংলার ‘পুণ্ড্রবর্ধন’ জনপদের রাজধানী কোথায় ছিল?", listOf("সোনারগাঁও", "মহাস্থানগড় (পুণ্ড্রনগর)", "কর্ণসুবর্ণ", "তাম্রলিপ্তি"), 1, "সবচেয়ে প্রাচীন জনপদ পুণ্ড্র-এর রাজধানী ছিল পুণ্ড্রনগর বা বগুড়ার মহাস্থানগড়।"),
        McqQuestion("du_gk_10", KhaSubject.GK, "বাংলাদেশ • ভাষা আন্দোলন", "১৯৫২ সালের ভাষা আন্দোলনের সময় পূর্ব বাংলার মুখ্যমন্ত্রী কে ছিলেন?", listOf("খাজা নাজিমউদ্দিন", "নূরুল আমিন", "আতাউর রহমান খান", "শেরেবাংলা এ কে ফজলুল হক"), 1, "১৯৫২ সালে পূর্ব বাংলার মুখ্যমন্ত্রী ছিলেন নূরুল আমিন এবং পাকিস্তানের প্রধানমন্ত্রী ছিলেন খাজা নাজিমউদ্দিন।"),
        McqQuestion("du_gk_11", KhaSubject.GK, "বাংলাদেশ • ভাস্কর্য ও স্থাপত্য", "ঢাকা বিশ্ববিদ্যালয়ের ‘অপরাজেয় বাংলা’ ভাস্কর্যটির ভাস্কর কে?", listOf("সৈয়দ আব্দুল্লাহ খালিদ", "শামীম শিকদার", "নিতুন কুণ্ডু", "হামিদুর রহমান"), 0, "কলাভবনের সামনে অবস্থিত ‘অপরাজেয় বাংলা’র ভাস্কর সৈয়দ আব্দুল্লাহ খালিদ।"),
        McqQuestion("du_gk_12", KhaSubject.GK, "বাংলাদেশ • ভাস্কর্য ও স্থাপত্য", "ঢাকা বিশ্ববিদ্যালয়ের টিএসসি-তে অবস্থিত ‘স্বোপার্জিত স্বাধীনতা’ ভাস্কর্যের স্থপতি কে?", listOf("শামীম শিকদার", "মৃণাল হক", "হামিদুর রহমান", "নভেরা আহমেদ"), 0, "টিএসসি সড়কদ্বীপে অবস্থিত ‘স্বোপার্জিত স্বাধীনতা’ ভাস্কর্যের ভাস্কর শামীম শিকদার।"),
        McqQuestion("du_gk_13", KhaSubject.GK, "বাংলাদেশ • মুক্তিযুদ্ধ ১৯৭১", "মুক্তিযুদ্ধে একমাত্র নৌ-সেক্টর ছিল কোনটি?", listOf("৮ নং সেক্টর", "৯ নং সেক্টর", "১০ নং সেক্টর", "১১ নং সেক্টর"), 2, "১০ নং সেক্টর ছিল নৌ-কমান্ডোদের অধীন একমাত্র নৌ-সেক্টর (এর কোনো নিয়মিত সেক্টর কমান্ডার ছিলেন না)।"),
        McqQuestion("du_gk_14", KhaSubject.GK, "বাংলাদেশ • মুজিবনগর সরকার", "১৯৭১ সালের কত তারিখে মুজিবনগর সরকার শপথ গ্রহণ করে?", listOf("১০ এপ্রিল", "১৭ এপ্রিল", "২৬ মার্চ", "১৬ ডিসেম্বর"), 1, "১০ এপ্রিল মুজিবনগর সরকার গঠিত হয় এবং ১৭ এপ্রিল মেহেরপুরের বৈদ্যনাথতলায় শপথ গ্রহণ করে।"),
        McqQuestion("du_gk_15", KhaSubject.GK, "বাংলাদেশ • সংবিধান", "বাংলাদেশের সংবিধান কবে থেকে কার্যকর হয়?", listOf("৪ নভেম্বর ১৯৭২", "১৬ ডিসেম্বর ১৯৭২", "২৬ মার্চ ১৯৭২", "১৭ এপ্রিল ১৯৭২"), 1, "৪ নভেম্বর ১৯৭২ সংবিধান গৃহীত হয় এবং ১৬ ডিসেম্বর ১৯৭২ থেকে কার্যকর হয়।"),
        McqQuestion("du_gk_16", KhaSubject.GK, "বাংলাদেশ • সংবিধান", "সংবিধানের কোন অনুচ্ছেদ অনুযায়ী ন্যায়পাল (Ombudsman) নিয়োগের বিধান রয়েছে?", listOf("৭৭ নং অনুচ্ছেদ", "৮১ নং অনুচ্ছেদ", "১১৮ নং অনুচ্ছেদ", "১৩৭ নং অনুচ্ছেদ"), 0, "সংবিধানের ৭৭ নং অনুচ্ছেদে ন্যায়পাল পদ প্রতিষ্ঠার কথা বলা হয়েছে।"),
        McqQuestion("du_gk_17", KhaSubject.GK, "বাংলাদেশ • ভৌগোলিক সীমানা", "বাংলাদেশের সাথে ভারতের কয়টি রাজ্যের সীমান্ত রয়েছে?", listOf("৪টি", "৫টি", "৬টি", "৭টি"), 1, "ভারতের ৫টি রাজ্যের সাথে বাংলাদেশের সীমান্ত রয়েছে: পশ্চিমবঙ্গ, আসাম, মেঘালয়, ত্রিপুরা ও মিজোরাম।"),
        McqQuestion("du_gk_18", KhaSubject.GK, "বাংলাদেশ • পাহাড় ও পর্বত", "বাংলাদেশের সরকারিভাবে স্বীকৃত সর্বোচ্চ পর্বতশৃঙ্গ কোনটি?", listOf("তাজিংডং (বিজয়)", "কেওক্রাডং", "চিম্বুক", "গারো পাহাড়"), 0, "সরকারি হিসেবে বান্দরবানে অবস্থিত তাজিংডং (বিজয়) সর্বোচ্চ পর্বতশৃঙ্গ (স্থানীয়ভাবে সাকাহাফং)।"),
        McqQuestion("du_gk_19", KhaSubject.GK, "বাংলাদেশ • ক্ষুদ্র নৃ-গোষ্ঠী", "বাংলাদেশের কোন ক্ষুদ্র নৃ-গোষ্ঠীর সমাজব্যবস্থা মাতৃতান্ত্রিক?", listOf("চাকমা ও মারমা", "গারো ও খাসিয়া", "সাঁওতাল ও ওরাওঁ", "মণিপুরী ও ত্রিপুরা"), 1, "গারো ও খাসিয়া নৃ-গোষ্ঠীর পরিবার কাঠামো মাতৃতান্ত্রিক।"),
        McqQuestion("du_gk_20", KhaSubject.GK, "বাংলাদেশ • ইউনেস্কো ঐতিহ্য", "সুন্দরবনকে ইউনেস্কো (UNESCO) কত সালে বিশ্ব ঐতিহ্য (World Heritage) ঘোষণা করে?", listOf("১৯৮৫ সালে", "১৯৯৭ সালে", "২০০৮ সালে", "২০১৭ সালে"), 1, "১৯৯৭ সালে ইউনেস্কো সুন্দরবনকে ৭৯৮তম বিশ্ব ঐতিহ্য ঘোষণা করে (১৯৮৫ সালে পাহাড়পুর ও ষাট গম্বুজ মসজিদ)।"),
        McqQuestion("du_gk_21", KhaSubject.GK, "বাংলাদেশ • ইউনেস্কো ঐতিহ্য", "ইউনেস্কো কর্তৃক বাংলাদেশের কোন ঐতিহ্যটি ‘অধরা সাংস্কৃতিক ঐতিহ্য’ (Intangible Cultural Heritage) হিসেবে স্বীকৃত?", listOf("রিকশা ও রিকশাচিত্র এবং শীতলপাটি", "লালবাগ কেল্লা", "কান্তজীর মন্দির", "মহাস্থানগড়"), 0, "বাউল গান (২০০৮), জামদানি (২০১৩), মঙ্গল শোভাযাত্রা (২০১৬), শীতলপাটি (২০১৭) ও ঢাকার রিকশাচিত্র (২০২৩) ইউনেস্কোর অধরা ঐতিহ্য।"),
        McqQuestion("du_gk_22", KhaSubject.GK, "বাংলাদেশ • অর্থনীতি", "বাংলাদেশে মূল্য সংযোজন কর (VAT) কত সালে চালু হয়?", listOf("১৯৯০ সালে", "১৯৯১ সালের ১ জুলাই", "১৯৯৫ সালে", "২০০০ সালে"), 1, "১৯৯১ সালের ১ জুলাই বাংলাদেশে ভ্যাট (VAT) চালু হয়।"),
        McqQuestion("du_gk_23", KhaSubject.GK, "বাংলাদেশ • দ্বীপ ও সমুদ্র", "বাংলাদেশের একমাত্র প্রবাল দ্বীপ সেন্টমার্টিনের স্থানীয় নাম কী?", listOf("নিঝুম দ্বীপ", "নারিকেল জিঞ্জিরা", "সোনাদিয়া", "মনপুরা"), 1, "সেন্টমার্টিন দ্বীপের স্থানীয় নাম ‘নারিকেল জিঞ্জিরা’।"),
        McqQuestion("du_gk_24", KhaSubject.GK, "বাংলাদেশ • ইতিহাস", "বঙ্গভঙ্গ রদ করা হয় কত সালে?", listOf("১৯০৫ সালে", "১৯১১ সালে", "১৯০৬ সালে", "১৯২১ সালে"), 1, "১৯০৫ সালে লর্ড কার্জন বঙ্গভঙ্গ করেন এবং ১৯১১ সালে দিল্লির দরবারে রাজা পঞ্চম জর্জ বঙ্গভঙ্গ রদ ঘোষণা করেন।"),
        McqQuestion("du_gk_25", KhaSubject.GK, "বাংলাদেশ • ইতিহাস", "ঐতিহাসিক ছয় দফা দাবি কত সালে এবং কোথায় পেশ করা হয়?", listOf("১৯৬৬ সালে, লাহোরে", "১৯৬৯ সালে, ঢাকায়", "১৯৫৪ সালে, করাচিতে", "১৯৭০ সালে, ঢাকায়"), 0, "১৯৬৬ সালের ৫–৬ ফেব্রুয়ারি লাহোরে বঙ্গবন্ধু শেখ মুজিবুর রহমান ঐতিহাসিক ৬ দফা পেশ করেন।"),
        McqQuestion("du_gk_26", KhaSubject.GK, "আন্তর্জাতিক • জাতিসংঘ", "জাতিসংঘের নিরাপত্তা পরিষদের মোট সদস্য ও স্থায়ী সদস্য সংখ্যা কত?", listOf("মোট ১০, স্থায়ী ৫", "মোট ১৫, স্থায়ী ৫", "মোট ১৫, স্থায়ী ৭", "মোট ২০, স্থায়ী ৫"), 1, "নিরাপত্তা পরিষদের মোট সদস্য ১৫টি (স্থায়ী ৫টি: যুক্তরাষ্ট্র, যুক্তরাজ্য, ফ্রান্স, রাশিয়া, চীন; অস্থায়ী ১০টি)।"),
        McqQuestion("du_gk_27", KhaSubject.GK, "আন্তর্জাতিক • চুক্তি ও ইতিহাস", "প্রথম বিশ্বযুদ্ধের সমাপ্তি ঘটে কোন চুক্তির মাধ্যমে?", listOf("প্যারিস চুক্তি", "ভার্সাই চুক্তি (১৯১৯)", "ওয়েস্টফালিয়া চুক্তি", "ডেটন চুক্তি"), 1, "১৯১৯ সালের ২৮ জুন স্বাক্ষরিত ভার্সাই চুক্তির মাধ্যমে আনুষ্ঠানিকভাবে প্রথম বিশ্বযুদ্ধের সমাপ্তি ঘটে।"),
        McqQuestion("du_gk_28", KhaSubject.GK, "আন্তর্জাতিক • ভৌগোলিক রেখা", "ভারত ও চীনের মধ্যকার সীমান্ত রেখার নাম কী?", listOf("র‍্যাডক্লিফ লাইন", "ম্যাকমাহন লাইন", "ডুরান্ড লাইন", "৩৮তম অক্ষরেখা"), 1, "ভারত-চীন: ম্যাকমাহন লাইন; ভারত-পাকিস্তান/বাংলাদেশ: র‍্যাডক্লিফ লাইন; পাকিস্তান-আফগানিস্তান: ডুরান্ড লাইন।"),
        McqQuestion("du_gk_29", KhaSubject.GK, "আন্তর্জাতিক • প্রণালি", "এশিয়া মহাদেশকে উত্তর আমেরিকা মহাদেশ থেকে পৃথক করেছে কোন প্রণালি?", listOf("বেরিং প্রণালি", "পক প্রণালি", "তাতার প্রণালি", "সুন্দা প্রণালি"), 0, "বেরিং প্রণালি এশিয়াকে (রাশিয়া) উত্তর আমেরিকা (আলাস্কা) থেকে পৃথক করেছে।"),
        McqQuestion("du_gk_30", KhaSubject.GK, "আন্তর্জাতিক • সংস্থা", "ব্রিকস (BRICS) গঠিত ব্যাংকটির নাম কী এবং এর সদর দপ্তর কোথায়?", listOf("New Development Bank (NDB), সাংহাই", "Asian Infrastructure Bank, বেইজিং", "World Bank, ওয়াশিংটন", "ADB, ম্যানিলা"), 0, "BRICS-এর ব্যাংকের নাম New Development Bank (NDB), যার সদর দপ্তর চীনের সাংহাইয়ে।"),
        McqQuestion("du_gk_31", KhaSubject.GK, "আন্তর্জাতিক • সংস্থা", "ইউরোপীয় ইউনিয়নের (EU) সদর দপ্তর কোথায় অবস্থিত?", listOf("প্যারিস", "ব্রাসেলস, বেলজিয়াম", "বার্লিন", "জেনেভা"), 1, "EU এবং NATO উভয়েরই সদর দপ্তর বেলজিয়ামের ব্রাসেলসে অবস্থিত।"),
        McqQuestion("du_gk_32", KhaSubject.GK, "আন্তর্জাতিক • মুদ্রা ও রাজধানী", "তুরস্কের রাজধানী ও মুদ্রার নাম কী?", listOf("ইস্তাম্বুল ও দিনার", "আঙ্কারা ও লিরা", "আঙ্কারা ও ইউরো", "ইস্তাম্বুল ও লিরা"), 1, "তুরস্কের রাজধানী আঙ্কারা এবং মুদ্রার নাম তুর্কি লিরা।"),
        McqQuestion("du_gk_33", KhaSubject.GK, "আন্তর্জাতিক • মহাসাগর ও ভূগোল", "পৃথিবীর গভীরতম স্থান ‘মারিয়ানা ট্রেঞ্চ’ কোন মহাসাগরে অবস্থিত?", listOf("আটলান্টিক মহাসাগর", "প্রশান্ত মহাসাগর", "ভারত মহাসাগর", "উত্তর মহাসাগর"), 1, "প্রশান্ত মহাসাগরে অবস্থিত মারিয়ানা ট্রেঞ্চ (চ্যালেঞ্জার ডিপ) পৃথিবীর গভীরতম স্থান।"),
        McqQuestion("du_gk_34", KhaSubject.GK, "আন্তর্জাতিক • খাল ও নৌপথ", "ভূমধ্যসাগর ও লোহিত সাগরকে যুক্ত করেছে কোন কৃত্রিম খাল?", listOf("পানামা খাল", "সুয়েজ খাল", "কিল খাল", "ইরি খাল"), 1, "মিশরে অবস্থিত সুয়েজ খাল ভূমধ্যসাগর ও লোহিত সাগরকে যুক্ত করেছে (১৮৬৯ সালে চালু)।"),
        McqQuestion("du_gk_35", KhaSubject.GK, "আন্তর্জাতিক • সভ্যতা", "পৃথিবীর প্রাচীনতম ‘মেসোপটেমীয় সভ্যতা’ কোন দুটি নদীর তীরে গড়ে উঠেছিল?", listOf("নীল ও কঙ্গো নদী", "টাইগ্রিস (দজলা) ও ইউফ্রেটিস (ফোরাত)", "সিন্ধু ও গঙ্গা", "হোয়াংহো ও ইয়াংসিকিয়াং"), 1, "মেসোপটেমীয় সভ্যতা টাইগ্রিস ও ইউফ্রেটিস নদীর মধ্যবর্তী অঞ্চলে (বর্তমান ইরাক) গড়ে উঠেছিল।"),
        McqQuestion("du_gk_36", KhaSubject.GK, "বাংলাদেশ • সংবাদপত্র ও সাহিত্য", "বাংলা ভাষায় প্রকাশিত প্রথম সংবাদপত্র কোনটি?", listOf("সমাচার দর্পণ (১৮১৮)", "বেঙ্গল গেজেট", "সংবাদ প্রভাকর", "তত্ত্ববোধিনী"), 0, "১৮১৮ সালের মে মাসে শ্রীরামপুর মিশন থেকে জন ক্লার্ক মার্শম্যানের সম্পাদনায় ‘সমাচার দর্পণ’ প্রকাশিত হয়।"),
        McqQuestion("du_gk_37", KhaSubject.GK, "বাংলাদেশ • জাতীয় প্রতীক ও দিবস", "বাংলাদেশের জাতীয় পতাকার ডিজাইনার কে?", listOf("কামরুল হাসান", "জয়নুল আবেদিন", "শিবনারায়ণ দাস", "হামিদুর রহমান"), 0, "বর্তমান জাতীয় পতাকার চূড়ান্ত ডিজাইনার পটুয়া কামরুল হাসান (মানচিত্রখচিত প্রথম পতাকার ডিজাইনার শিবনারায়ণ দাস)।"),
        McqQuestion("du_gk_38", KhaSubject.GK, "বাংলাদেশ • জাতীয় সংসদ", "বাংলাদেশের জাতীয় সংসদের মোট আসন ও সংরক্ষিত নারী আসন কয়টি?", listOf("মোট ৩০০, নারী ৫০", "মোট ৩৫০ (সাধারণ ৩০০ + সংরক্ষিত নারী ৫০)", "মোট ৩৩০, নারী ৩০", "মোট ৪০০, নারী ৫০"), 1, "জাতীয় সংসদের মোট আসন ৩৫০টি (৩০০টি সরাসরি নির্বাচিত ও ৫০টি সংরক্ষিত নারী আসন)।"),
        McqQuestion("du_gk_39", KhaSubject.GK, "আন্তর্জাতিক • মানবাধিকার", "জাতিসংঘ সাধারণ পরিষদে সর্বজনীন মানবাধিকার ঘোষণাপত্র (UDHR) কবে গৃহীত হয়?", listOf("২৪ অক্টোবর ১৯৪৫", "১০ ডিসেম্বর ১৯৪৮", "১৬ ডিসেম্বর ১৯৭১", "২১ ফেব্রুয়ারি ১৯৯৯"), 1, "১৯৪৮ সালের ১০ ডিসেম্বর প্যারিসে সর্বজনীন মানবাধিকার ঘোষণাপত্র গৃহীত হয়; তাই ১০ ডিসেম্বর বিশ্ব মানবাধিকার দিবস।"),
        McqQuestion("du_gk_40", KhaSubject.GK, "আন্তর্জাতিক • পরিবেশ", "ওজোন স্তর রক্ষায় স্বাক্ষরিত আন্তর্জাতিক চুক্তি কোনটি?", listOf("মন্ট্রিল প্রটোকল (১৯৮৭)", "কিয়োটো প্রটোকল", "রামসার কনভেনশন", "বাসেল কনভেনশন"), 0, "ওজোন স্তর ক্ষয়কারী পদার্থ নিয়ন্ত্রণে ১৯৮৭ সালে মন্ট্রিল প্রটোকল স্বাক্ষরিত হয়।"),
        McqQuestion("du_gk_41", KhaSubject.GK, "বাংলাদেশ • মুক্তিযুদ্ধ খেতাব", "মুক্তিযুদ্ধে বীরত্বের জন্য প্রদত্ত সর্বোচ্চ রাষ্ট্রীয় খেতাব ‘বীরশ্রেষ্ঠ’ কতজনকে প্রদান করা হয়?", listOf("৭ জন", "৬৮ জন", "১৭৫ জন", "৪২৬ জন"), 0, "বীরশ্রেষ্ঠ ৭ জন, বীরউত্তম ৬৮ জন, বীরবিক্রম ১৭৫ জন এবং বীরপ্রতীক ৪২৬ জন (মোট ৬৭৬টি খেতাব)।"),
        McqQuestion("du_gk_42", KhaSubject.GK, "বাংলাদেশ • অবকাঠামো", "পদ্মা বহুমুখী সেতুর দৈর্ঘ্য ও স্প্যান সংখ্যা কত?", listOf("৬.১৫ কিমি, ৪১টি স্প্যান ও ৪২টি পিলার", "৫.৫৮ কিমি, ৪০টি স্প্যান", "৬.৫০ কিমি, ৪৫টি স্প্যান", "৪.৮০ কিমি, ৩৯টি স্প্যান"), 0, "পদ্মা সেতুর দৈর্ঘ্য ৬.১৫ কিলোমিটার, প্রস্থ ১৮.১০ মিটার, স্প্যান ৪১টি এবং পিলার ৪২টি।"),
        McqQuestion("du_gk_43", KhaSubject.GK, "বাংলাদেশ • মেট্রোরেল ও টানেল", "দক্ষিণ এশিয়ার প্রথম নদীর তলদেশের টানেল ‘কর্ণফুলী টানেল’ কোন জেলায় অবস্থিত?", listOf("কক্সবাজার", "চট্টগ্রাম (পতেঙ্গা–আনোয়ারা)", "খুলনা", "নারায়ণগঞ্জ"), 1, "চট্টগ্রামের কর্ণফুলী নদীর তলদেশে পতেঙ্গা ও আনোয়ারাকে যুক্ত করেছে কর্ণফুলী টানেল।"),
        McqQuestion("du_gk_44", KhaSubject.GK, "আন্তর্জাতিক • নোবেল পুরস্কার", "এশিয়ার প্রথম নোবেল বিজয়ী কে এবং তিনি কত সালে নোবেল পান?", listOf("রবীন্দ্রনাথ ঠাকুর, ১৯১৩ সালে", "সি ভি রমন, ১৯৩০ সালে", "মাদার তেরেসা, ১৯৭৯ সালে", "অমর্ত্য সেন, ১৯৯৮ সালে"), 0, "১৯১৩ সালে ‘গীতাঞ্জলি’ (Song Offerings) কাব্যের জন্য রবীন্দ্রনাথ ঠাকুর এশিয়ার প্রথম নোবেল পুরস্কার পান।"),
        McqQuestion("du_gk_45", KhaSubject.GK, "আন্তর্জাতিক • ভৌগোলিক উপনাম", "‘নিশীথ সূর্যের দেশ’ বলা হয় কোন দেশকে?", listOf("জাপান", "নরওয়ে", "ফিনল্যান্ড", "সুইজারল্যান্ড"), 1, "নরওয়েকে নিশীথ সূর্যের দেশ, জাপানকে সূর্যোদয়ের দেশ এবং ফিনল্যান্ডকে হাজার হ্রদের দেশ বলা হয়।"),
        McqQuestion("du_gk_46", KhaSubject.GK, "বাংলাদেশ • শিক্ষা ও সংস্কৃতি", "বাংলা একাডেমি কত সালে প্রতিষ্ঠিত হয় এবং এর পূর্বনাম কী ছিল?", listOf("১৯৫৫ সালের ৩ ডিসেম্বর, বর্ধমান হাউস", "১৯৫২ সালে, চামেলী হাউস", "১৯৭২ সালে, বাংলা ভবন", "১৯৬০ সালে, কার্জন হল"), 0, "১৯৫৫ সালের ৩ ডিসেম্বর বর্ধমান হাউসে বাংলা একাডেমি প্রতিষ্ঠিত হয়।"),
        McqQuestion("du_gk_47", KhaSubject.GK, "আন্তর্জাতিক • সংস্থা", "সার্ক (SAARC) কত সালে এবং কোথায় প্রতিষ্ঠিত হয়?", listOf("১৯৮৫ সালের ৮ ডিসেম্বর, ঢাকায়", "১৯৮৫ সালে, কাঠমান্ডুতে", "১৯৮০ সালে, নয়াদিল্লিতে", "১৯৯০ সালে, কলম্বোতে"), 0, "১৯৮৫ সালের ৮ ডিসেম্বর ঢাকায় সার্ক প্রতিষ্ঠিত হয়, তবে এর সদর দপ্তর নেপালের কাঠমান্ডুতে।"),
        McqQuestion("du_gk_48", KhaSubject.GK, "আন্তর্জাতিক • সংস্থা", "আসিয়ান (ASEAN)-এর সদর দপ্তর কোথায় অবস্থিত?", listOf("সিঙ্গাপুর", "জাকার্তা, ইন্দোনেশিয়া", "ব্যাংকক", "কুয়ালালামপুর"), 1, "ASEAN-এর সদর দপ্তর ইন্দোনেশিয়ার রাজধানী জাকার্তায় অবস্থিত।"),
        McqQuestion("du_gk_49", KhaSubject.GK, "বাংলাদেশ • ইতিহাস", "১৭৫৭ সালের ২৩ জুন পলাশীর যুদ্ধ কোন নদীর তীরে সংঘটিত হয়েছিল?", listOf("পদ্মা নদী", "ভাগীরথী নদী", "মেঘনা নদী", "দামোদর নদ"), 1, "পলাশীর যুদ্ধ ভাগীরথী নদীর তীরে আম্রকাননে সংঘটিত হয়েছিল।"),
        McqQuestion("du_gk_50", KhaSubject.GK, "বাংলাদেশ • ইতিহাস", "বাংলায় চিরস্থায়ী বন্দোবস্ত (Permanent Settlement) কে এবং কত সালে প্রবর্তন করেন?", listOf("লর্ড কর্নওয়ালিস, ১৭৯৩ সালে", "ওয়ারেন হেস্টিংস, ১৭৭২ সালে", "লর্ড বেন্টিঙ্ক, ১৮২৯ সালে", "লর্ড ডালহৌসি, ১৮৫৩ সালে"), 0, "১৭৯৩ সালের ২২ মার্চ লর্ড কর্নওয়ালিস বাংলায় চিরস্থায়ী বন্দোবস্ত প্রবর্তন করেন।"),
        McqQuestion("du_gk_51", KhaSubject.GK, "বাংলাদেশ • সমাজ সংস্কার", "সতীদাহ প্রথা কত সালে এবং কার প্রচেষ্টায় আইন করে রদ করা হয়?", listOf("১৮২৯ সালে, রাজা রামমোহন রায় ও লর্ড বেন্টিঙ্ক", "১৮৫৬ সালে, ঈশ্বরচন্দ্র বিদ্যাসাগর", "১৮০০ সালে, উইলিয়াম কেরি", "১৯০৫ সালে, লর্ড কার্জন"), 0, "১৮২৯ সালে রাজা রামমোহন রায়ের প্রচেষ্টায় লর্ড উইলিয়াম বেন্টিঙ্ক সতীদাহ প্রথা রদ করেন (১৮৫৬ সালে বিদ্যাসাগরের প্রচেষ্টায় বিধবাবিবাহ আইন পাস হয়)।"),
        McqQuestion("du_gk_52", KhaSubject.GK, "আন্তর্জাতিক • বিজ্ঞান ও প্রযুক্তি", "ওয়ার্ল্ড ওয়াইড ওয়েব (WWW)-এর জনক কে?", listOf("টিম বার্নার্স-লি", "বিল গেটস", "চার্লস ব্যাবেজ", "অ্যালান টুরিং"), 0, "১৯৮৯ সালে স্যার টিম বার্নার্স-লি World Wide Web (WWW) উদ্ভাবন করেন।"),
        McqQuestion("du_gk_53", KhaSubject.GK, "বাংলাদেশ • ক্রীড়া ও অর্জন", "বাংলাদেশ কত সালে আইসিসি (ICC) টেস্ট ক্রিকেটের মর্যাদা লাভ করে?", listOf("১৯৯৭ সালে", "২০০০ সালের ২৬ জুন", "১৯৯৯ সালে", "২০০৩ সালে"), 1, "২০০০ সালের ২৬ জুন বাংলাদেশ ১০ম টেস্ট খেলুড়ে দেশ হিসেবে মর্যাদা পায়।"),
        McqQuestion("du_gk_54", KhaSubject.GK, "আন্তর্জাতিক • বই ও লেখক", "‘The Republic’ গ্রন্থটির রচয়িতা কোন গ্রিক দার্শনিক?", listOf("সক্রেটিস", "প্লেটো", "অ্যারিস্টটল", "হোমার"), 1, "‘The Republic’ প্লেটোর রচিত এবং ‘Politics’ অ্যারিস্টটলের রচিত বিখ্যাত গ্রন্থ।"),
        McqQuestion("du_gk_55", KhaSubject.GK, "বাংলাদেশ • মুক্তিযুদ্ধ চলচ্চিত্র", "মুক্তিযুদ্ধভিত্তিক প্রামাণ্যচিত্র ‘Stop Genocide’ কে নির্মাণ করেন?", listOf("জহির রায়হান", "আলমগীর কবির", "তারেক মাসুদ", "তানভীর মোকাম্মেল"), 0, "১৯৭১ সালে জহির রায়হান ‘Stop Genocide’ প্রামাণ্যচিত্র নির্মাণ করে বিশ্ববিবেককে নাড়া দেন।"),
        McqQuestion("du_gk_56", KhaSubject.GK, "বাংলাদেশ • কৃষি ও গবেষণা", "বাংলাদেশ ধান গবেষণা ইনস্টিটিউট (BRRI)-এর সদর দপ্তর কোথায় অবস্থিত?", listOf("ময়মনসিংহ", "গাজীপুর (জয়দেবপুর)", "পাবনা (ঈশ্বরদী)", "শ্রীমঙ্গল"), 1, "BRRI ও BARI উভয়েরই সদর দপ্তর গাজীপুরের জয়দেবপুরে অবস্থিত (BINA ময়মনসিংহে)।"),
        McqQuestion("du_gk_57", KhaSubject.GK, "আন্তর্জাতিক • বিপ্লব", "ফরাসি বিপ্লব কত সালে সংঘটিত হয় এবং এর মূল স্লোগান কী ছিল?", listOf("১৭৮৯ সালে — স্বাধীনতা, সাম্য ও ভ্রাতৃত্ব", "১৯১৭ সালে — শান্তি, রুটি ও জমি", "১৭৭৬ সালে — প্রতিনিধিত্ব ছাড়া কর নয়", "১৮৪৮ সালে — দুনিয়ার মজদুর এক হও"), 0, "১৭৮৯ সালের ১৪ জুলাই বাস্তিল দুর্গের পতনের মধ্য দিয়ে ফরাসি বিপ্লব শুরু হয়।"),
        McqQuestion("du_gk_58", KhaSubject.GK, "আন্তর্জাতিক • মহাদেশ ও মরুভূমি", "পৃথিবীর বৃহত্তম উষ্ণ মরুভূমি ‘সাহারা’ কোন মহাদেশে অবস্থিত?", listOf("এশিয়া", "আফ্রিকা (উত্তর আফ্রিকা)", "অস্ট্রেলিয়া", "দক্ষিণ আমেরিকা"), 1, "সাহারা মরুভূমি উত্তর আফ্রিকায় অবস্থিত (এশিয়ার বৃহত্তম শীতল মরুভূমি গোবি)।"),
        McqQuestion("du_gk_59", KhaSubject.GK, "বাংলাদেশ • শিল্প ও সংস্কৃতি", "শিল্পাচার্য জয়নুল আবেদিনের বিখ্যাত দুর্ভিক্ষের চিত্রমালা কোন সালের মন্বন্তরের পটভূমিতে আঁকা?", listOf("১৯৪৩ সালের (১৩৫০ বঙ্গাব্দ) পঞ্চাশের মন্বন্তর", "১৭৭০ সালের ছিয়াত্তরের মন্বন্তর", "১৯৭৪ সালের দুর্ভিক্ষ", "১৯০৫ সালের দুর্ভিক্ষ"), 0, "১৯৪৩ সালের (বাংলা ১৩৫০ বঙ্গাব্দ) পঞ্চাশের মন্বন্তরের পটভূমিতে জয়নুল আবেদিন দুর্ভিক্ষের স্কেচগুলো আঁকেন।"),
        McqQuestion("du_gk_60", KhaSubject.GK, "সাম্প্রতিক ও আন্তর্জাতিক • অর্থনীতি ও প্রযুক্তি", "কৃত্রিম বুদ্ধিমত্তা (AI)-তে ব্যবহৃত ‘LLM’-এর পূর্ণরূপ কী?", listOf("Large Language Model", "Linear Logic Machine", "Local Learning Module", "Long Lexical Memory"), 0, "LLM-এর পূর্ণরূপ Large Language Model।")
    )

    // Helper that assembles a 60-Question Official DU Kha Exam (15 Bangla + 15 English + 30 GK)
    private fun assemble60QuestionsForTest(testIndex: Int): List<McqQuestion> {
        val bnShift = (testIndex * 7) % banglaPool.size
        val enShift = (testIndex * 7) % englishPool.size
        val gkShift = (testIndex * 11) % gkPool.size

        val selectedBangla = (0 until 15).map { idx ->
            val q = banglaPool[(bnShift + idx) % banglaPool.size]
            q.copy(id = "du100_t${testIndex}_bn_${idx + 1}")
        }
        val selectedEnglish = (0 until 15).map { idx ->
            val q = englishPool[(enShift + idx) % englishPool.size]
            q.copy(id = "du100_t${testIndex}_en_${idx + 1}")
        }
        val selectedGk = (0 until 30).map { idx ->
            val q = gkPool[(gkShift + idx) % gkPool.size]
            q.copy(id = "du100_t${testIndex}_gk_${idx + 1}")
        }
        return selectedBangla + selectedEnglish + selectedGk
    }

    // 10 New Full 100-Mark Dhaka University 'Kha' Unit Standard Model Tests
    // Each test: 60 Marks OMR MCQ (45 mins) + 40 Marks Paired Written (45 mins) = 100 Marks
    val tenFull100MarkDuTests: List<ModelTestExam> = listOf(
        ModelTestExam(
            id = "du100_model_test_1",
            title = "ঢাবি ‘খ’ ১০০ নম্বরের পূর্ণাঙ্গ মডেল টেস্ট – ০১",
            subtitle = "৬০ নম্বর OMR MCQ (৪৫ মি.) + ৪০ নম্বর লিখিত (৪৫ মি.) • বাংলা ১৫, ইংরেজি ১৫, জিকে ৩০",
            linkedDateLabel = "১০০ মার্কস • টেস্ট ১",
            subject = KhaSubject.MIXED,
            durationMinutes = 45,
            cutMarkEstimate = 38.5,
            isFull100MarkDuTest = true,
            totalExamMarks = 100,
            writtenPartMarks = 40,
            pairedWrittenPromptId = "du100_written_1",
            questions = assemble60QuestionsForTest(0)
        ),
        ModelTestExam(
            id = "du100_model_test_2",
            title = "ঢাবি ‘খ’ ১০০ নম্বরের পূর্ণাঙ্গ মডেল টেস্ট – ০২",
            subtitle = "৬০ নম্বর OMR MCQ (৪৫ মি.) + ৪০ নম্বর লিখিত (৪৫ মি.) • টেক্সটবুক ও ব্যাকরণ স্পেশাল",
            linkedDateLabel = "১০০ মার্কস • টেস্ট ২",
            subject = KhaSubject.MIXED,
            durationMinutes = 45,
            cutMarkEstimate = 38.5,
            isFull100MarkDuTest = true,
            totalExamMarks = 100,
            writtenPartMarks = 40,
            pairedWrittenPromptId = "du100_written_2",
            questions = assemble60QuestionsForTest(1)
        ),
        ModelTestExam(
            id = "du100_model_test_3",
            title = "ঢাবি ‘খ’ ১০০ নম্বরের পূর্ণাঙ্গ মডেল টেস্ট – ০৩",
            subtitle = "৬০ নম্বর OMR MCQ (৪৫ মি.) + ৪০ নম্বর লিখিত (৪৫ মি.) • সংবিধান, মুক্তিযুদ্ধ ও EFT স্পেশাল",
            linkedDateLabel = "১০০ মার্কস • টেস্ট ৩",
            subject = KhaSubject.MIXED,
            durationMinutes = 45,
            cutMarkEstimate = 38.0,
            isFull100MarkDuTest = true,
            totalExamMarks = 100,
            writtenPartMarks = 40,
            pairedWrittenPromptId = "du100_written_3",
            questions = assemble60QuestionsForTest(2)
        ),
        ModelTestExam(
            id = "du100_model_test_4",
            title = "ঢাবি ‘খ’ ১০০ নম্বরের পূর্ণাঙ্গ মডেল টেস্ট – ০৪",
            subtitle = "৬০ নম্বর OMR MCQ (৪৫ মি.) + ৪০ নম্বর লিখিত (৪৫ মি.) • গদ্য-পদ্য ও আন্তর্জাতিক সংস্থা ফোকাস",
            linkedDateLabel = "১০০ মার্কস • টেস্ট ৪",
            subject = KhaSubject.MIXED,
            durationMinutes = 45,
            cutMarkEstimate = 39.0,
            isFull100MarkDuTest = true,
            totalExamMarks = 100,
            writtenPartMarks = 40,
            pairedWrittenPromptId = "du100_written_4",
            questions = assemble60QuestionsForTest(3)
        ),
        ModelTestExam(
            id = "du100_model_test_5",
            title = "ঢাবি ‘খ’ ১০০ নম্বরের পূর্ণাঙ্গ মডেল টেস্ট – ০৫",
            subtitle = "৬০ নম্বর OMR MCQ (৪৫ মি.) + ৪০ নম্বর লিখিত (৪৫ মি.) • সমাস, প্রকৃতি-প্রত্যয় ও Preposition",
            linkedDateLabel = "১০০ মার্কস • টেস্ট ৫",
            subject = KhaSubject.MIXED,
            durationMinutes = 45,
            cutMarkEstimate = 38.5,
            isFull100MarkDuTest = true,
            totalExamMarks = 100,
            writtenPartMarks = 40,
            pairedWrittenPromptId = "du100_written_5",
            questions = assemble60QuestionsForTest(4)
        ),
        ModelTestExam(
            id = "du100_model_test_6",
            title = "ঢাবি ‘খ’ ১০০ নম্বরের পূর্ণাঙ্গ মডেল টেস্ট – ০৬",
            subtitle = "৬০ নম্বর OMR MCQ (৪৫ মি.) + ৪০ নম্বর লিখিত (৪৫ মি.) • সহপাঠ (লালসালু/সিরাজউদ্দৌলা) ও ভোকাবুলারি",
            linkedDateLabel = "১০০ মার্কস • টেস্ট ৬",
            subject = KhaSubject.MIXED,
            durationMinutes = 45,
            cutMarkEstimate = 38.5,
            isFull100MarkDuTest = true,
            totalExamMarks = 100,
            writtenPartMarks = 40,
            pairedWrittenPromptId = "du100_written_6",
            questions = assemble60QuestionsForTest(5)
        ),
        ModelTestExam(
            id = "du100_model_test_7",
            title = "ঢাবি ‘খ’ ১০০ নম্বরের পূর্ণাঙ্গ মডেল টেস্ট – ০৭",
            subtitle = "৬০ নম্বর OMR MCQ (৪৫ মি.) + ৪০ নম্বর লিখিত (৪৫ মি.) • ভৌগোলিক প্রণালি, অর্থনীতি ও জিআই পণ্য",
            linkedDateLabel = "১০০ মার্কস • টেস্ট ৭",
            subject = KhaSubject.MIXED,
            durationMinutes = 45,
            cutMarkEstimate = 39.0,
            isFull100MarkDuTest = true,
            totalExamMarks = 100,
            writtenPartMarks = 40,
            pairedWrittenPromptId = "du100_written_7",
            questions = assemble60QuestionsForTest(6)
        ),
        ModelTestExam(
            id = "du100_model_test_8",
            title = "ঢাবি ‘খ’ ১০০ নম্বরের পূর্ণাঙ্গ মডেল টেস্ট – ০৮",
            subtitle = "৬০ নম্বর OMR MCQ (৪৫ মি.) + ৪০ নম্বর লিখিত (৪৫ মি.) • ধ্বনিতত্ত্ব, বানান ও কন্ডিশনাল গ্রামার",
            linkedDateLabel = "১০০ মার্কস • টেস্ট ৮",
            subject = KhaSubject.MIXED,
            durationMinutes = 45,
            cutMarkEstimate = 38.5,
            isFull100MarkDuTest = true,
            totalExamMarks = 100,
            writtenPartMarks = 40,
            pairedWrittenPromptId = "du100_written_8",
            questions = assemble60QuestionsForTest(7)
        ),
        ModelTestExam(
            id = "du100_model_test_9",
            title = "ঢাবি ‘খ’ ১০০ নম্বরের পূর্ণাঙ্গ মডেল টেস্ট – ০৯",
            subtitle = "৬০ নম্বর OMR MCQ (৪৫ মি.) + ৪০ নম্বর লিখিত (৪৫ মি.) • সাম্প্রতিক বিশ্ব ও কলা অনুষদ স্ট্যান্ডার্ড",
            linkedDateLabel = "১০০ মার্কস • টেস্ট ৯",
            subject = KhaSubject.MIXED,
            durationMinutes = 45,
            cutMarkEstimate = 39.5,
            isFull100MarkDuTest = true,
            totalExamMarks = 100,
            writtenPartMarks = 40,
            pairedWrittenPromptId = "du100_written_9",
            questions = assemble60QuestionsForTest(8)
        ),
        ModelTestExam(
            id = "du100_model_test_10",
            title = "ঢাবি ‘খ’ ১০০ নম্বরের পূর্ণাঙ্গ মডেল টেস্ট – ১০ (গ্র্যান্ড ফাইনাল)",
            subtitle = "৬০ নম্বর OMR MCQ (৪৫ মি.) + ৪০ নম্বর লিখিত (৪৫ মি.) • চূড়ান্ত মেরিট যাচাই ফুল টেস্ট",
            linkedDateLabel = "১০০ মার্কস • টেস্ট ১০",
            subject = KhaSubject.MIXED,
            durationMinutes = 45,
            cutMarkEstimate = 40.0,
            isFull100MarkDuTest = true,
            totalExamMarks = 100,
            writtenPartMarks = 40,
            pairedWrittenPromptId = "du100_written_10",
            questions = assemble60QuestionsForTest(9)
        )
    )

    // 10 Paired 40-Mark Written Exam Papers (45 Minutes Each: 20 Marks Bangla + 20 Marks English)
    val tenFull40MarkWrittenPapers: List<WrittenPromptItem> = listOf(
        WrittenPromptItem(
            id = "du100_written_1",
            dateLabel = "১০০ মার্কস • টেস্ট ১ (লিখিত ৪০)",
            categoryBn = "৪০ নম্বরের লিখিত • টেস্ট ১",
            title = "ঢাবি ‘খ’ পূর্ণাঙ্গ মডেল টেস্ট – ০১ (লিখিত অংশ: বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর)",
            instructions = "সময়: ৪৫ মিনিট • পূর্ণমান: ৪০ (বাংলা ২০ [পাস ৫] + ইংরেজি ২০ [পাস ৫], মোট পাস ১১)\n\n" +
                "[ক] বাংলা লিখিত (২০ নম্বর):\n" +
                "১. সপ্রসঙ্গ ব্যাখ্যা লেখো (৫): ‘এ বয়স জেনো ভীরু, কাপুরুষ নয় / পথ চলতে এ বয়স যায় না থেমে।’\n" +
                "২. সংক্ষিপ্ত উত্তর দাও (৫): ‘অপরিচিতা’ গল্পে অনুপমের ব্যক্তিত্বহীনতার পরিচয় দাও।\n" +
                "৩. অনুবাদ করো (৫): 'Patriotism is a noble virtue. It inspires a man to shed the last drop of blood for his motherland.'\n" +
                "৪. অনুচ্ছেদ লেখো (৫): ‘মাতৃভাষা ও একুশের চেতনা’।\n\n" +
                "[খ] English Written (20 Marks):\n" +
                "5. Write a well-structured paragraph on 'The Role of Youth in Rebuilding Bangladesh' (8).\n" +
                "6. Translate into English (6): ‘ঢাকা বিশ্ববিদ্যালয় বাংলাদেশের মুক্তবুদ্ধি ও গণতান্ত্রিক আন্দোলনের সূতিকাগার। ১৯২১ সালে প্রতিষ্ঠার পর থেকেই এই প্রতিষ্ঠান জাতিকে পথ দেখিয়ে আসছে।’\n" +
                "7. Make sentences with: (a) Put up with (b) Abide by (c) In lieu of (6).",
            durationMinutes = 45,
            totalMarks = 40,
            sampleKeyPoints = listOf("বাংলা ২০ ও ইংরেজি ২০ আলাদাভাবে উত্তর দাও", "অনুবাদে আক্ষরিক না হয়ে ভাবানুবাদ বজায় রাখো", "৪৫ মিনিটের মধ্যে উভয় অংশ সম্পন্ন করো"),
            isFull40MarkDuWritten = true,
            pairedMcqTestId = "du100_model_test_1"
        ),
        WrittenPromptItem(
            id = "du100_written_2",
            dateLabel = "১০০ মার্কস • টেস্ট ২ (লিখিত ৪০)",
            categoryBn = "৪০ নম্বরের লিখিত • টেস্ট ২",
            title = "ঢাবি ‘খ’ পূর্ণাঙ্গ মডেল টেস্ট – ০২ (লিখিত অংশ: বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর)",
            instructions = "সময়: ৪৫ মিনিট • পূর্ণমান: ৪০\n\n" +
                "[ক] বাংলা লিখিত (২০ নম্বর):\n" +
                "১. সপ্রসঙ্গ ব্যাখ্যা লেখো (৫): ‘ঠাঁই নাই, ঠাঁই নাই—ছোটো সে তরী / আমারি সোনার ধানে গিয়েছে ভরি।’\n" +
                "২. সংক্ষিপ্ত প্রশ্ন (৫): ‘বিলাসী’ গল্পে তৎকালীন সমাজচিত্রের কী রূপ ফুটে উঠেছে?\n" +
                "৩. সারাংশ লেখো (৫): শ্রমকে শ্রদ্ধা করা ও আত্মনির্ভরশীলতার গুরুত্ব।\n" +
                "৪. বানান ও বাক্য শুদ্ধিকরণ (৫): ‘দৈন্যতা ভালো নয়’, ‘সকল ছাত্রগণ উপস্থিত’।\n\n" +
                "[খ] English Written (20 Marks):\n" +
                "5. Summarize the central theme of Langston Hughes' poem 'Dreams' in 5 sentences (7).\n" +
                "6. Write a short analytical paragraph on 'Ecotourism in Hakaluki Haor and Kuakata' (7).\n" +
                "7. Correct the errors: (a) Neither of the boys have submitted their OMR. (b) It is high time we start revising. (c) He insisted me to go. (6).",
            durationMinutes = 45,
            totalMarks = 40,
            sampleKeyPoints = listOf("সোনার তরী কবিতায় ব্যক্তি বনাম মহাকাল", "Langston Hughes-এর Dreams কবিতার রূপক বিশ্লেষণ", "Grammar correction-এ নিয়মসহ শুদ্ধ বাক্য"),
            isFull40MarkDuWritten = true,
            pairedMcqTestId = "du100_model_test_2"
        ),
        WrittenPromptItem(
            id = "du100_written_3",
            dateLabel = "১০০ মার্কস • টেস্ট ৩ (লিখিত ৪০)",
            categoryBn = "৪০ নম্বরের লিখিত • টেস্ট ৩",
            title = "ঢাবি ‘খ’ পূর্ণাঙ্গ মডেল টেস্ট – ০৩ (লিখিত অংশ: বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর)",
            instructions = "সময়: ৪৫ মিনিট • পূর্ণমান: ৪০\n\n" +
                "[ক] বাংলা লিখিত (২০ নম্বর):\n" +
                "১. সংক্ষিপ্ত প্রশ্ন (৫): ‘আমার পথ’ প্রবন্ধে কাজী নজরুল ইসলাম কীভাবে ‘অভিশাপ-রথের সারথি’ হতে চেয়েছেন?\n" +
                "২. সপ্রসঙ্গ ব্যাখ্যা (৫): ‘জিহ্বায় উচ্চারিত প্রতিটি সত্য শব্দ কবিতা, কর্ষিত জমির প্রতিটি শস্যদানা কবিতা।’\n" +
                "৩. বাংলায় অনুবাদ (৫): 'A good book is like a lamp in the darkness. It broadens our outlook and destroys ignorance.'\n" +
                "৪. অনুচ্ছেদ (৫): ‘বাংলাদেশের জিআই (GI) পণ্য ও লোক ঐতিহ্য’।\n\n" +
                "[খ] English Written (20 Marks):\n" +
                "5. Write a paragraph on 'Nelson Mandela's Contribution to Racial Harmony' based on EFT Unit 1 (8).\n" +
                "6. Translate into English (6): ‘সময়ের এক ফোঁড়, অসময়ের দশ ফোঁড়। যারা সময়ের মূল্য দেয় না, তারা জীবনে বড় কোনো লক্ষ্য অর্জন করতে পারে না।’\n" +
                "7. Fill in the blanks with appropriate prepositions and make sentences: Consist of, Consist in, Endowed with (6).",
            durationMinutes = 45,
            totalMarks = 40,
            sampleKeyPoints = listOf("আত্মশক্তি ও সত্যের পূজারি হওয়া", "Nelson Mandela ও Apartheid বিরোধী সংগ্রাম", "A stitch in time saves nine"),
            isFull40MarkDuWritten = true,
            pairedMcqTestId = "du100_model_test_3"
        ),
        WrittenPromptItem(
            id = "du100_written_4",
            dateLabel = "১০০ মার্কস • টেস্ট ৪ (লিখিত ৪০)",
            categoryBn = "৪০ নম্বরের লিখিত • টেস্ট ৪",
            title = "ঢাবি ‘খ’ পূর্ণাঙ্গ মডেল টেস্ট – ০৪ (লিখিত অংশ: বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর)",
            instructions = "সময়: ৪৫ মিনিট • পূর্ণমান: ৪০\n\n" +
                "[ক] বাংলা লিখিত (২০ নম্বর):\n" +
                "১. সংক্ষিপ্ত প্রশ্ন (৫): ‘মাসি-পিসি’ গল্পে আহ্লাদিকে রক্ষায় মাসি ও পিসির সংগ্রামী চরিত্র বিশ্লেষণ করো।\n" +
                "২. সপ্রসঙ্গ ব্যাখ্যা (৫): ‘হে কবি! নীরব কেন ফাগুন যে এসেছে ধরায়, বসন্তে বরিয়া তুমি লবে না কি তব বন্দনায়?’\n" +
                "৩. সমাস নির্ণয় ও ব্যাসবাক্য লেখো (৫): দম্পতি, উপকণ্ঠ, আশীবিষ, মহানবী, চৌরাস্তা।\n" +
                "৪. অনুচ্ছেদ (৫): ‘তথ্যপ্রযুক্তি ও কৃত্রিম বুদ্ধিমত্তা (AI)’।\n\n" +
                "[খ] English Written (20 Marks):\n" +
                "5. Write a paragraph on 'Challenges of Adolescence in Bangladesh' (EFT Textbook reference) (8).\n" +
                "6. Translate into Bangla (6): 'Education does not mean merely obtaining degrees. True education teaches us to distinguish between right and wrong and stand beside the oppressed.'\n" +
                "7. Frame meaningful academic sentences with: (a) Bolt from the blue (b) Achilles' heel (c) Call off (6).",
            durationMinutes = 45,
            totalMarks = 40,
            sampleKeyPoints = listOf("নারীর আত্মরক্ষা ও সাহসিকতা", "তাহারেই পড়ে মনে কবিতায় কবির বিষণ্ণতা", "Adolescence EFT Unit key points"),
            isFull40MarkDuWritten = true,
            pairedMcqTestId = "du100_model_test_4"
        ),
        WrittenPromptItem(
            id = "du100_written_5",
            dateLabel = "১০০ মার্কস • টেস্ট ৫ (লিখিত ৪০)",
            categoryBn = "৪০ নম্বরের লিখিত • টেস্ট ৫",
            title = "ঢাবি ‘খ’ পূর্ণাঙ্গ মডেল টেস্ট – ০৫ (লিখিত অংশ: বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর)",
            instructions = "সময়: ৪৫ মিনিট • পূর্ণমান: ৪০\n\n" +
                "[ক] বাংলা লিখিত (২০ নম্বর):\n" +
                "১. সংক্ষিপ্ত প্রশ্ন (৫): ‘মানব-কল্যাণ’ প্রবন্ধে লেখক দান-খয়রাতকে কেন প্রকৃত মানব-কল্যাণ বলেননি?\n" +
                "২. সপ্রসঙ্গ ব্যাখ্যা (৫): ‘আপনারে লয়ে বিব্রত রহিতে আসে নাই কেহ অবনী ’পরে / সকলের তরে সকলে আমরা, প্রত্যেকে আমরা পরের তরে।’\n" +
                "৩. বাক্য রূপান্তর করো (৫): সরল, জটিল ও যৌগিক বাক্যে রূপান্তর।\n" +
                "৪. অনুচ্ছেদ (৫): ‘মুক্তিযুদ্ধে নারীর অবদান’।\n\n" +
                "[খ] English Written (20 Marks):\n" +
                "5. Write a short essay/paragraph on 'Plight of Street Children: Lessons from Amerigo' (8).\n" +
                "6. Translate into English (6): ‘বই পড়ার অভ্যাস মানুষকে অন্ধকার থেকে আলোর পথে নিয়ে যায়। যে জাতি যত বেশি জ্ঞানচর্চা করে, সে জাতি তত বেশি উন্নত।’\n" +
                "7. Correct the dangling modifiers and subject-verb agreement errors in 3 given sentences (6).",
            durationMinutes = 45,
            totalMarks = 40,
            sampleKeyPoints = listOf("মানুষের মর্যাদা ও আত্মনির্ভরশীলতা", "Amerigo EFT textbook facts", "Dangling modifier correction accuracy"),
            isFull40MarkDuWritten = true,
            pairedMcqTestId = "du100_model_test_5"
        ),
        WrittenPromptItem(
            id = "du100_written_6",
            dateLabel = "১০০ মার্কস • টেস্ট ৬ (লিখিত ৪০)",
            categoryBn = "৪০ নম্বরের লিখিত • টেস্ট ৬",
            title = "ঢাবি ‘খ’ পূর্ণাঙ্গ মডেল টেস্ট – ০৬ (লিখিত অংশ: বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর)",
            instructions = "সময়: ৪৫ মিনিট • পূর্ণমান: ৪০\n\n" +
                "[ক] বাংলা লিখিত (২০ নম্বর):\n" +
                "১. সহপাঠ প্রশ্ন (৫): ‘লালসালু’ উপন্যাসে জমিলার প্রতিবাদী চরিত্রের তাৎপর্য ব্যাখ্যা করো।\n" +
                "২. সহপাঠ নাটক (৫): ‘সিরাজউদ্দৌলা’ নাটকে মীরমদন ও মোহনলালের দেশপ্রেমের পরিচয় দাও।\n" +
                "৩. সপ্রসঙ্গ ব্যাখ্যা (৫): ‘আমার এ ঘর ভাঙিয়াছে যেবা আমি বাঁধি তার ঘর, আপন করিতে কাঁদিয়া বেড়াই যে মোরে করেছে পর।’\n" +
                "৪. উপসর্গ ও প্রত্যয়যোগে ৫টি শব্দ গঠন ও বাক্যে প্রয়োগ (৫)।\n\n" +
                "[খ] English Written (20 Marks):\n" +
                "5. Write a paragraph on 'Folk Music and Cultural Heritage of Bangladesh' (EFT Unit) (8).\n" +
                "6. Translate into English (6): ‘পলাশীর যুদ্ধে নবাব সিরাজউদ্দৌলার পরাজয়ের মূল কারণ ছিল সেনাপতি মীরজাফরের বিশ্বাসঘাতকতা।’\n" +
                "7. Change the voice and narration of 3 academic sentences (6).",
            durationMinutes = 45,
            totalMarks = 40,
            sampleKeyPoints = listOf("লালসালুর জমিলা ও সিরাজউদ্দৌলার দেশপ্রেম", "প্রতিদান কবিতার ক্ষমা ও পরার্থপরতা", "Folk Music EFT vocabulary"),
            isFull40MarkDuWritten = true,
            pairedMcqTestId = "du100_model_test_6"
        ),
        WrittenPromptItem(
            id = "du100_written_7",
            dateLabel = "১০০ মার্কস • টেস্ট ৭ (লিখিত ৪০)",
            categoryBn = "৪০ নম্বরের লিখিত • টেস্ট ৭",
            title = "ঢাবি ‘খ’ পূর্ণাঙ্গ মডেল টেস্ট – ০৭ (লিখিত অংশ: বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর)",
            instructions = "সময়: ৪৫ মিনিট • পূর্ণমান: ৪০\n\n" +
                "[ক] বাংলা লিখিত (২০ নম্বর):\n" +
                "১. সংক্ষিপ্ত প্রশ্ন (৫): ‘রেইনকোট’ গল্পে রেইনকোটটি কীভাবে নূরুল হুদার মধ্যে মুক্তিযোদ্ধার সাহস সঞ্চার করেছিল?\n" +
                "২. সপ্রসঙ্গ ব্যাখ্যা (৫): ‘মহা-বিদ্রোহী রণ-ক্লান্ত / আমি সেই দিন হব শান্ত, যবে উৎপীড়িতের ক্রন্দন-রোল আকাশে বাতাসে ধ্বনিবে না।’\n" +
                "৩. অনুচ্ছেদ (৫): ‘জলবায়ু পরিবর্তন ও সুন্দরবনের জীববৈচিত্র্য’।\n" +
                "৪. বাগধারা দিয়ে অর্থপূর্ণ বাক্য রচনা (৫): অরণ্যে রোদন, গড্ডলিকা প্রবাহ, ডুমুরের ফুল।\n\n" +
                "[খ] English Written (20 Marks):\n" +
                "5. Write a paragraph on 'Environmental Pollution and Biodiversity Conservation' (8).\n" +
                "6. Translate into Bangla (6): 'Biodiversity is essential for human survival. When a single species becomes extinct, the entire food chain of nature is disrupted.'\n" +
                "7. Write down the Noun, Adjective, and Verb forms of: Compel, Rely, Beauty (6).",
            durationMinutes = 45,
            totalMarks = 40,
            sampleKeyPoints = listOf("রেইনকোটের প্রতীকী তাৎপর্য ও মুক্তিযুদ্ধ", "বিদ্রোহী কবিতার মানবতাবাদী সুর", "Word formation & biodiversity translation"),
            isFull40MarkDuWritten = true,
            pairedMcqTestId = "du100_model_test_7"
        ),
        WrittenPromptItem(
            id = "du100_written_8",
            dateLabel = "১০০ মার্কস • টেস্ট ৮ (লিখিত ৪০)",
            categoryBn = "৪০ নম্বরের লিখিত • টেস্ট ৮",
            title = "ঢাবি ‘খ’ পূর্ণাঙ্গ মডেল টেস্ট – ০৮ (লিখিত অংশ: বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর)",
            instructions = "সময়: ৪৫ মিনিট • পূর্ণমান: ৪০\n\n" +
                "[ক] বাংলা লিখিত (২০ নম্বর):\n" +
                "১. সংক্ষিপ্ত প্রশ্ন (৫): ‘বায়ান্নর দিনগুলো’ রচনায় অনশনরত বঙ্গবন্ধুর প্রতি কারাকর্তৃপক্ষ ও সাধারণ মানুষের মনোভাব কেমন ছিল?\n" +
                "২. সপ্রসঙ্গ ব্যাখ্যা (৫): ‘সালামের হাত থেকে নক্ষত্রের মতো ঝরে অবিরত অবিনাশী বর্ণমালা।’\n" +
                "৩. কারক ও বিভক্তি নির্ণয় করো (৫): তিলে তৈল হয়, তিলে তৈল আছে, অন্ধজনে দেহ আলো।\n" +
                "৪. অনুচ্ছেদ (৫): ‘সংবিধান ও নাগরিক অধিকার’।\n\n" +
                "[খ] English Written (20 Marks):\n" +
                "5. Write an analytical paragraph on 'Causes of Conflict and the Path to World Peace' (EFT Unit) (8).\n" +
                "6. Translate into English (6): ‘১৯৫২ সালের ভাষা আন্দোলন আমাদের জাতীয়তাবাদী চেতনার ভিত্তি স্থাপন করেছিল। এই আন্দোলনের পথ ধরেই ১৯৭১ সালে আমরা স্বাধীনতা অর্জন করি।’\n" +
                "7. Complete the conditional sentences and subjunctive clauses (6).",
            durationMinutes = 45,
            totalMarks = 40,
            sampleKeyPoints = listOf("বায়ান্নর দিনগুলো ও ফেব্রুয়ারি ১৯৬৯", "অপাদান বনাম অধিকরণ কারক", "Peace and Conflict EFT theme"),
            isFull40MarkDuWritten = true,
            pairedMcqTestId = "du100_model_test_8"
        ),
        WrittenPromptItem(
            id = "du100_written_9",
            dateLabel = "১০০ মার্কস • টেস্ট ৯ (লিখিত ৪০)",
            categoryBn = "৪০ নম্বরের লিখিত • টেস্ট ৯",
            title = "ঢাবি ‘খ’ পূর্ণাঙ্গ মডেল টেস্ট – ০৯ (লিখিত অংশ: বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর)",
            instructions = "সময়: ৪৫ মিনিট • পূর্ণমান: ৪০\n\n" +
                "[ক] বাংলা লিখিত (২০ নম্বর):\n" +
                "১. সংক্ষিপ্ত প্রশ্ন (৫): ‘সুচেতনা’ কবিতায় জীবনানন্দ দাশ পৃথিবীর গভীরতর অসুখের নিরাময় কীভাবে খুঁজেছেন?\n" +
                "২. সারাংশ লিখন (৫): অতীতের স্মৃতি রোমন্থন না করে বর্তমানের কর্মসাধনায় মনোনিবেশ করা।\n" +
                "৩. বাংলা বানানের ৫টি নিয়ম উদাহরণসহ লেখো (৫)।\n" +
                "৪. অনুচ্ছেদ (৫): ‘তারুণ্যের মেধা ও নতুন বাংলাদেশ’।\n\n" +
                "[খ] English Written (20 Marks):\n" +
                "5. Write a paragraph on 'Urbanization and Traffic Congestion in Dhaka City' (8).\n" +
                "6. Translate into English (6): ‘পরিশ্রম সৌভাগ্যের প্রসূতি। মেধা থাকা সত্ত্বেও নিয়মিত অনুশীলনের অভাবে অনেকে প্রতিযোগিতামূলক পরীক্ষায় পিছিয়ে পড়ে।’\n" +
                "7. Correct the parallelism and modifier errors in 3 sentences (6).",
            durationMinutes = 45,
            totalMarks = 40,
            sampleKeyPoints = listOf("জীবনানন্দ দাশের সুচেতনা ও শুভবোধ", "প্রমিত বাংলা বানানের নিয়ম", "Diligence is the mother of good luck"),
            isFull40MarkDuWritten = true,
            pairedMcqTestId = "du100_model_test_9"
        ),
        WrittenPromptItem(
            id = "du100_written_10",
            dateLabel = "১০০ মার্কস • টেস্ট ১০ (লিখিত ৪০)",
            categoryBn = "৪০ নম্বরের লিখিত • টেস্ট ১০",
            title = "ঢাবি ‘খ’ পূর্ণাঙ্গ মডেল টেস্ট – ১০ গ্র্যান্ড ফাইনাল (লিখিত অংশ: বাংলা ২০ + ইংরেজি ২০ = ৪০ নম্বর)",
            instructions = "সময়: ৪৫ মিনিট • পূর্ণমান: ৪০\n\n" +
                "[ক] বাংলা লিখিত (২০ নম্বর):\n" +
                "১. সপ্রসঙ্গ ব্যাখ্যা (৫): ‘রক্ত ঝরাতে পারি না তো একা, তাই লিখে যাই এ রক্ত-লেখা।’\n" +
                "২. সংক্ষিপ্ত প্রশ্ন (৫): বাংলা গদ্য ও পদ্যের আলোকে সাম্যবাদ ও অসাম্প্রদায়িক চেতনার স্বরূপ বিশ্লেষণ করো।\n" +
                "৩. অনুবাদ (৫): 'Perseverance and self-discipline are the twin pillars of academic excellence.'\n" +
                "৪. অনুচ্ছেদ (৫): ‘ঢাকা বিশ্ববিদ্যালয়ের শতবর্ষের ঐতিহ্য ও আমাদের প্রত্যাশা’।\n\n" +
                "[খ] English Written (20 Marks):\n" +
                "5. Write a comprehensive paragraph on 'Higher Education and Moral Values in the 21st Century' (8).\n" +
                "6. Translate into English (6): ‘ভুল থেকে শিক্ষা নেওয়াই প্রকৃত বুদ্ধিমানের কাজ। যে শিক্ষার্থী নিজের দুর্বলতা চিহ্নিত করে প্রতিদিন নিজেকে ছাড়িয়ে যায়, তার জয় অনিবার্য।’\n" +
                "7. Mixed Grammar Test: Prepositions, Phrasal Verbs & Error Correction (6).",
            durationMinutes = 45,
            totalMarks = 40,
            sampleKeyPoints = listOf("সাম্য ও অসাম্প্রদায়িক চেতনা", "ঢাকা বিশ্ববিদ্যালয়ের ঐতিহ্য", "৪৫ মিনিটে কাটাকাটিমুক্ত চূড়ান্ত প্রেজেন্টেশন"),
            isFull40MarkDuWritten = true,
            pairedMcqTestId = "du100_model_test_10"
        )
    )
}
