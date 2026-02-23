package id.co.xl.rbt.controller;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.web.ErrorAttributes;
import org.springframework.boot.autoconfigure.web.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.ServletRequestAttributes;

@Controller
public class CustomErrorController implements ErrorController{
	private static final Logger logger = LoggerFactory.getLogger(CustomErrorController.class);
	
	private static final String PATH = "/error";

    //@Value("${debug}")
    private boolean debug;

    @Autowired
    private ErrorAttributes errorAttributes;

    @RequestMapping(value = PATH)
    ErrorJson error(HttpServletRequest request, HttpServletResponse response, Model model) {
        // Appropriate HTTP response code (e.g. 404 or 500) is automatically set by Spring. 
        // Here we just define response body.
    	logger.info("response.getStatus {}",response.getStatus());
    	ErrorJson err = new ErrorJson(response.getStatus(), getErrorAttributes(request, debug));
    	model.addAttribute("status", err.status);
    	model.addAttribute("error", err.error);
    	model.addAttribute("message", err.message);
    	model.addAttribute("timeStamp", err.timeStamp);
    	//model.addAttribute("trace", err.trace);
        return err;
    }

    @Override
    public String getErrorPath() {
        return PATH;
    }

    private Map<String, Object> getErrorAttributes(HttpServletRequest request, boolean includeStackTrace) {
        RequestAttributes requestAttributes = new ServletRequestAttributes(request);
        return errorAttributes.getErrorAttributes(requestAttributes, includeStackTrace);
    }

    public class ErrorJson {

        public Integer status;
        public String error;
        public String message;
        public String timeStamp;
        public String trace;

        public ErrorJson(int status, Map<String, Object> errorAttributes) {
            this.status = status;
            
            switch (this.status) {
	            case 400: {
	            	this.message = "Maaf, permintaan tidak dapat dilayani";//"Http Error Code: 400. Bad Request";
	                break;
	            }
	            case 401: {
	            	this.message = "Maaf, permintaan tidak dapat dilayani";//"Http Error Code: 401. Unauthorized";
	                break;
	            }
	            case 404: {
	            	this.message = "Maaf, permintaan tidak dapat dilayani";//"Http Error Code: 404. Resource not found";
	                break;
	            }
	            case 500: {
	            	this.message = "Maaf, permintaan tidak dapat dilayani";//"Http Error Code: 500. Internal Server Error";
	                break;
	            }
	            default:this.message = (String) "Maaf, layanan tidak tersedia";//errorAttributes.get("message");
	        }
            this.error = (String) errorAttributes.get("error");            
            this.timeStamp = errorAttributes.get("timestamp").toString();
            this.trace = (String) errorAttributes.get("trace");
            logger.info("status={} error={} message={} timeStamp={} trace={}",this.status,this.error,this.message,this.timeStamp,this.trace);
        }

    }
}