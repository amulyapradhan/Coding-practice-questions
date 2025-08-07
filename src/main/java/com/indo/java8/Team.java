package com.indo.java8;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Team {
private List<Players> players;


public int getScore() {
	if(players!=null) {
		return players.stream().mapToInt(players->players.getScore()).reduce(0, (a,b)->a+b);			
	}	
	return 0;
	
}

public Map<String, List<Players>> getPlayersSkillSet(){
	
	Map<String, List<Players>> playersSkillSet = players.stream().collect(Collectors.groupingBy(Players::getType));
	return playersSkillSet;	
}

public List<Players> getPlayers() {
	return players;
}

public void setPlayers(List<Players> players) {
	this.players = players;
}

}
