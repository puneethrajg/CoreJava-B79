package com.java.oops.encapsulation;

import java.util.Scanner;

public class HospitalPortal {

	static Integer patientId;
	static String reason;
	static Double amountToPay;

	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)) {
			try {

				System.out.println("Enter Patient ID :");
				patientId = sc.nextInt();
				if (patientId <= 0) {
					throw new InvalidPatientIdException("Please enter correct Patient ID!");
				}
				
				sc.nextLine();

				System.out.println("Enter Reason for Sickness :");
				reason = sc.nextLine();
				if (reason.isBlank()) {

					throw new InvalidReasonException("Please enter a valid Reason!");
				}

				System.out.println("Enter the amount to Pay");
				amountToPay = sc.nextDouble();
				if (amountToPay < 0) {

					throw new InvalidAmountException("Please enter a valid amount !");
				}

			} catch (InvalidPatientIdException pe) {
				pe.printStackTrace();
			} catch (InvalidReasonException re) {

				re.printStackTrace();
			} catch (InvalidAmountException ae) {

				ae.printStackTrace();
			}
		}

	}
}
