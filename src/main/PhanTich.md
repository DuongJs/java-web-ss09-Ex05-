## Phan 1 - Kien truc va luong xu ly

### Mo ta luong hoat dong

Nguoi dung chon ngon ngu tren giao dien, vi du `?lang=ja` hoac `?lang=ko`.
Request sau do duoc gui len server kem theo tham so `lang`.

Spring se su dung `LocaleChangeInterceptor` de nhan biet request nay, doc gia tri `lang` va cap nhat ngon ngu hien tai.

Tiep theo, `LocaleResolver` dam nhiem viec luu lai lua chon ngon ngu cua nguoi dung bang cookie hoac session.

Khi giao dien duoc render lai, Thymeleaf doc cac key trong file `.properties` ung voi locale dang duoc ap dung va hien thi noi dung da dich.

Neu nguoi dung quay lai o lan truy cap sau, he thong se nap lai ngon ngu da duoc luu truoc do va hien thi dung ma khong can chon lai.

---

## Phan 3 - Kich ban test rui ro voi du lieu `?lang=ar`

### Muc tieu

Kiem tra he thong co xu ly an toan khi nguoi dung nhap ma ngon ngu khong duoc ho tro, cu the la `ar`, va co tu dong fallback ve tieng Anh theo co che i18n cua Spring hay khong.

### Cac buoc thuc hien

1. Truy cap trang chu bang URL mac dinh: `/`.
2. Nhap truc tiep duong dan: `/?lang=ar`.
3. Theo doi noi dung hien thi tren giao dien, nhu `Hello`, `Cart`, `Promotion`.
4. Kiem tra ma phan hoi HTTP cung voi log cua server.

### Ket qua mong doi

- He thong khong nem exception, khong bi loi 500 va khong xuat hien trang trang.
- Locale duoc dua ve mac dinh la `en`.
- Giao dien hien thi noi dung tieng Anh tu file `messages.properties`.

### Ket qua thuc te

- Request `/?lang=ar` van duoc `LocaleChangeInterceptor` doc thong qua tham so `lang`.
- Gia tri `ar` khong thuoc tap locale ho tro (`en`, `ja`, `ko`) nen duoc dua ve `Locale.ENGLISH` trong `parseLocaleValue(...)`.
- Trang van duoc render binh thuong qua `index.html`, va toan bo noi dung hien thi bang tieng Anh.
- Khong xay ra loi lam dung he thong; co che fallback hoat dong dung nhu mong muon.

### Giai thich co che fallback

- `CookieLocaleResolver` duoc dat `defaultLocale = Locale.ENGLISH` de bao dam luon co ngon ngu mac dinh an toan.
- `LocaleChangeInterceptor` cau hinh `paramName = "lang"` va `ignoreInvalidLocale = true` de tranh nem loi khi nhan locale khong hop le.
- Phan xu ly custom trong `parseLocaleValue(...)` bao dam moi gia tri ngoai whitelist deu duoc dua ve `en`.

---

### Cong cu nhan biet thay doi ngon ngu

Thanh phan duoc Spring su dung de nhan tham so `lang` tren URL va xu ly chuyen doi ngon ngu la `LocaleChangeInterceptor`.

---

### Cach luu lua chon ngon ngu

Lua chon: `CookieLocaleResolver`

Ly do:
Cookie duoc luu o phia client, vi vay ngon ngu da chon van duoc giu lai ngay ca khi nguoi dung dong trinh duyet va truy cap lai vao ngay hom sau.
`SessionLocaleResolver` chi ton tai trong pham vi session, nen khi dong trinh duyet thi thong tin se mat.
Yeu cau cua bai can ghi nho lau dai, do do su dung cookie la phu hop hon.
