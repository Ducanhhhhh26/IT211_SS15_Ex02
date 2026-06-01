Vận dụng cơ bản 2 : Bảo mật API: Tùy chỉnh SecurityFilterChain cho REST API và CSRF
Bối cảnh & Nghiệp vụ

Trong vai trò là một kỹ sư phần mềm tại 'GlobalConnect Solutions', bạn đang chịu trách nhiệm phát triển Backend API cho một ứng dụng di động mới, tập trung vào việc quản lý dịch vụ khách hàng. Yêu cầu cốt lõi là các API này phải sử dụng cơ chế xác thực token không trạng thái (stateless) để đáp ứng tính linh hoạt và khả năng mở rộng của ứng dụng di động. Tuy nhiên, bạn đang gặp phải một thách thức: cấu hình bảo mật mặc định của Spring Security với trang đăng nhập dựa trên phiên (session-based) và cơ chế bảo vệ CSRF truyền thống không phù hợp với luồng làm việc của ứng dụng di động của bạn.

Để đảm bảo hệ thống vừa an toàn, vừa có trải nghiệm người dùng liền mạch trên ứng dụng di động, bạn cần tùy chỉnh lại cấu hình bảo mật.

Quy tắc nghiệp vụ

Các endpoint liên quan đến quá trình xác thực người dùng như /api/auth/register (Đăng ký) và /api/auth/login (Đăng nhập) phải có thể truy cập công khai mà không yêu cầu xác thực.
Tất cả các endpoint API khác, nằm trong đường dẫn /api/**, đều phải yêu cầu xác thực để truy cập.
Cần có phương án xử lý phù hợp cho cơ chế bảo vệ CSRF: hoặc vô hiệu hóa CSRF một cách an toàn cho các API (do client di động không dùng form truyền thống), hoặc cấu hình CSRF để hoạt động hiệu quả với các luồng API không trạng thái như việc sử dụng token trong header.
Vấn đề hiện tại

Cấu hình SecurityFilterChain mặc định hiện tại của Spring Security được thiết kế cho các ứng dụng web truyền thống, sử dụng trang đăng nhập dựa trên phiên và bảo vệ CSRF trên mọi request. Điều này gây ra xung đột nghiêm trọng với các client API (như ứng dụng di động) vì chúng thường không duy trì phiên (session) và không sử dụng cookie theo cách truyền thống. Hậu quả là các API client thường xuyên nhận về lỗi HTTP 403 Forbidden bất ngờ hoặc bị chuyển hướng không mong muốn, làm gián đoạn trải nghiệm người dùng và quá trình phát triển.

Yêu cầu nộp bài

Phần 1 - Phân tích logic:
Hãy phân tích sự khác biệt cơ bản giữa cơ chế bảo vệ CSRF dành cho ứng dụng web truyền thống (session-based) và ứng dụng REST API (stateless/token-based).
Giải thích tại sao việc vô hiệu hóa CSRF một cách mù quáng (ví dụ: áp dụng cho cả ứng dụng web truyền thống) có thể dẫn đến những lỗ hổng bảo mật nghiêm trọng.
Phần 2 - Thực thi: Bạn cần tạo một Bean cho SecurityFilterChain tùy chỉnh trong cấu hình Spring Security của bạn để giải quyết các vấn đề trên. Cụ thể:
Cấu hình để cho phép truy cập mà không cần xác thực tới các đường dẫn: /api/auth/register và /api/auth/login.
Yêu cầu tất cả các đường dẫn API khác bắt đầu bằng /api/** phải được xác thực.
Vô hiệu hóa tính năng form login mặc định mà Spring Security cung cấp.
Cấu hình bảo vệ CSRF để nó phù hợp với REST API của bạn. Bạn có thể chọn vô hiệu hóa CSRF an toàn cho các HTTP methods như POST, PUT, DELETE, v.v., hoặc nghiên cứu và áp dụng cách sử dụng CookieCsrfTokenRepository.withHttpOnlyFalse() để quản lý CSRF token một cách hiệu quả trong môi trường stateless.