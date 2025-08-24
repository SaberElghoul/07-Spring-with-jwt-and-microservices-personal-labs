# Microservices Demo
Components:
- discovery-server (Eureka @ 8761)
- api-gateway (Gateway @ 8080, service discovery enabled)
- service-catalog (@8081) → `/products`
- service-order (@8082) → `/orders/simulate` (calls catalog via Feign, with CircuitBreaker)

## Run (4 terminals)
1) `cd discovery-server && mvn spring-boot:run`
2) `cd api-gateway && mvn spring-boot:run`
3) `cd service-catalog && mvn spring-boot:run`
4) `cd service-order && mvn spring-boot:run`

Test:
- `curl http://localhost:8081/products`
- `curl http://localhost:8082/orders/simulate`
- Through gateway (after discovery): `curl http://localhost:8080/service-catalog/products`
