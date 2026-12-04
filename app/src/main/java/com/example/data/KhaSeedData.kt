package com.example.data

import com.example.model.DailySlotItem
import com.example.model.GoldenRule
import com.example.model.KhaSubject
import com.example.model.McqQuestion
import com.example.model.ModelTestExam
import com.example.model.RoutineDay
import com.example.model.StudyPhase
import com.example.model.WrittenPromptItem

object KhaSeedData {

    // Exact 15-Day Final Study Routine from the user's PDF (04 Dec – 18 Dec 2026)
    val fifteenDayRoutine: List<RoutineDay> = listOf(
        RoutineDay(
            dayNumber = 1,
            dateLabel = "০৪ ডিসেম্বর",
            isoDate = "2026-12-04",
            phase = StudyPhase.A_TO_Z_TOUCH,
            mainFocus = "বাংলা ২য় পত্র (ব্যাকরণ ও বিরচন — A to Z টাচ)",
            writtenAndRecent = "বাংলা ব্যাখ্যা/সারাংশ লিখন + মুখস্থ (বাগধারা, সমার্থক শব্দ)",
            practiceAndModelTest = "বাংলা ২য় পত্রের বিগত প্রশ্ন সলভ",
            linkedTestId = "test_dec04_bangla2",
            linkedWrittenPromptId = "written_dec04"
        ),
        RoutineDay(
            dayNumber = 2,
            dateLabel = "০৫ ডিসেম্বর",
            isoDate = "2026-12-05",
            phase = StudyPhase.A_TO_Z_TOUCH,
            mainFocus = "জিকে — বাংলাদেশ বিষয়াবলি (A to Z) + আন্তর্জাতিকের গুরুত্বপূর্ণ অধ্যায়",
            writtenAndRecent = "বাংলা→ইংরেজি অনুবাদ + সাম্প্রতিক (বাংলাদেশ)",
            practiceAndModelTest = "জিকে এমসিকিউ প্র্যাকটিস",
            linkedTestId = "test_dec05_gk",
            linkedWrittenPromptId = "written_dec05"
        ),
        RoutineDay(
            dayNumber = 3,
            dateLabel = "০৬ ডিসেম্বর",
            isoDate = "2026-12-06",
            phase = StudyPhase.A_TO_Z_TOUCH,
            mainFocus = "ইংরেজি ১ম পত্র (টেক্সটবুক প্যাসেজ, কবিতা ও ভোকাবুলারি — A to Z)",
            writtenAndRecent = "ইংরেজি Paragraph / Summary লিখন + সাম্প্রতিক (আন্তর্জাতিক)",
            practiceAndModelTest = "টেক্সটবুকভিত্তিক এমসিকিউ",
            linkedTestId = "test_dec06_eng1",
            linkedWrittenPromptId = "written_dec06"
        ),
        RoutineDay(
            dayNumber = 4,
            dateLabel = "০৭ ডিসেম্বর",
            isoDate = "2026-12-07",
            phase = StudyPhase.A_TO_Z_TOUCH,
            mainFocus = "সব বিষয় টাচ রিভিশন (৪–৬ তারিখের পড়া + আন্তর্জাতিকের বাকি অংশ)",
            writtenAndRecent = "ইংরেজি→বাংলা অনুবাদ + বাংলা অনুচ্ছেদ লিখন",
            practiceAndModelTest = "সাপ্তাহিক মিনি মডেল টেস্ট (১টি)",
            linkedTestId = "test_dec07_mini",
            linkedWrittenPromptId = "written_dec07"
        ),
        RoutineDay(
            dayNumber = 5,
            dateLabel = "০৮ ডিসেম্বর",
            isoDate = "2026-12-08",
            phase = StudyPhase.A_TO_Z_TOUCH,
            mainFocus = "বাংলা ১ম পত্র (গদ্য, পদ্য, সহপাঠ ও লেখক পরিচিতি — A to Z)",
            writtenAndRecent = "বাংলা ১ম পত্রের সংক্ষিপ্ত প্রশ্ন ও ব্যাখ্যা লিখন",
            practiceAndModelTest = "বাংলা ১ম পত্রের বিগত প্রশ্ন সলভ",
            linkedTestId = "test_dec08_bangla1",
            linkedWrittenPromptId = "written_dec08"
        ),
        RoutineDay(
            dayNumber = 6,
            dateLabel = "০৯ ডিসেম্বর",
            isoDate = "2026-12-09",
            phase = StudyPhase.A_TO_Z_TOUCH,
            mainFocus = "ইংরেজি ২য় পত্র (গ্রামার — A to Z টাচ)",
            writtenAndRecent = "Sentence Making ও Error Correction + Preposition/Group Verb",
            practiceAndModelTest = "ইংরেজি ২য় পত্রের বিগত প্রশ্ন সলভ",
            linkedTestId = "test_dec09_eng2",
            linkedWrittenPromptId = "written_dec09"
        ),
        RoutineDay(
            dayNumber = 7,
            dateLabel = "১০ ডিসেম্বর",
            isoDate = "2026-12-10",
            phase = StudyPhase.SUPER_REVISION,
            mainFocus = "বাংলা সুপার রিভিশন (১ম + ২য় পত্রের হাইলাইট ও দুর্বল অধ্যায়)",
            writtenAndRecent = "সময় ধরে বাংলা লিখিত অনুশীলন",
            practiceAndModelTest = "বাংলা পূর্ণাঙ্গ সাবজেক্ট টেস্ট",
            linkedTestId = "test_dec10_bangla_full",
            linkedWrittenPromptId = "written_dec10"
        ),
        RoutineDay(
            dayNumber = 8,
            dateLabel = "১১ ডিসেম্বর",
            isoDate = "2026-12-11",
            phase = StudyPhase.SUPER_REVISION,
            mainFocus = "ইংরেজি সুপার রিভিশন (১ম + ২য় পত্র একসাথে + টেক্সটবুক ভোকাবুলারি)",
            writtenAndRecent = "সময় ধরে ইংরেজি লিখিত অনুশীলন",
            practiceAndModelTest = "ইংরেজি পূর্ণাঙ্গ সাবজেক্ট টেস্ট",
            linkedTestId = "test_dec11_eng_full",
            linkedWrittenPromptId = "written_dec11"
        ),
        RoutineDay(
            dayNumber = 9,
            dateLabel = "১২ ডিসেম্বর",
            isoDate = "2026-12-12",
            phase = StudyPhase.SUPER_REVISION,
            mainFocus = "জিকে সুপার রিভিশন (বাংলাদেশ + আন্তর্জাতিক + সম্পূর্ণ সাম্প্রতিক)",
            writtenAndRecent = "উভয় ভাষার অনুবাদ ঝালাই + দুর্বল মুখস্থ আইটেম",
            practiceAndModelTest = "জিকে পূর্ণাঙ্গ সাবজেক্ট টেস্ট",
            linkedTestId = "test_dec12_gk_full",
            linkedWrittenPromptId = "written_dec12"
        ),
        RoutineDay(
            dayNumber = 10,
            dateLabel = "১৩ ডিসেম্বর",
            isoDate = "2026-12-13",
            phase = StudyPhase.MASTER_REVISION,
            mainFocus = "মাস্টার রিভিশন (দিন ১): বাংলা (১ম + ২য়) ও ভুল প্রশ্নের খাতা",
            writtenAndRecent = "১টি পূর্ণাঙ্গ লিখিত মডেল টেস্ট (সময় ধরে)",
            practiceAndModelTest = "পূর্ণাঙ্গ টাইমড মডেল টেস্ট – ১",
            linkedTestId = "test_dec13_final_1",
            linkedWrittenPromptId = "written_dec13"
        ),
        RoutineDay(
            dayNumber = 11,
            dateLabel = "১৪ ডিসেম্বর",
            isoDate = "2026-12-14",
            phase = StudyPhase.MASTER_REVISION,
            mainFocus = "মাস্টার রিভিশন (দিন ২): ইংরেজি (১ম + ২য়) ও কঠিন গ্রামার রুলস",
            writtenAndRecent = "অনুবাদ, প্যারাগ্রাফ ও সারাংশ রিভিশন",
            practiceAndModelTest = "পূর্ণাঙ্গ টাইমড মডেল টেস্ট – ২",
            linkedTestId = "test_dec14_final_2",
            linkedWrittenPromptId = "written_dec14"
        ),
        RoutineDay(
            dayNumber = 12,
            dateLabel = "১৫ ডিসেম্বর",
            isoDate = "2026-12-15",
            phase = StudyPhase.MASTER_REVISION,
            mainFocus = "মাস্টার রিভিশন (দিন ৩): জিকে (BD + INT + সাম্প্রতিক) ও দুর্বল টপিক",
            writtenAndRecent = "বাংলা ব্যাখ্যা ও ইংরেজি রাইটিং ফরম্যাট ঝালাই",
            practiceAndModelTest = "পূর্ণাঙ্গ টাইমড মডেল টেস্ট – ৩",
            linkedTestId = "test_dec15_final_3",
            linkedWrittenPromptId = "written_dec15"
        ),
        RoutineDay(
            dayNumber = 13,
            dateLabel = "১৬ ডিসেম্বর",
            isoDate = "2026-12-16",
            phase = StudyPhase.PRACTICE_BOOK,
            mainFocus = "প্র্যাকটিস বুক (পর্ব ১): বাংলা ও ইংরেজি প্র্যাকটিস বুক সলভ",
            writtenAndRecent = "সাজেশনভিত্তিক গুরুত্বপূর্ণ লিখিত টপিক রিভিশন",
            practiceAndModelTest = "পূর্ণাঙ্গ টাইমড মডেল টেস্ট – ৪",
            linkedTestId = "test_dec16_final_4",
            linkedWrittenPromptId = "written_dec16"
        ),
        RoutineDay(
            dayNumber = 14,
            dateLabel = "১৭ ডিসেম্বর",
            isoDate = "2026-12-17",
            phase = StudyPhase.PRACTICE_BOOK,
            mainFocus = "প্র্যাকটিস বুক (পর্ব ২): জিকে ও মিক্সড প্র্যাকটিস বুক সলভ",
            writtenAndRecent = "সাম্প্রতিক জিকে ফাইনাল টাচ + লিখিত টাইম ম্যানেজমেন্ট",
            practiceAndModelTest = "পূর্ণাঙ্গ টাইমড মডেল টেস্ট – ৫",
            linkedTestId = "test_dec17_final_5",
            linkedWrittenPromptId = "written_dec17"
        ),
        RoutineDay(
            dayNumber = 15,
            dateLabel = "১৮ ডিসেম্বর",
            isoDate = "2026-12-18",
            phase = StudyPhase.FINAL_REVISION,
            mainFocus = "সব বিষয় ফাইনাল রিভিশন: শুধু হাইলাইট করা পয়েন্ট ও ভুল হওয়া প্রশ্ন",
            writtenAndRecent = "লিখিত টপিকের মূল পয়েন্টগুলোতে চোখ বুলানো",
            practiceAndModelTest = "কোনো টেস্ট নয় — রাতে ৭–৮ ঘণ্টা ঘুম",
            linkedTestId = null,
            linkedWrittenPromptId = "written_dec18",
            isExamFreeDay = true
        )
    )

    // Exact 5 Daily Time Slots from Page 2 of the PDF
    val dailySlots: List<DailySlotItem> = listOf(
        DailySlotItem(
            id = "slot_morning",
            timeLabel = "সকাল",
            durationLabel = "১.৫ ঘণ্টা",
            title = "মুখস্থ ও সাম্প্রতিক",
            description = "ঘুম থেকে উঠেই Vocabulary, Appropriate Preposition, Group Verb, বাগধারা এবং সাম্প্রতিক সাধারণ জ্ঞান পড়ো।"
        ),
        DailySlotItem(
            id = "slot_midday",
            timeLabel = "সকাল থেকে দুপুর",
            durationLabel = "৫–৬ ঘণ্টা",
            title = "মূল লক্ষ্য (Main Focus)",
            description = "রুটিনের ওই দিনের নির্ধারিত মূল বিষয় সম্পূর্ণ শেষ করো।"
        ),
        DailySlotItem(
            id = "slot_afternoon",
            timeLabel = "বিকেল",
            durationLabel = "১.৫ ঘণ্টা",
            title = "লিখিত অনুশীলন",
            description = "খাতা-কলম নিয়ে হাতের লেখা দ্রুত ও পরিচ্ছন্ন রেখে অনুবাদ, প্যারাগ্রাফ বা ব্যাখ্যা লিখে প্র্যাকটিস করো।"
        ),
        DailySlotItem(
            id = "slot_evening",
            timeLabel = "সন্ধ্যা",
            durationLabel = "২ ঘণ্টা",
            title = "প্রশ্ন সলভ / মডেল টেস্ট",
            description = "ঘড়ি ধরে পরীক্ষা দাও এবং সাথে সাথেই ভুল উত্তরগুলো বিশ্লেষণ করো।"
        ),
        DailySlotItem(
            id = "slot_night",
            timeLabel = "রাত",
            durationLabel = "১.৫–২ ঘণ্টা",
            title = "কুইক রিকল",
            description = "সারাদিনের পড়া ও ভুল হওয়া প্রশ্নগুলোতে একবার চোখ বুলিয়ে ঘুমাতে যাও।"
        )
    )

    // Exact 3 Golden Rules from Page 2 of the PDF
    val goldenRules: List<GoldenRule> = listOf(
        GoldenRule(
            number = 1,
            title = "ভুল প্রশ্নের খাতা (Mistake Notebook)",
            detail = "প্র্যাকটিস বুক বা মডেল টেস্টে যে প্রশ্নগুলো ভুল হবে, সেগুলোর সঠিক উত্তর আলাদা একটি খাতায় এক লাইনে লিখে রাখো। ১৮ তারিখ শুধু এই খাতাটা পড়লেই বিশাল কাজ দেবে।"
        ),
        GoldenRule(
            number = 2,
            title = "নেগেটিভ মার্কিং হিসাব করা (-০.২৫)",
            detail = "১৩–১৭ তারিখের ৫টি পূর্ণাঙ্গ মডেল টেস্ট অবশ্যই ওএমআর (OMR) শিটে ঘড়ি ধরে দেবে এবং প্রতিটি ভুল উত্তরের জন্য ০.২৫ নম্বর কেটে নিজের আসল স্কোর যাচাই করবে।"
        ),
        GoldenRule(
            number = 3,
            title = "নতুন বই বা শিট বাদ দাও",
            detail = "এই ১৫ দিনে নতুন কোনো লেকচার শিট বা মোটা বই ধরবে না—আগে যে বইগুলো দাগিয়ে পড়েছ, শুধু সেগুলোই বারবার রিভিশন দাও।"
        )
    )

    // Curated DU Kha Unit Standard Questions across Bangla, English, and GK
    val banglaQuestions = listOf(
        McqQuestion(
            id = "bn_1",
            subject = KhaSubject.BANGLA,
            topicTag = "বাংলা ২য় পত্র • বাগধারা",
            question = "‘অরণ্যে রোদন’ বাগধারাটির সঠিক অর্থ কোনটি?",
            options = listOf("বৃথা চেষ্টা বা নিষ্ফল আবেদন", "বনে গিয়ে কান্না করা", "গভীর মনোযোগ", "অসম্ভব কল্পনা"),
            correctIndex = 0,
            explanationOneLine = "‘অরণ্যে রোদন’ বাগধারার অর্থ নিষ্ফল আবেদন বা বৃথা চেষ্টা।"
        ),
        McqQuestion(
            id = "bn_2",
            subject = KhaSubject.BANGLA,
            topicTag = "বাংলা ২য় পত্র • ধ্বনিতত্ত্ব",
            question = "বাংলা বর্ণমালায় মাত্রাহীন বর্ণ কয়টি?",
            options = listOf("৮টি", "১০টি", "১১টি", "৩২টি"),
            correctIndex = 1,
            explanationOneLine = "বাংলা বর্ণমালায় মাত্রাহীন বর্ণ ১০টি (স্বরবর্ণ ৪টি: এ, ঐ, ও, ঔ এবং ব্যঞ্জনবর্ণ ৬টি: ঙ, ঞ, ৎ, ং, ঃ, ঁ)।"
        ),
        McqQuestion(
            id = "bn_3",
            subject = KhaSubject.BANGLA,
            topicTag = "বাংলা ১ম পত্র • অপরিচিতা",
            question = "‘অপরিচিতা’ গল্পে অনুপমের মামা অনুপমের চেয়ে কত বছরের বড় ছিলেন?",
            options = listOf("প্রায় চার বছরের", "প্রায় ছয় বছরের", "প্রায় আট বছরের", "প্রায় দশ বছরের"),
            correctIndex = 1,
            explanationOneLine = "‘অপরিচিতা’ গল্পে ফল্গুর বালির মতো সংসারকে শুষে নেওয়া মামা অনুপমের চেয়ে প্রায় ছয় বছরের বড়।"
        ),
        McqQuestion(
            id = "bn_4",
            subject = KhaSubject.BANGLA,
            topicTag = "বাংলা ১ম পত্র • বিদ্রোহী",
            question = "কাজী নজরুল ইসলামের ‘বিদ্রোহী’ কবিতাটি প্রথম কোন পত্রিকায় প্রকাশিত হয়?",
            options = listOf("সওগাত", "বিজলী", "ধূমকেতু", "কল্লোল"),
            correctIndex = 1,
            explanationOneLine = "‘বিদ্রোহী’ কবিতাটি ১৯২২ সালের জানুয়ারিতে সাপ্তাহিক ‘বিজলী’ পত্রিকায় প্রথম প্রকাশিত হয়।"
        ),
        McqQuestion(
            id = "bn_5",
            subject = KhaSubject.BANGLA,
            topicTag = "বাংলা ২য় পত্র • সমাস",
            question = "‘জায়া ও পতি = দম্পতি’ — এটি কোন সমাসের উদাহরণ?",
            options = listOf("বহুব্রীহি সমাস", "দ্বন্দ্ব সমাস", "কর্মধারয় সমাস", "অব্যয়ীভাব সমাস"),
            correctIndex = 1,
            explanationOneLine = "উভয় পদের অর্থ প্রধান থাকলে দ্বন্দ্ব সমাস হয়: জায়া ও পতি = দম্পতি।"
        ),
        McqQuestion(
            id = "bn_6",
            subject = KhaSubject.BANGLA,
            topicTag = "বাংলা ১ম পত্র • সোনার তরী",
            question = "‘ঠাঁই নাই, ঠাঁই নাই—ছোটো সে তরী / আমারি সোনার ধানে গিয়েছে ভরি।’ — এখানে ‘সোনার ধান’ কিসের প্রতীক?",
            options = listOf("কৃষকের সম্পদ", "মানুষের সৃষ্টিকর্ম ও শিল্পসৃষ্টি", "নদীর স্রোত", "মহাকালের প্রতীক"),
            correctIndex = 1,
            explanationOneLine = "‘সোনার তরী’ কবিতায় সোনার ধান মানুষের আজীবনের মহৎ সৃষ্টিকর্মের প্রতীক, যা মহাকাল গ্রহণ করে কিন্তু ব্যক্তিকে নয়।"
        ),
        McqQuestion(
            id = "bn_7",
            subject = KhaSubject.BANGLA,
            topicTag = "বাংলা ২য় পত্র • বানান শুদ্ধিকরণ",
            question = "নিচের কোন বানানগুচ্ছটি সম্পূর্ণ শুদ্ধ?",
            options = listOf("মুহুর্মুহু, সান্ত্বনা, বিভীষিকা", "মুহূর্মুহু, সান্তনা, বিভীষিকা", "মুহুর্মুহূ, সান্ত্বনা, বিভিষীকা", "মূর্হুমুহু, স্বান্তনা, বিভীষিকা"),
            correctIndex = 0,
            explanationOneLine = "শুদ্ধ বানান: মুহুর্মুহু (হ্রস্ব-উ কার সবগুলোতে), সান্ত্বনা (ন+ত+ব), বিভীষিকা।"
        ),
        McqQuestion(
            id = "bn_8",
            subject = KhaSubject.BANGLA,
            topicTag = "বাংলা ১ম পত্র • সিরাজউদ্দৌলা",
            question = "‘বাংলার ভাগ্যাকাশে আজ দুর্যোগের ঘনঘটা’ — সংলাপটি কার?",
            options = listOf("সিরাজউদ্দৌলা", "মোহনলাল", "মীরমদন", "রায়দুর্লভ"),
            correctIndex = 0,
            explanationOneLine = "সিকান্দার আবু জাফরের ‘সিরাজউদ্দৌলা’ নাটকে নবাব সিরাজউদ্দৌলার বিখ্যাত উক্তি এটি।"
        )
    )

    val englishQuestions = listOf(
        McqQuestion(
            id = "en_1",
            subject = KhaSubject.ENGLISH,
            topicTag = "English 2nd • Preposition",
            question = "Choose the correct preposition: 'The committee consists ___ ten members, and morale consists ___ integrity.'",
            options = listOf("of, in", "in, of", "with, by", "of, with"),
            correctIndex = 0,
            explanationOneLine = "Consist of = গঠিত হওয়া (members); Consist in = নিহিত থাকা (abstract quality/integrity)।"
        ),
        McqQuestion(
            id = "en_2",
            subject = KhaSubject.ENGLISH,
            topicTag = "English 1st • Nelson Mandela (Textbook)",
            question = "In the EFT textbook passage on Nelson Mandela, the word 'emancipation' is closest in meaning to:",
            options = listOf("Imprisonment", "Liberation from restriction", "Reconciliation", "Segregation"),
            correctIndex = 1,
            explanationOneLine = "Emancipation অর্থ মুক্তি বা বন্ধনহীনতা (liberation from political or social restriction)।"
        ),
        McqQuestion(
            id = "en_3",
            subject = KhaSubject.ENGLISH,
            topicTag = "English 2nd • Right Form of Verbs",
            question = "It is high time we ___ our study habits for the final DU admission exam.",
            options = listOf("change", "changed", "have changed", "will change"),
            correctIndex = 1,
            explanationOneLine = "'It is time / It is high time + subject' থাকলে পরের verb-টি Past Indefinite (changed) হয়।"
        ),
        McqQuestion(
            id = "en_4",
            subject = KhaSubject.ENGLISH,
            topicTag = "English 1st • Dreams (Poem)",
            question = "In Langston Hughes' poem 'Dreams', life without dreams is compared to a:",
            options = listOf("broken-winged bird and barren field", "sinking ship in a storm", "wilted flower in autumn", "river without water"),
            correctIndex = 0,
            explanationOneLine = "Langston Hughes স্বপ্নহীন জীবনকে 'broken-winged bird' ও 'barren field frozen with snow'-এর সাথে তুলনা করেছেন।"
        ),
        McqQuestion(
            id = "en_5",
            subject = KhaSubject.ENGLISH,
            topicTag = "English 2nd • Group Verbs",
            question = "The fire brigade managed to ___ the fire after two hours.",
            options = listOf("put off", "put out", "put up with", "put down"),
            correctIndex = 1,
            explanationOneLine = "Put out = আগুন নেভানো (extinguish); Put off = স্থগিত করা (postpone)।"
        ),
        McqQuestion(
            id = "en_6",
            subject = KhaSubject.ENGLISH,
            topicTag = "English 2nd • Conditional Sentences",
            question = "Had I known about the negative marking earlier, I ___ random bubbles on the OMR sheet.",
            options = listOf("would not fill", "would not have filled", "will not fill", "did not fill"),
            correctIndex = 1,
            explanationOneLine = "3rd Conditional: 'Had + Subject + V3' থাকলে ফলাফলে 'would/could/might + have + V3' বসে।"
        ),
        McqQuestion(
            id = "en_7",
            subject = KhaSubject.ENGLISH,
            topicTag = "English 1st • Vocabulary",
            question = "What is the antonym of the word 'Ephemeral'?",
            options = listOf("Transient", "Perpetual", "Fragile", "Fleeting"),
            correctIndex = 1,
            explanationOneLine = "Ephemeral অর্থ ক্ষণস্থায়ী (fleeting/transient); এর বিপরীত শব্দ Perpetual বা Eternal (চিরস্থায়ী)।"
        ),
        McqQuestion(
            id = "en_8",
            subject = KhaSubject.ENGLISH,
            topicTag = "English 2nd • Subject-Verb Agreement",
            question = "Neither the teacher nor the students ___ present in the seminar yesterday.",
            options = listOf("was", "were", "is", "has been"),
            correctIndex = 1,
            explanationOneLine = "Neither...nor দ্বারা যুক্ত থাকলে কাছের subject (the students - plural) অনুযায়ী verb (were) বসে।"
        )
    )

    val gkQuestions = listOf(
        McqQuestion(
            id = "gk_1",
            subject = KhaSubject.GK,
            topicTag = "বাংলাদেশ বিষয়াবলি • ঢাকা বিশ্ববিদ্যালয় ও ভাষা আন্দোলন",
            question = "ঢাকা বিশ্ববিদ্যালয় কত সালে প্রতিষ্ঠিত হয় এবং এর প্রথম উপাচার্য কে ছিলেন?",
            options = listOf("১৯২১ সালে, স্যার পি. জে. হার্টগ", "১৯২০ সালে, ড. রমেশচন্দ্র মজুমদার", "১৯২১ সালে, স্যার এ. এফ. রহমান", "১৯১৯ সালে, লর্ড কার্জন"),
            correctIndex = 0,
            explanationOneLine = "১৯২১ সালের ১ জুলাই ঢাকা বিশ্ববিদ্যালয় প্রতিষ্ঠিত হয়; প্রথম উপাচার্য ছিলেন স্যার ফিলিপ জোসেফ হার্টগ।"
        ),
        McqQuestion(
            id = "gk_2",
            subject = KhaSubject.GK,
            topicTag = "বাংলাদেশ বিষয়াবলি • সংবিধান",
            question = "বাংলাদেশের সংবিধানের কোন অনুচ্ছেদে ‘আইনের দৃষ্টিতে সমতা’ নিশ্চিত করা হয়েছে?",
            options = listOf("২৬ নং অনুচ্ছেদ", "২৭ নং অনুচ্ছেদ", "২৮ নং অনুচ্ছেদ", "৩২ নং অনুচ্ছেদ"),
            correctIndex = 1,
            explanationOneLine = "সংবিধানের ২৭ নং অনুচ্ছেদে বলা হয়েছে: সকল নাগরিক আইনের দৃষ্টিতে সমান এবং আইনের সমান আশ্রয় লাভের অধিকারী।"
        ),
        McqQuestion(
            id = "gk_3",
            subject = KhaSubject.GK,
            topicTag = "বাংলাদেশ বিষয়াবলি • মুক্তিযুদ্ধ ১৯৭১",
            question = "মুক্তিযুদ্ধের সময় ঢাকা শহর কোন সেক্টরের অধীনে ছিল?",
            options = listOf("১ নং সেক্টর", "২ নং সেক্টর", "৩ নং সেক্টর", "১১ নং সেক্টর"),
            correctIndex = 1,
            explanationOneLine = "মুক্তিযুদ্ধে ঢাকা, কুমিল্লা, নোয়াখালী ও ফরিদপুরের অংশ ২ নং সেক্টরের অধীনে ছিল (সেক্টর কমান্ডার: খালেদ মোশাররফ ও এ.টি.এম. হায়দার)।"
        ),
        McqQuestion(
            id = "gk_4",
            subject = KhaSubject.GK,
            topicTag = "আন্তর্জাতিক বিষয়াবলি • জাতিসংঘ ও সংস্থা",
            question = "আন্তর্জাতিক বিচার আদালত (ICJ)-এর সদর দপ্তর কোথায় অবস্থিত?",
            options = listOf("জেনেভা, সুইজারল্যান্ড", "দ্য হেগ, নেদারল্যান্ডস", "নিউইয়র্ক, যুক্তরাষ্ট্র", "ভিয়েনা, অস্ট্রিয়া"),
            correctIndex = 1,
            explanationOneLine = "জাতিসংঘের প্রধান বিচারিক অঙ্গ ICJ-এর সদর দপ্তর নেদারল্যান্ডসের দ্য হেগ (The Hague) শহরের পিস প্যালেসে।"
        ),
        McqQuestion(
            id = "gk_5",
            subject = KhaSubject.GK,
            topicTag = "আন্তর্জাতিক বিষয়াবলি • প্রণালি ও ভূগোল",
            question = "লোহিত সাগর ও এডেন উপসাগরকে যুক্ত করেছে কোন প্রণালি?",
            options = listOf("হরমুজ প্রণালি", "বাব-এল-মান্দেব প্রণালি", "জিব্রাল্টার প্রণালি", "মালাক্কা প্রণালি"),
            correctIndex = 1,
            explanationOneLine = "বাব-এল-মান্দেব প্রণালি লোহিত সাগর ও এডেন উপসাগরকে (ভারত মহাসাগর) যুক্ত করেছে এবং এশিয়াকে আফ্রিকা থেকে পৃথক করেছে।"
        ),
        McqQuestion(
            id = "gk_6",
            subject = KhaSubject.GK,
            topicTag = "বাংলাদেশ বিষয়াবলি • অর্থনীতি ও ভৌগোলিক নির্দেশক (GI)",
            question = "বাংলাদেশের প্রথম ভৌগোলিক নির্দেশক (GI) পণ্য কোনটি?",
            options = listOf("ইলিশ মাছ", "জামদানি শাড়ি", "ক্ষীরশাপাতি আম", "টাঙ্গাইল শাড়ি"),
            correctIndex = 1,
            explanationOneLine = "২০১৬ সালে জামদানি শাড়ি বাংলাদেশের প্রথম ভৌগোলিক নির্দেশক (GI) পণ্যের স্বীকৃতি পায়।"
        ),
        McqQuestion(
            id = "gk_7",
            subject = KhaSubject.GK,
            topicTag = "সাম্প্রতিক ও আন্তর্জাতিক • জলবায়ু ও পরিবেশ",
            question = "গ্রিনহাউস গ্যাস নিঃসরণ হ্রাস সংক্রান্ত ঐতিহাসিক ‘প্যারিস জলবায়ু চুক্তি’ কত সালে স্বাক্ষরিত হয়?",
            options = listOf("২০১৪ সালে", "২০১৫ সালে", "২০১৮ সালে", "২০২০ সালে"),
            correctIndex = 1,
            explanationOneLine = "২০১৫ সালের ডিসেম্বরে COP21 সম্মেলনে প্যারিস জলবায়ু চুক্তি গৃহীত হয়।"
        ),
        McqQuestion(
            id = "gk_8",
            subject = KhaSubject.GK,
            topicTag = "বাংলাদেশ বিষয়াবলি • নদ-নদী ও ভৌগোলিক অবস্থান",
            question = "পদ্মা ও যমুনা নদী কোথায় মিলিত হয়েছে?",
            options = listOf("চাঁদপুর", "গোয়ালন্দ", "ভৈরব বাজার", "মোহনগঞ্জ"),
            correctIndex = 1,
            explanationOneLine = "পদ্মা ও যমুনা রাজবাড়ীর গোয়ালন্দে মিলিত হয়েছে, আর পদ্মা ও মেঘনা চাঁদপুরে মিলিত হয়েছে।"
        )
    )

    // Pre-built Model Tests matching the 15-Day Routine PDF
    val defaultModelTests: List<ModelTestExam> = listOf(
        ModelTestExam(
            id = "test_dec04_bangla2",
            title = "০৪ ডিসেম্বর: বাংলা ২য় পত্র বিগত প্রশ্ন সলভ",
            subtitle = "ব্যাকরণ ও বিরচন — A to Z টাচ • নেগেটিভ মার্কিং -০.২৫",
            linkedDateLabel = "০৪ ডিসেম্বর",
            subject = KhaSubject.BANGLA,
            durationMinutes = 10,
            cutMarkEstimate = 5.5,
            questions = banglaQuestions
        ),
        ModelTestExam(
            id = "test_dec05_gk",
            title = "০৫ ডিসেম্বর: জিকে এমসিকিউ প্র্যাকটিস",
            subtitle = "বাংলাদেশ বিষয়াবলি + আন্তর্জাতিকের গুরুত্বপূর্ণ অধ্যায়",
            linkedDateLabel = "০৫ ডিসেম্বর",
            subject = KhaSubject.GK,
            durationMinutes = 10,
            cutMarkEstimate = 5.5,
            questions = gkQuestions
        ),
        ModelTestExam(
            id = "test_dec06_eng1",
            title = "০৬ ডিসেম্বর: ইংরেজি ১ম পত্র টেক্সটবুক এমসিকিউ",
            subtitle = "টেক্সটবুক প্যাসেজ, কবিতা ও ভোকাবুলারি — A to Z",
            linkedDateLabel = "০৬ ডিসেম্বর",
            subject = KhaSubject.ENGLISH,
            durationMinutes = 10,
            cutMarkEstimate = 5.5,
            questions = englishQuestions
        ),
        ModelTestExam(
            id = "test_dec07_mini",
            title = "০৭ ডিসেম্বর: সাপ্তাহিক মিনি মডেল টেস্ট – ১",
            subtitle = "৪–৬ তারিখের পড়া + আন্তর্জাতিকের বাকি অংশ",
            linkedDateLabel = "০৭ ডিসেম্বর",
            subject = KhaSubject.MIXED,
            durationMinutes = 15,
            cutMarkEstimate = 8.5,
            questions = banglaQuestions.take(4) + englishQuestions.take(4) + gkQuestions.take(4)
        ),
        ModelTestExam(
            id = "test_dec08_bangla1",
            title = "০৮ ডিসেম্বর: বাংলা ১ম পত্র বিগত প্রশ্ন সলভ",
            subtitle = "গদ্য, পদ্য, সহপাঠ ও লেখক পরিচিতি — A to Z",
            linkedDateLabel = "০৮ ডিসেম্বর",
            subject = KhaSubject.BANGLA,
            durationMinutes = 10,
            cutMarkEstimate = 5.5,
            questions = banglaQuestions.reversed()
        ),
        ModelTestExam(
            id = "test_dec09_eng2",
            title = "০৯ ডিসেম্বর: ইংরেজি ২য় পত্র গ্রামার সলভ",
            subtitle = "গ্রামার — A to Z টাচ • Preposition & Group Verb",
            linkedDateLabel = "০৯ ডিসেম্বর",
            subject = KhaSubject.ENGLISH,
            durationMinutes = 10,
            cutMarkEstimate = 5.5,
            questions = englishQuestions.reversed()
        ),
        ModelTestExam(
            id = "test_dec10_bangla_full",
            title = "১০ ডিসেম্বর: বাংলা পূর্ণাঙ্গ সাবজেক্ট টেস্ট",
            subtitle = "বাংলা সুপার রিভিশন (১ম + ২য় পত্র একসাথে)",
            linkedDateLabel = "১০ ডিসেম্বর",
            subject = KhaSubject.BANGLA,
            durationMinutes = 12,
            cutMarkEstimate = 6.0,
            questions = banglaQuestions
        ),
        ModelTestExam(
            id = "test_dec11_eng_full",
            title = "১১ ডিসেম্বর: ইংরেজি পূর্ণাঙ্গ সাবজেক্ট টেস্ট",
            subtitle = "ইংরেজি সুপার রিভিশন (১ম + ২য় পত্র + ভোকাবুলারি)",
            linkedDateLabel = "১১ ডিসেম্বর",
            subject = KhaSubject.ENGLISH,
            durationMinutes = 12,
            cutMarkEstimate = 6.0,
            questions = englishQuestions
        ),
        ModelTestExam(
            id = "test_dec12_gk_full",
            title = "১২ ডিসেম্বর: জিকে পূর্ণাঙ্গ সাবজেক্ট টেস্ট",
            subtitle = "জিকে সুপার রিভিশন (বাংলাদেশ + আন্তর্জাতিক + সাম্প্রতিক)",
            linkedDateLabel = "১২ ডিসেম্বর",
            subject = KhaSubject.GK,
            durationMinutes = 12,
            cutMarkEstimate = 6.0,
            questions = gkQuestions
        ),
        ModelTestExam(
            id = "test_dec13_final_1",
            title = "১৩ ডিসেম্বর: পূর্ণাঙ্গ টাইমড মডেল টেস্ট – ১",
            subtitle = "মাস্টার রিভিশন দিন ১ • OMR শিট ও -০.২৫ নেগেটিভ মার্কিং",
            linkedDateLabel = "১৩ ডিসেম্বর",
            subject = KhaSubject.MIXED,
            durationMinutes = 25,
            cutMarkEstimate = 16.5,
            questions = banglaQuestions + englishQuestions + gkQuestions
        ),
        ModelTestExam(
            id = "test_dec14_final_2",
            title = "১৪ ডিসেম্বর: পূর্ণাঙ্গ টাইমড মডেল টেস্ট – ২",
            subtitle = "মাস্টার রিভিশন দিন ২ • বাংলা + ইংরেজি + জিকে কম্বাইন্ড",
            linkedDateLabel = "১৪ ডিসেম্বর",
            subject = KhaSubject.MIXED,
            durationMinutes = 25,
            cutMarkEstimate = 16.5,
            questions = (banglaQuestions.reversed() + englishQuestions + gkQuestions.reversed())
        ),
        ModelTestExam(
            id = "test_dec15_final_3",
            title = "১৫ ডিসেম্বর: পূর্ণাঙ্গ টাইমড মডেল টেস্ট – ৩",
            subtitle = "মাস্টার রিভিশন দিন ৩ • OMR স্ট্যান্ডার্ড পরীক্ষা",
            linkedDateLabel = "১৫ ডিসেম্বর",
            subject = KhaSubject.MIXED,
            durationMinutes = 25,
            cutMarkEstimate = 16.5,
            questions = (banglaQuestions + englishQuestions.reversed() + gkQuestions)
        ),
        ModelTestExam(
            id = "test_dec16_final_4",
            title = "১৬ ডিসেম্বর: পূর্ণাঙ্গ টাইমড মডেল টেস্ট – ৪",
            subtitle = "প্র্যাকটিস বুক পর্ব ১ • ফাইনাল স্ট্যান্ডার্ড OMR টেস্ট",
            linkedDateLabel = "১৬ ডিসেম্বর",
            subject = KhaSubject.MIXED,
            durationMinutes = 25,
            cutMarkEstimate = 17.0,
            questions = (englishQuestions + banglaQuestions + gkQuestions)
        ),
        ModelTestExam(
            id = "test_dec17_final_5",
            title = "১৭ ডিসেম্বর: পূর্ণাঙ্গ টাইমড মডেল টেস্ট – ৫",
            subtitle = "প্র্যাকটিস বুক পর্ব ২ • চূড়ান্ত প্রস্তুতি যাচাই OMR টেস্ট",
            linkedDateLabel = "১৭ ডিসেম্বর",
            subject = KhaSubject.MIXED,
            durationMinutes = 25,
            cutMarkEstimate = 17.0,
            questions = (gkQuestions + banglaQuestions + englishQuestions)
        )
    )

    // Written Prompts mapped to all 15 days of the routine PDF
    val writtenPrompts: List<WrittenPromptItem> = listOf(
        WrittenPromptItem(
            id = "written_dec04",
            dateLabel = "০৪ ডিসেম্বর",
            categoryBn = "বাংলা ব্যাখ্যা ও সারাংশ",
            title = "সারাংশ ও সপ্রসঙ্গ ব্যাখ্যা লিখন (বাংলা ২য় পত্র)",
            instructions = "নিচের পঙক্তিটির সপ্রসঙ্গ ব্যাখ্যা লেখো (৫ নম্বর):\n“নদীর এপার কহে ছাড়িয়া নিশ্বাস, ওপারেতে সর্বসুখ আমার বিশ্বাস।”\nঅথবা ৪–৫ বাক্যে একটি আদর্শ সারাংশ লেখো।",
            durationMinutes = 15,
            totalMarks = 10,
            sampleKeyPoints = listOf("উৎস ও প্রসঙ্গ উল্লেখ", "মানুষের চিরন্তন অতৃপ্তিবোধ বিশ্লেষণ", "প্রমিত বানান ও সংক্ষিপ্ত বাক্য গঠন")
        ),
        WrittenPromptItem(
            id = "written_dec05",
            dateLabel = "০৫ ডিসেম্বর",
            categoryBn = "বাংলা → ইংরেজি অনুবাদ",
            title = "Bangla to English Translation + সাম্প্রতিক নোট",
            instructions = "Translate the following passage into standard English:\n“শিক্ষা জাতির মেরুদণ্ড। কিন্তু কেবল সার্টিফিকেট অর্জনই প্রকৃত শিক্ষা নয়। যে শিক্ষা মানুষকে দেশপ্রেমিক, মানবিক ও নৈতিক মূল্যবোধসম্পন্ন করে গড়ে তোলে, সেটাই আসল শিক্ষা। ঢাকা বিশ্ববিদ্যালয় প্রতিষ্ঠালগ্ন থেকেই এ দেশের মুক্তবুদ্ধি চর্চার সূতিকাগার।”",
            durationMinutes = 15,
            totalMarks = 10,
            sampleKeyPoints = listOf("Backbone of a nation / True education", "Patriotic, humane, and morally upright", "Cradle of free thought since its inception")
        ),
        WrittenPromptItem(
            id = "written_dec06",
            dateLabel = "০৬ ডিসেম্বর",
            categoryBn = "English Paragraph / Summary",
            title = "EFT Textbook Summary & Thematic Paragraph",
            instructions = "Write a concise paragraph (within 120 words) on 'The Role of Youth in Nation Building' OR summarize the core theme of Nelson Mandela's struggle against Apartheid from your EFT textbook.",
            durationMinutes = 20,
            totalMarks = 10,
            sampleKeyPoints = listOf("Clear Topic Sentence", "3 supporting arguments with transitions", "Concluding synthesis without repetition")
        ),
        WrittenPromptItem(
            id = "written_dec07",
            dateLabel = "০৭ ডিসেম্বর",
            categoryBn = "ইংরেজি → বাংলা অনুবাদ",
            title = "English to Bangla Translation ও বাংলা অনুচ্ছেদ",
            instructions = "নিচের অনুচ্ছেদটি প্রাঞ্জল বাংলায় অনুবাদ করো:\n“Perseverance is the key to success in any competitive examination. Those who lose heart after temporary setbacks can never reach the pinnacle of glory. Every mistake in a mock test is an opportunity to refine your preparation.”",
            durationMinutes = 15,
            totalMarks = 10,
            sampleKeyPoints = listOf("অধ্যবসায়ই সাফল্যের চাবিকাঠি", "সাময়িক ব্যর্থতায় মনোবল না হারানো", "প্রতিটি ভুলই প্রস্তুতি শাণিত করার সুযোগ")
        ),
        WrittenPromptItem(
            id = "written_dec08",
            dateLabel = "০৮ ডিসেম্বর",
            categoryBn = "বাংলা ১ম পত্র লিখিত",
            title = "বাংলা ১ম পত্রের সংক্ষিপ্ত প্রশ্ন ও গদ্য/পদ্য ব্যাখ্যা",
            instructions = "১. ‘অপরিচিতা’ গল্পে কল্যাণী কেন বিয়ে না করার সিদ্ধান্তে অটল ছিল? (৫)\n২. ‘বিদ্রোহী’ কবিতায় কবি নিজেকে ‘মহা-বিদ্রোহী রণ-ক্লান্ত’ বলেছেন কেন? (৫)",
            durationMinutes = 20,
            totalMarks = 10,
            sampleKeyPoints = listOf("আত্মমর্যাদাবোধ ও দেশমাতৃকার সেবায় ব্রতী হওয়া", "শোষণ-বঞ্চনা ও অন্যায়ের অবসান হলেই বিদ্রোহী শান্ত হবেন")
        ),
        WrittenPromptItem(
            id = "written_dec09",
            dateLabel = "০৯ ডিসেম্বর",
            categoryBn = "Sentence Making & Error Correction",
            title = "Sentence Making, Error Correction & Group Verbs",
            instructions = "1. Make meaningful academic sentences with: (a) Look down upon (b) Abide by (c) Call off.\n2. Correct the following sentences:\n(a) One of my friend are preparing for DU Kha unit.\n(b) He insisted me to go there.",
            durationMinutes = 15,
            totalMarks = 10,
            sampleKeyPoints = listOf("One of my friends is...", "He insisted on my going there", "Contextual use of phrasal verbs")
        ),
        WrittenPromptItem(
            id = "written_dec10",
            dateLabel = "১০ ডিসেম্বর",
            categoryBn = "বাংলা পূর্ণাঙ্গ লিখিত",
            title = "সময় ধরে বাংলা লিখিত অনুশীলন (২০ নম্বর মডেল)",
            instructions = "১. অনুচ্ছেদ লেখো: ‘মাতৃভাষা ও একুশের চেতনা’ (১০)\n২. সংক্ষিপ্ত উত্তর দাও: ‘সোনার তরী’ কবিতায় নিঃসঙ্গ কৃষকের হাহাকারের স্বরূপ বিশ্লেষণ করো। (১০)",
            durationMinutes = 25,
            totalMarks = 20,
            sampleKeyPoints = listOf("ভাষা আন্দোলনের ঐতিহাসিক তাৎপর্য", "ব্যক্তিজীবনের নশ্বরতা বনাম শিল্পের অবিনশ্বরতা")
        ),
        WrittenPromptItem(
            id = "written_dec11",
            dateLabel = "১১ ডিসেম্বর",
            categoryBn = "ইংরেজি পূর্ণাঙ্গ লিখিত",
            title = "সময় ধরে ইংরেজি লিখিত অনুশীলন (২০ নম্বর মডেল)",
            instructions = "1. Write a short analytical paragraph on 'Climate Change and Bangladesh' (10).\n2. Translate into English: 'সময়ের এক ফোঁড়, অসময়ের দশ ফোঁড়। যারা সময়ের সঠিক ব্যবহার করে, সাফল্য তাদেরই পদচুম্বন করে।' (5)\n3. Fill in with appropriate prepositions & explain usage (5).",
            durationMinutes = 25,
            totalMarks = 20,
            sampleKeyPoints = listOf("A stitch in time saves nine", "grammatical accuracy & academic vocabulary")
        ),
        WrittenPromptItem(
            id = "written_dec13",
            dateLabel = "১৩–১৮ ডিসেম্বর",
            categoryBn = "পূর্ণাঙ্গ লিখিত মডেল টেস্ট",
            title = "ঢাবি ‘খ’ ইউনিট পূর্ণাঙ্গ লিখিত মডেল টেস্ট (বাংলা + ইংরেজি)",
            instructions = "ঘড়ি ধরে ৪০ নম্বরের আদলে সংক্ষিপ্ত পূর্ণাঙ্গ লিখিত পরীক্ষা দাও:\n১. বাংলা অনুচ্ছেদ: ‘জুলাই-পরবর্তী তারুণ্য ও দেশগঠন’\n২. English Translation & Paragraph: 'Artificial Intelligence in Education'\n৩. Grammar Error Correction & বাংলা গদ্য-পদ্যের সপ্রসঙ্গ ব্যাখ্যা।",
            durationMinutes = 35,
            totalMarks = 40,
            sampleKeyPoints = listOf("সময় বিভাজন (বাংলা ২০ মিনিট + ইংরেজি ২৫ মিনিট)", "কাটাকাটিমুক্ত পরিচ্ছন্ন উপস্থাপনা", "মূল পয়েন্ট হাইলাইট করা")
        )
    )
}
