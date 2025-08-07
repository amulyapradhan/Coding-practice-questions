package com.indo.java8;

public class Players {

	private String name;
	private int score;
	private String type;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Players(String name, int score, String type) {
		super();
		this.name = name;
		this.score = score;
		this.type = type;
	}
	@Override
	public String toString() {
		return "Players [name=" + name + ", score=" + score + ", type=" + type + "]";
	}
	
}
