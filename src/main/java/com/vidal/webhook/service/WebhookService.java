package com.vidal.webhook.service;

import com.vidal.webhook.model.FinalQueryRequest;
import com.vidal.webhook.model.WebhookRequest;
import com.vidal.webhook.model.WebhookResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;



@Service
public class WebhookService {

    private final RestTemplate restTemplate;


    public WebhookService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void executeFlow(){
        try {
            String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

            WebhookRequest request = new WebhookRequest();
            request.setName("Vikas");
            request.setRegNo("12");
            request.setEmail("vikasd@gmail.com");

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);

            ResponseEntity<WebhookResponse> response =
                    restTemplate.postForEntity(url, entity, WebhookResponse.class);

            WebhookResponse body = response.getBody();

            System.out.println("Webhook URL: " + body.getWebhook());
            System.out.println("Token: " + body.getAccessToken());

            String finalSqlQuery = "SELECT d.DEPARTMENT_NAME, " +
                    "AVG(TIMESTAMPDIFF(YEAR, e.DOB, CURDATE())) AS AVERAGE_AGE, " +
                    "SUBSTRING_INDEX(GROUP_CONCAT(CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) ORDER BY e.EMP_ID SEPARATOR ', '), ', ', 10) AS EMPLOYEE_LIST " +
                    "FROM DEPARTMENT d " +
                    "JOIN EMPLOYEE e ON d.DEPARTMENT_ID = e.DEPARTMENT " +
                    "JOIN PAYMENTS p ON e.EMP_ID = p.EMP_ID " +
                    "WHERE p.AMOUNT > 70000 " +
                    "GROUP BY d.DEPARTMENT_ID, d.DEPARTMENT_NAME " +
                    "ORDER BY d.DEPARTMENT_ID DESC;";

            sendFinalQuery(body.getWebhook(), body.getAccessToken(), finalSqlQuery);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void sendFinalQuery(String webhookUrl, String token, String query) {

        FinalQueryRequest request = new FinalQueryRequest();
        request.setFinalQuery(query);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", token);

        HttpEntity<FinalQueryRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<String> response =
                restTemplate.postForEntity(webhookUrl, entity, String.class);

        System.out.println("Submission Response: " + response.getBody());
    }


}
