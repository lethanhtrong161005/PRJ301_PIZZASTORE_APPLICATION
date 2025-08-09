package pizzastore.dto.response;

import java.util.ArrayList;
import java.util.List;

public class BaseResponse<T> {

    private boolean success;
    private List<String> messages = new ArrayList<>();
    private T data;

    public BaseResponse() {
    }

    public BaseResponse(boolean success, List<String> messages, T data) {
        this.success = success;
        this.messages = messages;
        this.data = data;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public List<String> getMessages() {
        return messages;
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }

    public void addMessage(String message) {
        this.messages.add(message);
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

  
    public BaseResponse<T> buildErrorResponse(String message) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setSuccess(false);
        response.addMessage(message);
        return response;
    }
    
}
