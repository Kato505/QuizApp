package com.example.quiz

object localDataClass {
    val questions = mutableListOf<dataclass>(
        dataclass("Which one is Rohan's gmail id?",
            listOf("DevilRohan@gmail.com","dibyhmind@gmail.com","cibyhmind@gmail.com","Activitymain@gmail.com"),
            0
            ),
                dataclass(
                "Which one is the capital of France?",
        listOf("London","Berlin","Paris","Madrid"),
        2
    ),
    dataclass(
    "Which planet is known as the Red Planet?",
    listOf("Earth","Mars","Jupiter","Venus"),
    1
    ),
    dataclass(
    "Which language is used for Android development?",
    listOf("Python","Kotlin","Swift","C#"),
    1
    ),
    dataclass(
    "What is the largest ocean in the world?",
    listOf("Atlantic Ocean","Indian Ocean","Arctic Ocean","Pacific Ocean"),
    3
    ),
    dataclass(
    "Which company developed the iPhone?",
    listOf("Google","Samsung","Apple","Nokia"),
    2
    ),
    dataclass(
    "Who wrote the play 'Romeo and Juliet'?",
    listOf("Charles Dickens","William Shakespeare","Leo Tolstoy","Mark Twain"),
    1
    ),
    dataclass(
    "What is the boiling point of water at sea level?",
    listOf("100°C","90°C","120°C","80°C"),
    0
    ),
    dataclass(
    "Which gas do plants absorb during photosynthesis?",
    listOf("Oxygen","Carbon Dioxide","Nitrogen","Hydrogen"),
    1
    ),
    dataclass(
    "Which is the smallest prime number?",
    listOf("0","1","2","3"),
    2
    )
    )


}