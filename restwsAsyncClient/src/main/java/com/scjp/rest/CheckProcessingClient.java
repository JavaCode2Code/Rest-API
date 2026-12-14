package com.scjp.rest;

import com.scjp.rest.model.Check;
import com.scjp.rest.model.ChecksList;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.client.*;
import jakarta.ws.rs.core.MediaType;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class CheckProcessingClient {

    public static ChecksList parseChecks(String[] args) {
        if (args == null || args.length == 0) {
            throw new IllegalArgumentException("At least one check is required");
        }
        if (args.length % 3 != 0) {
            throw new IllegalArgumentException("Each check requires a check number, account number, and amount");
        }

        List<Check> checks = new ArrayList<>();
        for (int i = 0; i < args.length; i += 3) {
            String checkNumber = args[i] == null ? "" : args[i].trim();
            Check check = getCheck(args, i, checkNumber);
            checks.add(check);
        }

        ChecksList checksList = new ChecksList();
        checksList.setChecks(checks);
        return checksList;
    }

    private static @NonNull Check getCheck(String[] args, int i, String checkNumber) {
        String accountNumber = args[i + 1] == null ? "" : args[i + 1].trim();
        String amountText = args[i + 2] == null ? "" : args[i + 2].trim();

        if (checkNumber.isEmpty() || accountNumber.isEmpty() || amountText.isEmpty()) {
            throw new IllegalArgumentException("Check number, account number, and amount are required");
        }

        double amount;
        try {
            amount = Double.parseDouble(amountText);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid check amount: " + amountText, ex);
        }
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid check amount: " + amountText);
        }

        Check check = new Check();
        check.setCheckNumber(checkNumber);
        check.setAccountNumber(accountNumber);
        check.setAmount(amount);
        return check;
    }

    public static void main(String[] args) {
        if (args == null || args.length == 0) {
            args = new String[]{
                    "CHK-1001", "ACC-001", "125.50",
                    "CHK-1002", "ACC-002", "89.25"
            };
        }

        ChecksList checksList;
        try {
            checksList = parseChecks(args);
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
            return;
        }

        Client client = ClientBuilder.newClient();
        try {
            WebTarget target = client.target("http://localhost:8080/restwsasync/services/checkprocessservice/check");
            AsyncInvoker invoker = target.request().async();

            Future<Boolean> response = invoker.post(Entity.entity(checksList, MediaType.APPLICATION_XML),
                    Boolean.class);

            try {
                System.out.println(response.get());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Request interrupted: " + e.getMessage());
            } catch (ExecutionException e) {
                if (e.getCause() instanceof BadRequestException) {
                    System.out.println("Please send a valid list of checks");
                } else {
                    System.err.println("Could not reach the REST service at localhost:8080: "
                            + e.getCause().getMessage());
                }
            }
        } catch (RuntimeException e) {
            System.err.println("Could not call the REST service at localhost:8080: " + e.getMessage());
        } finally {
            client.close();
        }
    }
}
