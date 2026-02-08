package com.tka.jan1;

public class TestPlayer {

    public static void main(String[] args) {

        Player p1 = new Player(2, 33, 1, "Ruturaj", 4500, 0, "CSK");

        Player p2 = new Player();
        p2.setP_id(3);
        p2.setJ_no(9);
        p2.setP_no(2);
        p2.setP_name("Sanju Samson");
        p2.setRuns(4000);
        p2.setWickets(0);
        p2.setTeam_name("RR");
        System.out.println("Player Name: " + p2.getP_name());

        Player p3 = new Player();
        p3.setP_id(4);
        p3.setJ_no(11);
        p3.setP_no(3);
        p3.setP_name("Sarfaraz Khan");
        p3.setRuns(3500);
        p3.setWickets(0);
        p3.setTeam_name("CSK");

        Player p = new Player(1, 7, 10, "MS Dhoni", 5555, 0, "CSK");

        System.out.println("Player Name: " + p.getP_name());
        System.out.println("Total Runs: " + p.getRuns());
    }
}
