import java.time.LocalDateTime;

public class ERyderLog {
    private String log; 
    private String event;
    private LocalDateTime timestamp;

    public ERyderLog(String log, String event, LocalDateTime timestamp){
        this.log = log;
        this.event = event;
        this.timestamp = timestamp;
    }

    public ERyderLog(){
    }

    public String getLog() {
        return log;
    }
    
    public String getEvent(){
        return event;
    }

    public LocalDateTime getTimestamp(){
        return timestamp;
    }

    public void setLog(String log) {
        this.log = log;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString(){
        return log + " - " + event + " - " + timestamp;
    }
}
