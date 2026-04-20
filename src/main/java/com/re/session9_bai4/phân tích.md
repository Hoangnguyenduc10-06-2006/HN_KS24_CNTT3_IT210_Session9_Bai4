
Dữ liệu không lộ ra client → tránh bị sửa Code rõ ràng, dễ quản lý
server giữ được dữ liệu an toàn, dữ liệu được lưu một cách gọn gàng hơn là việc lưu chúng thông qua nhiều form, nhưng nhược điểm nếu không dọn dẹp thì server bị phình to và có theer tràn
nhưng có thể dọn dẹp sau khi sử dụng


Bảng phân tích : 








Tiêu chí                          |Hidden Input	                                  |SessionAttributes
Vị trí lưu	                      |Client (trong HTML)	                          |Server (trong session)
Bảo mật	                          |Thấp – người dùng có thể sửa (F12)	          |Cao hơn – client không can thiệp
Truyền dữ liệu	                  |Phải nhét qua từng form/request	              |Tự động giữ giữa các request
Độ rõ ràng code	                  |Dễ rối khi nhiều form	                      |Gọn, dễ quản lý
Tài nguyên	                      |Không dùng RAM server	                      |Tốn RAM server
Rủi ro	                          |Bị giả mạo dữ liệu	                          |Dễ bị đầy session nếu không xóa