package com.smarthealth;

import com.smarthealth.managers.UserManager;
import com.smarthealth.managers.HealthDataManager;
import com.smarthealth.managers.ReportGenerator;
import com.smarthealth.managers.RecommendationEngine;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SmartHealthTracker (Console) ===");
        Scanner scanner = new Scanner(System.in);
        UserManager userManager = new UserManager();
        HealthDataManager dataManager = new HealthDataManager();
        ReportGenerator reportGenerator = new ReportGenerator();
        RecommendationEngine recommender = new RecommendationEngine();

        while (true) {
            System.out.println("\n1) Register  2) Login  3) Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                userManager.register(scanner);
            } else if (choice.equals("2")) {
                int userId = userManager.login(scanner);
                if (userId != -1) {
                    userSession(scanner, userId, dataManager, reportGenerator, recommender);
                }
            } else if (choice.equals("3")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

    private static void userSession(Scanner scanner, int userId, HealthDataManager dataManager,
                                    ReportGenerator reportGenerator, RecommendationEngine recommender) {
        while (true) {
            System.out.println("\n--- User Menu ---");
            System.out.println("1) Add Today's Record  2) View Today's Summary  3) Weekly Summary  4) Logout");
            System.out.print("Choose: ");
            String c = scanner.nextLine().trim();
            if (c.equals("1")) {
                dataManager.addRecordInteractive(scanner, userId);
            } else if (c.equals("2")) {
                reportGenerator.printDailySummary(userId);
                recommender.recommendForToday(userId);
            } else if (c.equals("3")) {
                reportGenerator.printWeeklySummary(userId);
            } else if (c.equals("4")) {
                System.out.println("Logging out...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}

