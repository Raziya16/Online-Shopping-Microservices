package com.ecommerce.paymentservice.client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.Map;
@Component
public class OrderClient {
    private final RestClient client;
    public OrderClient(@Value("${shop.order-url}") String orderUrl){
        SimpleClientHttpRequestFactory factory=new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(3000);factory.setReadTimeout(5000);
        client=RestClient.builder().baseUrl(orderUrl).requestFactory(factory).build();
    }
    public OrderView get(Long id){
        try {
            OrderView view=client.get().uri("/api/orders/{id}",id).retrieve().body(OrderView.class);
            if(view==null) throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Order service returned no data");
            return view;
        } catch(RestClientResponseException e){throw translate(e);}
        catch(RestClientException e){throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Order service is not available");}
    }
    public void updateStatus(Long id,String status) {
        try {
            client.put().uri("/api/orders/{id}/status",id).body(Map.of("status",status)).retrieve().toBodilessEntity();
        } catch(RestClientResponseException e){throw translate(e);}
        catch(RestClientException e){throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Order status update failed; retry the same payment request");}
    }
    private ResponseStatusException translate(RestClientResponseException e){
        if(e.getStatusCode().value()==404) return new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found");
        if(e.getStatusCode().value()==409) return new ResponseStatusException(HttpStatus.CONFLICT,"Order status does not permit payment");
        return new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Order service returned an error");
    }
    public record OrderView(Long id,BigDecimal totalAmount,String status){}
}
