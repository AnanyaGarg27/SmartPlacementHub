public class MultithreadingDemo {

    public static void runAnalysis() {

        // Thread 1: Recruitment Analysis
        Thread t1 = new Thread(new Runnable() {

            public void run() {

                System.out.println("Recruitment Analysis Started");

                RecruitmentPatternAnalyzer analyzer =
                        new RecruitmentPatternAnalyzer();

                analyzer.displayRecruitmentPatterns(
                        new RecruitmentManager().getAllDrives()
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
                        new InterviewManager().getAllExperiences()
                );
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();

        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Analysis Completed!");
    }
}