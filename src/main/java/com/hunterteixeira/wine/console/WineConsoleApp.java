package com.hunterteixeira.wine.console;

import com.hunterteixeira.wine.entity.WineProject;
import com.hunterteixeira.wine.service.WineProjectService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class WineConsoleApp implements CommandLineRunner {

    private final WineProjectService service;

    public WineConsoleApp(WineProjectService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Wine Project Manager (Console) ===");
            System.out.println("0) List all projects");
            System.out.println("1) Update project status");
            System.out.println("2) Delete a project");
            System.out.println("3) Exit");
            System.out.print("Select an option: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "0" -> listProjects();
                case "1" -> updateStatus(sc);
                case "2" -> deleteProject(sc);
                case "3" -> {
                    System.out.println("Exiting application.");
                    return;
                }
                default -> System.out.println("ERROR: Invalid option.");
            }
        }
    }

    private void listProjects() {
        System.out.println("\n--- Current Wine Projects ---");

        Iterable<WineProject> projects = service.getAllProjects();

        boolean found = false;
        for (WineProject p : projects) {
            found = true;
            System.out.println(
                "ID: " + p.getId() +
                " | Name: " + p.getName() +
                " | Grape: " + p.getGrape() +
                " | Year: " + p.getVintageYear() +
                " | Status: " + p.getStatus()
            );
        }

        if (!found) {
            System.out.println("No projects found.");
        }

        System.out.println("-----------------------------");
    }

    private void updateStatus(Scanner sc) {
        try {
            System.out.print("Enter project ID to update: ");
            long id = Long.parseLong(sc.nextLine().trim());

            System.out.print("Enter new status: ");
            String status = sc.nextLine().trim();

            boolean updated = service.updateStatus(id, status);

            if (updated) {
                System.out.println("SUCCESS: Project " + id + " updated.");
            } else {
                System.out.println("ERROR: No project found with ID " + id);
            }
        } catch (Exception e) {
            System.out.println("ERROR: Invalid input.");
        }
    }

    private void deleteProject(Scanner sc) {
        try {
            System.out.print("Enter project ID to delete: ");
            long id = Long.parseLong(sc.nextLine().trim());

            boolean deleted = service.deleteProject(id);

            if (deleted) {
                System.out.println("SUCCESS: Project " + id + " deleted.");
            } else {
                System.out.println("ERROR: No project found with ID " + id);
            }
        } catch (Exception e) {
            System.out.println("ERROR: Invalid input.");
        }
    }
}
