package org.example;

import java.util.List;

public class BattleLog {
    private List <String> logs;

    BattleLog(List <String> logs) {
        this.logs = logs;
    }

    public void addLog(String message){
        logs.add(message);
    }
    public void showLogs(){
        for(String log : logs){
            System.out.println(log);
        }
    }
}
