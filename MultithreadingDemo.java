public class MultithreadingDemo {

    public static void runAnalysis(
            RecruitmentManager recruitmentManager,
            InterviewManager interviewManager) {

        // Thread 1: Recruitment Analysis
        Thread t1 = new Thread(new Runnable() {

            public void run() {

                System.out.println("Recruitment Analysis Started");

                RecruitmentPatternAnalyzer analyzer =
                        new RecruitmentPatternAnalyzer();

                analyzer.displayRecruitmentPatterns(
                        recruitmentManager.getAllDrives()
                );
            }
        });

        // Thread 2: Interview Analysis
        Thread t2 = new Thread(new Runnable() {

            public void run() {

                System.out.println("Interview Analysis Started");

                InterviewPerformanceAnalyzer analyzer =
                        new InterviewPerformanceAnalyzer();

                analyzer.displayPerformance(
                        interviewManager.getAllExperiences()
                );
            }
        });

        // Start both threads
        t1.start();
        t2.start();

        // Wait for both threads
        try {

            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Analysis Completed!");
    }
}
