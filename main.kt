import java.util.Scanner
import kotlin.math.floor

fun main() {
    println("Welcome to the AP English Language Assistant! I'm not associated with CollegeBoard, however, I can still provide you help for the rigorous course nonetheless.")

    val input: Scanner = Scanner(System.`in`)

    //println("Test number ${askForNumber(input, "hi ")}")

    while (true) {
        println("Tell me: what do you need help with? Here's a list of things you can ask me:")
        println(
            """
  1. What's the course like in general?
  2. Help me on a particular skill
  3. Calculate my AP Exam Score
  4. List credits
  5. Leave
          """.trimMargin()
        )

        val option = askForNumber(input, "Enter the number corresponding to the question you wanna ask: ")
        println()

        if (option == 1.0) {
            giveCourseDescription()
        } else if (option == 2.0) {
            helpWithSkill(input)
        } else if (option == 3.0) {
            calculateScore(input)
        } else if (option == 4.0) {
            listCredits()
        } else if (option == 5.0) {
            break
        } else {
            println("Option is invalid. Please enter a whole number from 1 to 5.")
        }
    }

    input.close()
    println("Thanks for talking with me; have a nice day!")
}

fun giveCourseDescription() {
    println("""
        |AP English Language and Composition (or AP English Lang for short) is a course that offers high-school students the opportunity to take college-level English.
        |It mainly focuses on how a text (a medium that communicates ideas such as a book or speech) is communicated.
        |Argumentative writing is at the centerpiece of AP English Language and Composition, so it should be expected that you'll come up with some sort of stance on a topic and defend it using various techniques of the English language.
        |
        |Beware that this class is not an easy feat for many.
        |It's often ranked as one of the hardest AP courses you can take, and as such, study and practice are crucial to doing well in the class and on the official exam.
        |
        |Here's a breakdown of what the exam looks like:
        |- A multiple choice section with 45 questions and a 1 hour time limit
        |- A free response section with 3 prompts that expect high quality essays written to each and a 2 hour and 15 minute time limit to do all three of them
        |
        |Sounds tough huh?
        |But don't fret; with practice and a willingness to learn (especially from your mistakes), you can certainly get a better chance at doing well on the exam, and at the very least, you'll certainly improve your English.
        |Good luck!
        |
        |More info can be found on CollegeBoard's course description on AP English Language and Composition: https://apcentral.collegeboard.org/courses/ap-english-language-and-composition
        |
    """.trimMargin())
}

fun helpWithSkill(input: Scanner) {
    println("I've got some tips that could be useful to you while taking AP English Lang and its exam")

    println("""
        Here's a list of things I can help you with:
        1. *fast* essay writing
        2. rhetorical analysis writing
        3. argumentative or synthesis writing
        4. multiple choice section of the exam
        5. resources that you can use
    """.trimIndent())

    var option: Double
    while (true) {
        option = askForNumber(input, "Enter the number corresponding to the option you want to select: ")

        if (option in 1.0..5.0 && option == floor(option)) {
            println()
            break
        }

        println("The number entered must be a whole number from 1 to 5.")
    }

    if (option == 1.0) {
        println("""It makes perfectly good sense for speed to be of concern due to the small time window you're given to write 3 full essays.
            |In such case, I recommend just practicing getting your ideas/argument out there via paper and pen. 
            |Practice is a reliable means of not only improving your writing but writing faster as well.
            |It also may be a good idea to practice using the prompts listed by CollegeBoard from past exams: https://apstudents.collegeboard.org/courses/ap-english-language-and-composition/free-response-questions-by-year
            """.trimMargin())
    } else if (option == 2.0) {
        println("""Rhetorical analysis prompts ask you to read a text and ask you on the rhetorical strategies.
            |It will be useful to learn common rhetorical strategies authors use to communicate their argument.
            |Many of these rhetorical strategies have their own:
            |   - name
            |   - definition
            |   - the purpose(s) they serve in helping to make an argument successful
            |You can then use knowledge of some commonly established strategies to look for them in a passage
            |and write a rhetorical analysis describing those strategies.
            |
            |Sample prompts can be found here: https://apstudents.collegeboard.org/courses/ap-english-language-and-composition/free-response-questions-by-year
        """.trimMargin())
    } else if (option == 3.0) {
        println("""Argumentative and synthesis prompts are where you get to craft your own argument in answering each prompt.
            |Practice is key to being successful in answering these prompts.
            |Good reasoning and organization are also crucial for success in answering the prompts.
            |
            |For the synthesis prompt specifically, it's important to be able to read and understand information from at least three sources as it's required to use and cite info from at least three sources in order to score well.
            |
            |Here are some useful resources you can use:
            |   - Sample prompts for practice: https://apstudents.collegeboard.org/courses/ap-english-language-and-composition/free-response-questions-by-year
            |   - Review videos by CollegeBoard: https://www.youtube.com/playlist?list=PLoGgviqq4845w6_VxQLtAmVypmSMtTd0r
        """.trimMargin())
    } else if (option == 4.0) {
        println("""Simply put, the multiple choice section assesses you on the skills that you'd use in the rhetorical analysis and argumentative and synthesis essays.
            |However, as this section is multiple choice, the answers can sometimes be limited, and you'll have to make your best judgement on what answer you think will fit best on each question.
            |This means there are additional skills and tips you may need to master in addition to the skills on argument, reasoning, organization, claims, evidence, and rhetorical situation.
            |
            |These videos published by CollegeBoard can serve as useful resources:
            |   - Reading MCQ: https://youtu.be/_el8xEuPBpU
            |   - Writing MCQ: https://youtu.be/454sX2d2JU0
        """.trimMargin())
    } else if (option == 5.0) {
        println("Here are some useful resources you can use in your journey to mastering AP English Lang:")
        printResourceList()
    }
}

fun printResourceList() {
    println("""
        Full AP English Lang course description (including summaries of the course and sample questions) by CollegeBoard: https://apcentral.collegeboard.org/courses/ap-english-language-and-composition
        Sample free response questions from past exams by CollegeBoard: https://apstudents.collegeboard.org/courses/ap-english-language-and-composition/free-response-questions-by-year
        YouTube videos on AP English Lang by CollegeBoard: https://www.youtube.com/playlist?list=PLoGgviqq4845w6_VxQLtAmVypmSMtTd0r
    """.trimIndent())
}

/**
 * Calculates the score the user would've gotten on the 2015 AP English Language Exam based on the scores the user provides
 *
 * 2015 is used because this is the only year that I could find that has its exam score formula released
 */
fun calculateScore(input: Scanner) {
    val MCQ_WEIGHTING = 1.298
    val FRQ_WEIGHTING = 3.0556

    println("""
        |Since grading formulas for the AP English Lang exam can change every year, I won't be able to tell you the score you'll get this year.
        |However I can tell you what you would've gotten in 2015 thanks to this lovely resource that Ms. Alexander has shared with the world: https://sites.google.com/a/sahuarita.net/mrs-alexander-ap-language-and-composition/ap-language-exam-scoring
        |
    """.trimMargin())

    var mcqScore: Double
    while (true) {
        mcqScore = askForNumber(input,"Out of the 45 questions on the exam, how many do you think you would've gotten or did get correct? ")
        if (mcqScore in 0.0..45.0 && mcqScore == floor(mcqScore)) {
            println()
            break
        }

        println("Entered MCQ score must be a whole number that is greater than or equal to 0 and less than or equal to 45.")
    }

    println("If you haven't already, take a look at the 2015 essay scoring rubric as listed here: https://secure-media.collegeboard.org/digitalServices/pdf/ap/ap15_english_language_sg.pdf")
    val synthesisScore = askForEssayScore(input,"Out of 9, what score do you think you would've gotten or did get on the synthesis essay? ")
    val raScore = askForEssayScore(input, "Out of 9, what score do you think you would've gotten or did get on the rhetorical analysis essay? ") // "ra" for "rhetorical analysis"
    val argumentativeScore = askForEssayScore(input, "Out of 9, what score do you think you would've gotten or did get on the argumentative essay? ")

    val compositeScore = MCQ_WEIGHTING * mcqScore + FRQ_WEIGHTING * (synthesisScore + raScore + argumentativeScore)
    val examScore: Int // The actual exam score you get, from 1-5
    if (compositeScore >= 112) {
        examScore = 5
    } else if (compositeScore >= 98) {
        examScore = 4
    } else if (compositeScore >= 80) {
        examScore = 3
    } else if (compositeScore >= 55) {
        examScore = 2
    } else {
        examScore = 1
    }

    println() // just in case
    println("Based on the scores you've given me, your composite score is $compositeScore which means your final exam score (the one from 1 to 5) is $examScore")

    if (examScore == 5) {
        println("You're either lying or your efforts have definitely paid off. Nice job!")
    } else if (examScore == 4) {
        println("Hey, even if you didn't get a 5 on the exam, you still did really well compared to a lot of other exam takers!")
    } else if (examScore == 3) {
        println("Your score may not be up there, but you're still considered qualified! Remember, life is more than just a grade!")
    } else {
        println("Even if this wasn't the score you wanted, remember: life is more than just a grade!")
    }
}

fun listCredits() {
    println("""Here are the resources that were used in the making of my current knowledge base on AP English Lang:""")
    printResourceList()
}

/**
 * Asks the user for the corresponding essay score
 *
 * (Each is out of 9 since this is based on the 2015 essay-scoring rubric)
 */
fun askForEssayScore(input: Scanner, prompt: String): Double {
    var score: Double
    while (true) {
        score = askForNumber(input, prompt)

        if (score in 0.0..9.0 && score == floor(score)) {
            println()
            break
        }

        println("Score entered must be greater than or equal to 0, less than or equal to 9, and must be a whole number.")
    }

    return score
}

fun askForNumber(input: Scanner, prompt: String): Double {
    var answer: Double
    while (true) {
        try {
            //print(prompt)
            answer = java.lang.Double.parseDouble(askForString(input, prompt))
            println()
            break
        } catch (e: Exception) {
            println("Please enter a number")
        }
    }

    return answer
}

fun askForString(input: Scanner, prompt: String): String {
    print(prompt)
    return input.next()
}
