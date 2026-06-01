# Phan tich logic CSRF cho bai tap

## 1) Khac biet co ban

- Web truyen thong (session-based):
  - Trinh duyet tu dong gui cookie session trong moi request.
  - Neu nguoi dung dang nhap, request gia mao tu site doc hai van co the kem cookie hop le.
  - CSRF token duoc dung de xac minh request den tu ung dung hop le (thuong tu form/page do server render).

- REST API stateless/token-based:
  - Server khong dua vao session cookie de nhan dien nguoi dung.
  - Client (mobile/web SPA) thuong gui access token qua header `Authorization`.
  - Trinh duyet khong tu dong chen `Authorization` cho domain khac nhu cookie, nen rui ro CSRF giam manh.
  - Vi vay, voi API thuong co the vo hieu CSRF cho endpoint API mot cach co kiem soat.

## 2) Vi sao khong duoc tat CSRF mot cach mu quang

- Neu ung dung van co login session + cookie, tat CSRF toan bo se mo cua cho request gia mao.
- Ke tan cong co the du nguoi dung click link/form doc hai de thuc thi hanh dong nhay cam (chuyen tien, doi mat khau...).
- Do do chi nen tat CSRF khi:
  - endpoint dung co che auth khong phu thuoc cookie session, va
  - pham vi tat CSRF duoc gioi han ro (vi du `/api/**`), va
  - co bo sung bao ve khac (JWT, CORS, input validation, rate limit, logging).

## 3) Lua chon da ap dung trong bai

- Cac endpoint API duoc dat duoi `/api/**` theo mo hinh stateless.
- CSRF duoc bo qua cho `/api/**` de tranh loi 403 khong can thiet cho mobile client.
- Form login mac dinh bi tat; endpoint cong khai: `/api/auth/register`, `/api/auth/login`.
- Moi endpoint con lai duoi `/api/**` bat buoc phai xac thuc.

