# Cavablar

## 2.3 - `@Valid` olmadan nə baş verir?

`@Valid` silinəndə Spring `CreateBookRequest` obyektinin üzərindəki validasiya annotasiyalarını işə salmır. Buna görə boş ad, səhv ISBN və `0` səhifə kimi məlumatlar controller-ə çatır və tətbiq həmin obyektlə işləməyə davam edir. `@Valid` qaytarılanda Spring MVC request body-ni controller metodu işləməzdən əvvəl yoxlayır və səhv olduqda `MethodArgumentNotValidException` yaradır; qlobal handler bunu 400 JSON cavabına çevirir.

## 4.2 - JWT payload

Verilən tokenin payload hissəsində `sub` dəyəri `anna`, `role` dəyəri isə `USER`-dir.

## 4.3 - Suallar

1. **Autentifikasiya** istifadəçinin kimliyini yoxlamaqdır; **avtorizasiya** həmin istifadəçinin hansı əməliyyata icazəsi olduğunu müəyyən edir. Məsələn, kitabxanada kartla oxucunu tanımaq autentifikasiya, yalnız kitabxanaçının kitab silə bilməsi avtorizasiyadır.
2. `401` istifadəçi daxil olmadıqda və ya kimliyi təsdiqlənmədikdə, `403` isə istifadəçi tanındığı halda həmin əməliyyata icazəsi olmadıqda qaytarılır.
3. Filter zənciri request-i ardıcıl yoxlayan və dəyişən təhlükəsizlik filter-lərindən ibarətdir. O controller-dən əvvəl işləyir ki, autentifikasiya və avtorizasiya keçməyən request controller-ə çatmasın.
4. Parolun özünü saxlamaq sızma zamanı parolu birbaşa açır. Hash birtərəfli çevirmədir və salt ilə birlikdə oğurlanmış verilənlər bazasının istifadəsini çətinləşdirir.
5. JWT üç hissədən ibarətdir: header, payload və signature. İmza tokenin dəyişdirilib-dəyişdirilmədiyini yoxlamağa kömək edir.
6. Qısa ömür oğurlanmış tokenin istifadə edilə biləcəyi vaxtı azaldır. Refresh token istifadəçini yenidən parol daxil etməyə məcbur etmədən yeni qısaömürlü access token almaq üçündür.
7. JWT payload-u kodlaşdırılmışdır, şifrələnmiş deyil və onu oxumaq mümkündür. Parol tokenə qoyulsa, tokeni görən hər kəs parolu əldə edə bilər.
