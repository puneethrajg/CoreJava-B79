package com.java.exceptionhandling;

public class TestTryCatchFInallyCombo {
	
	public static void main(String[] args) {
		
		System.out.println("Main Method started");
		
		try {
			System.out.println("In try-01");
			System.out.println(10/2);
				//try-in try
				try {
					System.out.println("In try-02");
					System.out.println(10/0);
				}catch(Exception e1) {
					
					System.err.println("In Catch-02");
					System.err.println(e1.getMessage());
						
//						try in catch-02
						try {
							System.out.println("In try-03(in Catch-02)");
							System.out.println(10/2);
						}catch(Exception e2) {
							System.err.println("In Catch-03(in Catch-02)");
							System.err.println(e2.getMessage());
						}finally {
							
							System.out.println("In Finally-03(in Catch-02)");
							
//							try in finally-03
							try {
								System.out.println("In try-04(in Finally-03)");
								System.out.println(10/0);
							}catch(Exception e3) {
								System.err.println("In Catch-04(in Finally-03)");
								System.err.println(e3.getMessage());
							}finally {
								System.out.println("In Finally-04(in Finally-03)");
							}
						}
				}finally {
					System.out.println("In Finally-02"); 
					
				}
				
		}catch(Exception e) {
			System.err.println("In Catch-01");
			System.err.println(e.getMessage());
			
		}finally {
			System.out.println("In Finally-01");
		}
		
		
		System.out.println("Main method Ended");
	}

}
