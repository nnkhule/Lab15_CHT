# Лаб 15 — Git workflow, PR review ба CI

**Оюутан:** Б. Энхбаяр
**Оюутны код:** B232270018
**Ажилласан хэлбэр:** Ганцаараа

## Орчны хувилбар

`results/versions.txt`-ийн гаралт:

```text
openjdk version "17.0.20.1" 2026-08-18
OpenJDK Runtime Environment Temurin-17.0.20.1+1 (build 17.0.20.1+1)
OpenJDK 64-Bit Server VM Temurin-17.0.20.1+1 (build 17.0.20.1+1, mixed mode, sharing)
Apache Maven 3.9.15 (98b2cdbfdb5f1ac8781f537ea9acccaed7922349)
Maven home: C:\Program Files\apache-maven-3.9.15
Java version: 17.0.20.1, vendor: Eclipse Adoptium, runtime: C:\Program Files\Eclipse Adoptium\jdk-17.0.20.101-hotspot
Default locale: en_US, platform encoding: Cp1252
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

Эхлэлийн шалгалт `results/mvn-verify-start.txt`-д хадгалагдсан. Энэ нь 4 тесттэй starter код дээр `BUILD SUCCESS`, 0 Checkstyle зөрчил, JaCoCo босго хангагдсаныг харуулна.

## 1. `main` branch-ийн хамгаалалт

GitHub-д `Protect main - Lab 15` ruleset-ийг идэвхжүүлсэн.

- `main`-д өөрчлөлт оруулахад Pull Request заавал; ганцаарчилсан хувилбар тул required approvals = 0.
- `build` status check амжилттай байх, салаа `main`-тай up-to-date байхыг шаардана.
- Force-push-ийг хориглосон; bypass жагсаалт хоосон.
- Merge хийх зөвшөөрөгдсөн арга: squash.

Шууд push шалгахад GitHub татгалзсан. `results/direct-push-rejected.txt`-ийн гол мөрүүд:

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## 2–3. PR #1 ба ганцаарчилсан review

[PR #1 — multiply, divide](https://github.com/nnkhule/Lab15_CHT/pull/1) ногоон CI-тайгаар squash merge хийгдсэн. `multiply` болон бүхэл `divide` аргыг нэмсэн. Хуваарь 0 үед заасан мессежтэй `IllegalArgumentException` шиднэ. PR-ийн тайлбарт өөрчлөлт, шалтгаан, тестийн үр дүнг тусад нь бичсэн.

Нэг цагийн завсарласны дараа `review-checklist.md`-ийн Correctness болон Tests чиглэлээр өөрийн diff-ийг шалгаж, хоёр inline асуулт тавьж тус бүрд нь хариулсан. Хоёуланг нь зөвшөөрч, Java `int`-ийн boundary үр дүнг тестээр тодорхой болгосон.

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
| --- | --- | --- |
| `Integer.MAX_VALUE * 2` нь `int` overflow-оор -2 болж wraparound хийнэ. Энэ үр дүн зориудынх уу? | Correctness, Tests | Зөвшөөрсөн. `multiplyOverflowWrapsAccordingToIntSemantics` тест нэмээд Java-ийн `int` зан төлөвийг баримтжуулсан. |
| `Integer.MIN_VALUE / -1` нь overflow-оор `Integer.MIN_VALUE` буцаадаг. Энэ үр дүн тесттэй юу? | Correctness, Tests | Зөвшөөрсөн. `divideMinimumIntegerByNegativeOne` тест нэмээд хязгаарын үр дүнг баримтжуулсан. |

Хоёр олдвор хоёулаа зөв байсан; няцаасан олдвор байгаагүй. Inline сэтгэгдэл, хариу болон шийдвэрийг `review-ai.md`-д тэмдэглэсэн. PR #1-ийн локал ногоон шалгалт `results/mvn-verify-pr1.txt`-д бий: 13 тест тэнцсэн.

## 4. PR #2 — CI-ийн улаан → ногоон үе шат

[PR #2 — percent ба шаталсан CI шалгалт](https://github.com/nnkhule/Lab15_CHT/pull/2) гурван commit-той, эцсийн ногоон CI-ийн дараа squash merge хийгдсэн.

1. `feat: percent (deliberately bad)` — зааврын дагуу `Percent_Of`, хаалтгүй `if`, зайгүй оператор оруулсан. Checkstyle эхэлж унасан; `results/pr2-1-checkstyle.txt`-д `There are 6 errors reported by Checkstyle` болон `You have 6 Checkstyle violations` гэж байна.
2. `style: fix percent method formatting` — зөвхөн нэршил, хаалт, зайг засаж, тест нэмээгүй. Checkstyle 0 зөрчилтэй болж, JaCoCo дараа нь унасан. `results/pr2-2-coverage.txt`-д `lines covered ratio is 0.70, but expected minimum is 0.80` гэсэн мөр бий.
3. `test: cover percent calculations` — `percentOf`-ийн энгийн утга болон тэг хуваарийн салбарыг шалгах хоёр тест нэмсэн. `results/pr2-3-green.txt`-д 15 тест тэнцэж, Checkstyle болон JaCoCo амжилттай болсон.

Эхний улаан логт JaCoCo харагдахгүй. Checkstyle нь Maven-ийн `validate` шатанд ажилладаг тул тэр шатанд build зогсож, `verify` шатанд холбогдсон JaCoCo шалгалт огт ажиллаагүй. Хэв маягийг зассаны дараа л Maven Surefire тестээ ажиллуулж, JaCoCo-ийн `verify` шалгалтад хүрсэн.

## Дүгнэлт

Review миний ашигласан API-ийн хоёр захын тохиолдлыг илрүүлсэн: үржүүлэлтийн overflow болон `Integer.MIN_VALUE / -1`-ийн үр дүнг. Эдгээрийг Java-ийн `int` дүрэмтэй нийцүүлэн тестээр тодорхой болголоо. CI Checkstyle-ийн нэршил, хаалт, операторын зайг хүн анзааралгүй өнгөрөөж болохоор үед барьсан. Coverage gate хэв маягийн алдааг зассаны дараа `percentOf`-ийн шалгагдаагүй кодыг илрүүлсэн. Maven-ийн lifecycle-ийн дараалал нь эхний CI логт JaCoCo гараагүй шалтгааныг тайлбарлав. PR #2-ыг гурван жижиг commit болгон хуваахад аль засварын дараа аль хаалга унасныг ойлгоход хялбар байв. Энэ Git workflow болон review checklist-ийг цаашдын курсын төслүүдэд хэрэглэнэ.
