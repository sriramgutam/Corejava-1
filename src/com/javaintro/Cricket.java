package com.javaintro;

public class Cricket {

	String teamName;
	int teamId;

	static {
		System.out.println("Indian Premier League (IPL) 2026");
	}

	public static void main(String args[]) {

		System.out.println("Teams List: ");

		Cricket aobj = new Cricket();
		
		System.out.println(                   );
		aobj.teamName = "Sun Risers Hyderabad (SRH)";
		aobj.teamId = 287;
		
		System.out.println("TeamName:" + aobj.teamName);
		System.out.println("Team ID:" + aobj.teamId);
		
		System.out.println(                   );
		aobj.teamName = "Royal Challengers Bengaluru (RCB)";
		aobj.teamId = 49;

		System.out.println("TeamName:" + aobj.teamName);
		System.out.println("Team ID:" + aobj.teamId);
		System.out.println(                   );

		aobj.teamName = "Chennai Super Kings (CSK)";
		aobj.teamId = 266;

		System.out.println("TeamName:" + aobj.teamName);
		System.out.println("Team ID:" + aobj.teamId);
		System.out.println(                   );

		aobj.teamName = "Mumbai Indians (MI)";
		aobj.teamId = 149;

		System.out.println("TeamName:" + aobj.teamName);
		System.out.println("Team ID:" + aobj.teamId);
		System.out.println(                   );

		aobj.teamName = "Rajasthan Royals (RR)";
		aobj.teamId = 300;

		System.out.println("TeamName:" + aobj.teamName);
		System.out.println("Team ID:" + aobj.teamId);
		System.out.println(                   );

		aobj.teamName = "Gujarat Titans (GT)";
		aobj.teamId = 168;

		System.out.println("TeamName:" + aobj.teamName);
		System.out.println("Team ID:" + aobj.teamId);
		System.out.println(                   );

		aobj.teamName = "Lucknow Super Giants (LSG)";
		aobj.teamId = 190;

		System.out.println("TeamName:" + aobj.teamName);
		System.out.println("Team ID:" + aobj.teamId);
		System.out.println(                   );

		aobj.teamName = "Delhi Capitals (DC)";
		aobj.teamId = 988;

		System.out.println("TeamName:" + aobj.teamName);
		System.out.println("Team ID:" + aobj.teamId);
		System.out.println(                   );

		aobj.teamName = "Pubjab Kings (PBKS) ";
		aobj.teamId = 988;

		System.out.println("TeamName:" + aobj.teamName);
		System.out.println("Team ID:" + aobj.teamId);
		System.out.println(                   );

		aobj.teamName = "Kolkata Knight Riders (KKR)";
		aobj.teamId = 988;

		System.out.println("TeamName:" + aobj.teamName);
		System.out.println("Team ID:" + aobj.teamId);
		System.out.println(                   );
		
		

	}
}