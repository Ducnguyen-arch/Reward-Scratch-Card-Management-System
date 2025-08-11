					Reward Scratch Card Management System - Hệ thống Quản lý Trao thưởng Thẻ cào
     
				(Hệ thống quản lý phát thưởng thẻ cào điện thoại khi người chơi quay vòng quay trúng thưởng)
- Phát hành Code thẻ từ nhà cung cấp (Provider)
- Admin trao thưởng thẻ cào cho người nào quay trúng thưởng
- Giới hạn thưởng và số lần quay cho mỗi người chơi
- Vận hành ứng dụng - Scale ổn


1. Mục tiêu
   - Giúp người chơi giải trí và vui vẻ khi chơi trò chơi
   - Tích hợp với hệ thống lớn hơn ( nếu có thể )	
3. Tính năng chính của ứng dụng
   - Người chơi tham gia quay trúng thưởng với tỷ lệ trúng có configure
   - Admin có quyên import file dữ liệu thẻ lên hệ thống sử dụng "<tên file>.CSV"
   - Người chơi có thể claim thẻ cào khi trúng thưởng
  
5. Tổng quan Tech Stack & Kiến trúc hệ thống
   
   5.1. Tech Stack
   
   		- BackEnd: Java 24, Spring Boot 3.5.4, Spring Data JPA
   		- Database: PostgreSQL 17
   		- Cache : Redis <Đang phát triển>
   		- Container: Docker & Docker Compose
   		- Build: Maven 3.9.11
   		- Testing: None
   
   5.2. Architecture
   
   		- Monitoring : Prometheus
   		- Spring Boot Application
   		- Redis (Cache)

   
