package com.indo.java8;

import java.util.ArrayList;
import java.util.List;

public class Driver {

	public static void main(String[] args) {
		Players p1=new Players("abc",60,"batsman");
		Players p2=new Players("pqr",80,"batsman");
		Players p3=new Players("mno",40,"bowler");
		Players p4=new Players("xyz",40,"bowler");
		List<Players> players=new ArrayList<>();
		players.add(p1);
		players.add(p2);
		players.add(p3);
		players.add(p4);
		
		Team kkr=new Team();
		kkr.setPlayers(players);		
		int totalSum=kkr.getScore();
		System.out.println(totalSum);	
		System.out.println(kkr.getPlayersSkillSet().toString());
	}

}
