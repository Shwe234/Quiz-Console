import java.util.Scanner;

public class QuestionService {
        // Array of 5 questions
        Question[] questions = new Question[5];
        String[] selection = new String[5];

        public QuestionService() {
                questions[0] = new Question(1, "Who is the father of the nation of India?",
                                new String[] { "Mahatma Gandhi", "Subhash Chandra Bose", "Jawaharlal Nehru",
                                                "Bhagat Singh" },
                                "Mahatma Gandhi");

                questions[1] = new Question(2, "What is the capital of France?",
                                new String[] { "Berlin", "London", "Paris", "Madrid" },
                                "Paris");

                questions[2] = new Question(3, "Which planet is known as the Red Planet?",
                                new String[] { "Earth", "Venus", "Mars", "Jupiter" },
                                "Mars");

                questions[3] = new Question(4, "Who invented the light bulb?",
                                new String[] { "Nikola Tesla", "Albert Einstein", "Thomas Edison", "Isaac Newton" },
                                "Thomas Edison");

                questions[4] = new Question(5, "Which is the largest ocean on Earth?",
                                new String[] { "Atlantic Ocean", "Indian Ocean", "Pacific Ocean", "Arctic Ocean" },
                                "Pacific Ocean");
        }

        public void playQuiz() {
                Scanner sc = new Scanner(System.in);
                int i = 0;

                System.out.println("----- Welcome to the Quiz -----");
                System.out.println("Type your answer exactly as shown in the options.\n");

                for (Question q : questions) {
                        q.displayQuestion();
                        System.out.print("Your Answer: ");
                        selection[i] = sc.nextLine();
                        i++;
                        System.out.println();
                }

                // Calculate total score
                int score = 0;
                for (int j = 0; j < questions.length; j++) {
                        if (questions[j].getAnswer().equalsIgnoreCase(selection[j])) {
                                score++;
                        }
                }

                System.out.println("----- Quiz Finished! -----");
                System.out.println("Your Total Score: " + score + " out of " + questions.length);
        }
}
