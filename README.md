
# Hexagonal Architecture Template

````
src/
└── main/
    └── java/
        └── com/
            └── nexa/
                ├── common/                                     # Package mới cho shared stuff
                │   ├── enums/                                  # Các enum chung
                │   ├── constants/                              # Các constants chung (final values)
                │   │   ├── AppConstants.java
                │   │   └── ErrorConstants.java
                │   └── utils/                                  # Các utility classes chung
                │       ├── DateUtils.java                      # Format date, parse timestamp
                │       └── StringUtils.java                    # Trim, validate string
                ├── domain/                                     # Lớp Domain: Logic nghiệp vụ thuần túy (không phụ thuộc Spring), là domain core ở trung tâm (Entities, Use Cases) và lưu ý Không dùng annotation Spring để giữ tính độc lập.            
                │   ├── model/                                  # Các model: value objects
                │   │   └── Order.java                          # Ví dụ: Entity Order với id, productId, quantity, status
                │   ├── port/                                   # Các port outbound (interface cho repository)
                │   │   └── OrderRepository.java                # Interface cho save, findById, etc.
                │   └── service/                                # Domain services
                │       └── OrderService.java                   # Logic nghiệp vụ cốt lõi
                │
                ├── application/                                # Lớp Application: Use cases và orchestration
                │   └── usecase/                                # Các use case (input ports)
                │       ├── PlaceOrderUseCase.java              # Interface cho đặt hàng
                │       └── CancelOrderUseCase.java             # Interface cho hủy hàng
                │
                ├── adapter/                                    # Lớp Adapter: Cầu nối với thế giới bên ngoài
                │   └── inbound/                                # Inbound adapters: Nhận input từ bên ngoài (REST, Kafka, etc.)
                │      └── rest/                                # REST controllers
                │          ├── OrderController.java             # Controller gọi use cases
                │          └── dto/                             # Data Transfer Objects
                │              ├── OrderRequestDTO.java
                │              └── OrderResponseDTO.java
                ├── infrastructure/                             # Package mới: Triển khai outbound cụ thể
                │   ├── persistence/                            # Database adapters (JPA, Mongo, etc.)
                │   │   ├── entity/
                │   │   ├── repository/
                │   │   └── config/
                │   ├── external/                               # External services (API calls, queues)
                │   │   └── ExternalOrderService.java
                │   └── config/                                 # Cấu hình cụ thể (DataSource, etc.)
                │       ├── WebConfig.java                      # CORS, WebMvcConfigurer
                │       ├── HealthCheckConfig.java              # Actuator
                │       └── ...                                 # Các config khác
                ├── exception/                                  # Thư mục chính cho tất cả exceptions
                │   ├── domain/                                 # Business exceptions (thuần túy core)
                │   │   ├── UserNotFoundException.java
                │   │   └── InvalidEmailException.java
                │   └── web/                                    # HTTP-specific exceptions và handlers (cho inbound adapter)
                │       ├── GlobalExceptionHandler.java
                │       └── ApiErrorException.java
                │
                └── Application.java                            # Main Spring Boot class (@SpringBootApplication)
````
