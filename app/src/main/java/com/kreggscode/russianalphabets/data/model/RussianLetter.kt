package com.kreggscode.russianalphabets.data.model

data class RussianLetter(
    val uppercase: String,
    val lowercase: String,
    val name: String,
    val pronunciation: String,
    val englishSound: String,
    val example: String,
    val exampleTranslation: String
)

val russianAlphabet = listOf(
    RussianLetter("А", "а", "А", "ah", "a in father", "Анна", "Anna"),
    RussianLetter("Б", "б", "Бэ", "beh", "b in book", "Брат", "Brother"),
    RussianLetter("В", "в", "Вэ", "veh", "v in voice", "Вода", "Water"),
    RussianLetter("Г", "г", "Гэ", "geh", "g in go", "Город", "City"),
    RussianLetter("Д", "д", "Дэ", "deh", "d in dog", "Дом", "House"),
    RussianLetter("Е", "е", "Е", "yeh", "ye in yes", "Есть", "To eat"),
    RussianLetter("Ё", "ё", "Ё", "yo", "yo in yolk", "Ёлка", "Christmas tree"),
    RussianLetter("Ж", "ж", "Жэ", "zheh", "s in pleasure", "Жизнь", "Life"),
    RussianLetter("З", "з", "Зэ", "zeh", "z in zoo", "Зима", "Winter"),
    RussianLetter("И", "и", "И", "ee", "ee in see", "Игра", "Game"),
    RussianLetter("Й", "й", "И краткое", "ee kratkoye", "y in boy", "Мой", "My"),
    RussianLetter("К", "к", "Ка", "kah", "k in kite", "Кот", "Cat"),
    RussianLetter("Л", "л", "Эль", "el", "l in lamp", "Луна", "Moon"),
    RussianLetter("М", "м", "Эм", "em", "m in mother", "Мама", "Mom"),
    RussianLetter("Н", "н", "Эн", "en", "n in no", "Ночь", "Night"),
    RussianLetter("О", "о", "О", "oh", "o in more", "Окно", "Window"),
    RussianLetter("П", "п", "Пэ", "peh", "p in pen", "Папа", "Dad"),
    RussianLetter("Р", "р", "Эр", "er", "r in roll", "Рука", "Hand"),
    RussianLetter("С", "с", "Эс", "es", "s in sun", "Солнце", "Sun"),
    RussianLetter("Т", "т", "Тэ", "teh", "t in top", "Там", "There"),
    RussianLetter("У", "у", "У", "oo", "oo in moon", "Утро", "Morning"),
    RussianLetter("Ф", "ф", "Эф", "ef", "f in fish", "Фото", "Photo"),
    RussianLetter("Х", "х", "Ха", "hah", "h in loch", "Хлеб", "Bread"),
    RussianLetter("Ц", "ц", "Цэ", "tseh", "ts in cats", "Цветок", "Flower"),
    RussianLetter("Ч", "ч", "Че", "cheh", "ch in church", "Час", "Hour"),
    RussianLetter("Ш", "ш", "Ша", "shah", "sh in shop", "Школа", "School"),
    RussianLetter("Щ", "щ", "Ща", "shcha", "shch in fresh cheese", "Щи", "Cabbage soup"),
    RussianLetter("Ъ", "ъ", "Твёрдый знак", "tvyordiy znak", "hard sign", "Объект", "Object"),
    RussianLetter("Ы", "ы", "Ы", "ih", "i in bit", "Мы", "We"),
    RussianLetter("Ь", "ь", "Мягкий знак", "myagkiy znak", "soft sign", "Мать", "Mother"),
    RussianLetter("Э", "э", "Э", "eh", "e in met", "Это", "This"),
    RussianLetter("Ю", "ю", "Ю", "yoo", "u in use", "Юг", "South"),
    RussianLetter("Я", "я", "Я", "yah", "ya in yard", "Яблоко", "Apple")
)
