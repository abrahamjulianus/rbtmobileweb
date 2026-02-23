package id.co.xl.rbt.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import id.co.xl.rbt.model.Config;

@Service
public class HttpAdapter {
	private static final Logger logger = LoggerFactory.getLogger(HttpAdapter.class);
	private static String url = "";
		
	@Autowired	
	ConfigService configService;
	
	public int sendWebHttpRequestwithCh(String msisdn, String message, String ch) {

        int statusCode = -1;

        try {
        	Config idconfig = configService.getConfigValueFromChannelAll("web.purchase.id");
        	Config passconfig = configService.getConfigValueFromChannelAll("web.purchase.pass");
        	Config urlconfig = configService.getConfigValueFromChannelAll("web.http.url");
        	
            String parameter = "msisdn=" + msisdn +
                    "&message=" + URLEncoder.encode(message, "UTF-8") +
                    "&id=" + idconfig.getValue() +
                    "&password=" + passconfig.getValue() +
                    "&ch=" + ch;

            url = urlconfig.getValue().replaceAll("\\{param\\}", parameter);

            statusCode = getConnection(url);

        } catch (Exception e) {
            logger.info("error" + e);
        }

        return statusCode;
    }
	
	public static int getConnection(String url) {
        int statusCode = -1;

        //Create an instance of HttpClient.
        //HttpClient client = new HttpClient();


        // Create a method instance.
        //GetMethod method = new GetMethod(url);

        // Provide custom retry handler is necessary
        //method.getParams().setParameter(HttpMethodParams.RETRY_HANDLER,
        //        new DefaultHttpMethodRetryHandler(3, false));

        try {
            // Execute the method.
            //statusCode = client.executeMethod(method);

        	URL obj = new URL(url);
        	HttpURLConnection httpCon = (HttpURLConnection) obj.openConnection();
        	httpCon.setRequestMethod("GET");
        	statusCode = httpCon.getResponseCode();
        	  
            if (statusCode == HttpURLConnection.HTTP_OK) {
            	logger.info("SUCCESS HTTP REQUEST WITH INPUT [ " + url + " ]");
            	BufferedReader in = new BufferedReader(new InputStreamReader(httpCon.getInputStream()));
    			String inputLine;
    			StringBuffer response = new StringBuffer();

    			while ((inputLine = in.readLine()) != null) {
    				response.append(inputLine);
    			}
    			in.close();
    			
    			// print result
    			System.out.println(response.toString());
    			logger.info(new String(response));
            } else {
            	logger.info("Method failed: " + httpCon.getResponseMessage());
            }

            // Read the response body.
            //byte[] responseBody = method.getResponseBody();

            // Deal with the response.
            // Use caution: ensure correct character encoding and is not binary data
            //logger.info(new String(responseBody));

        } catch (IOException e) {
            System.err.println("Fatal transport error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Release the connection.
            //method.releaseConnection();
        	
        }

        return statusCode;
    }/**/
}