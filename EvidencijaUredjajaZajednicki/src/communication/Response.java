package communication;

import java.io.Serializable;

public class Response implements Serializable {

    private Object object;
    private Exception exception;

    public Response() {
    }

    public Response(Object object, Exception exception) {
        this.object = object;
        this.exception = exception;
    }

    public Object getObject() {
        return object;
    }

    public void setObject(Object object) {
        this.object = object;
    }

    public Exception getException() {
        return exception;
    }

    public void setException(Exception exception) {
        this.exception = exception;
    }

    @Override
    public String toString() {
        return "Response{" + "result=" + object + ", exception=" + exception + '}';
    }
}
