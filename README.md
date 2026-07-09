# i2i-Academy-RESTfulAPIDesignSwagger-14
Oracle XE ve Swagger UI ile katmanlı mimaride geliştirilmiş Spring Boot RESTful API

# Özet
  Bu projede Spring Boot ile katmanlı mimaride bir RESTful API geliştirildi. 
  Uygulama, Docker üzerinde çalışan Oracle XE veritabanına bağlanarak Customer 
  verileri için CRUD işlemleri sağlar ve Swagger UI üzerinden interaktif 
  dokümantasyon sunar.

# Tamamlanan Görevler
  - Spring Initializr ile Spring Boot projesi oluşturuldu
  - pom.xml'e springdoc-openapi-starter-webmvc-ui bağımlılığı eklenerek Swagger UI aktif edildi
  - application.properties üzerinden Oracle XE veritabanına bağlantı yapılandırıldı
  - Katmanlı mimari kuruldu: Controller, Service, Repository
  - Customer entity'si oluşturuldu ve Hibernate ile CUSTOMERS tablosu otomatik üretildi
  - CustomerRequestDTO ve CustomerResponseDTO ile veri transfer katmanı oluşturuldu
  - CustomerMapper üzerinden entity ile DTO arasında dönüşüm sağlandı
  - CRUD endpoint'leri geliştirildi: create, get by id, get all, update, delete
  - DTO ve controller'lar OpenAPI anotasyonları ile zenginleştirildi
  - Swagger UI üzerinden tüm endpoint'ler test edildi ve doğrulandı

# Kullanılan Teknolojiler
  - Java 21
  - Spring Boot 3.5
  - Spring Data JPA
  - Oracle Database XE 21c
  - Docker
  - springdoc-openapi (Swagger UI)
  - Lombok
  - Maven
