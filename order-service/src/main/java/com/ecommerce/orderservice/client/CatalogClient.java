package com.ecommerce.orderservice.client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;

@Component
public class CatalogClient {
    private final RestClient users;
    private final RestClient products;
    public CatalogClient(@Value("${shop.user-url}") String userUrl,
                         @Value("${shop.product-url}") String productUrl) {
        SimpleClientHttpRequestFactory factory=new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(3000); factory.setReadTimeout(5000);
        users=RestClient.builder().baseUrl(userUrl).requestFactory(factory).build();
        products=RestClient.builder().baseUrl(productUrl).requestFactory(factory).build();
    }
    public void verifyUser(Long id) { lookup(users,"/api/users/{id}",id,UserView.class,"User"); }
    public ProductView product(Long id) { return lookup(products,"/api/products/{id}",id,ProductView.class,"Product"); }
    private <T> T lookup(RestClient client,String path,Long id,Class<T> type,String label) {
        try {
            T result=client.get().uri(path,id).retrieve().body(type);
            if(result==null) throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,label+" service returned no data");
            return result;
        } catch(RestClientResponseException e) {
            if(e.getStatusCode().value()==404) throw new ResponseStatusException(HttpStatus.NOT_FOUND,label+" not found: "+id);
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,label+" service returned an error");
        } catch(RestClientException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,label+" service is not available");
        }
    }
    public record UserView(Long id) {}
    public record ProductView(Long id,BigDecimal price,int quantity) {}
}
