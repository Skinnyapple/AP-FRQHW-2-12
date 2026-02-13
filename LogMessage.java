
/**
 * Log messages have the format machineId:description, where machineId
 * identifies the computer and description describes the event being logged.
 * Exactly one colon (":") appears in a log message. There are no blanks 
 * either immediately before or immediately after the colon.
 *
 * @author The College Board
 * @version 2016
 */
public class LogMessage {
    private String machineId;
    private String description;
  
    public LogMessage(String message) {
        int colonIndex = message.indexOf(":");
        machineId = message.substring(0, colonIndex);
        description = message.substring(colonIndex + 1);
    }

    public boolean containsWord(String keyword) {
        int index = description.indexOf(keyword);

        while (index != -1) {
            boolean startOK = (index == 0) ||
                              (description.charAt(index - 1) == ' ');

            int endIndex = index + keyword.length();
            boolean endOK = (endIndex == description.length()) ||
                            (description.charAt(endIndex) == ' ');

            if (startOK && endOK) {
                return true;
            }

            index = description.indexOf(keyword, index + 1);
        }

        return false;
    }
    
    public String getMachineId() { return machineId; }
    public String getDescription() { return description; }
}
