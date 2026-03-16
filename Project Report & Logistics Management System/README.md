roject: Report & Logistics Management System
Description

Бұл жоба структурные паттерны проектирования қолдану арқылы жасалған.

Жоба екі негізгі бөліктен тұрады:

Decorator Pattern – интернет-магазин отчет жүйесі

Adapter Pattern + Factory – логистика жүйесін интеграциялау

1. Decorator Pattern (Report System)

Decorator паттерні отчеттарға қосымша функционалдарды динамикалық қосуға мүмкіндік береді.

Негізгі компоненттер

IReport

Отчет интерфейсі.

generate()
Негізгі отчеттар

SalesReport

UserReport

Декораторлар

DateFilterDecorator

SortingDecorator

CsvExportDecorator

PdfExportDecorator

SalesAmountFilterDecorator

Мысал
IReport report = new SalesReport();

report = new DateFilterDecorator(report);
report = new SortingDecorator(report);
report = new CsvExportDecorator(report);
2. Adapter Pattern (Logistics System)

Логистика жүйесінде әртүрлі сыртқы қызметтердің интерфейстері әртүрлі болады.
Adapter паттерні оларды бір интерфейс арқылы қолдануға мүмкіндік береді.

Интерфейс
IInternalDeliveryService
Негізгі сервис
InternalDeliveryService
Сыртқы логистика қызметтері

ExternalLogisticsServiceA

ExternalLogisticsServiceB

ExternalLogisticsServiceC

Адаптерлер

LogisticsAdapterA

LogisticsAdapterB

LogisticsAdapterC

Factory Pattern

DeliveryServiceFactory пайдаланушы талабына байланысты дұрыс логистика сервисін қайтарады.

DeliveryServiceFactory.getService("A");
DeliveryServiceFactory.getService("B");
DeliveryServiceFactory.getService("internal");
Нәтиже

Жүйе келесі мүмкіндіктерді қамтамасыз етеді:

✔ Отчеттарға жаңа функцияларды динамикалық қосу
✔ Бірнеше декораторды бірге қолдану
✔ Әртүрлі логистика сервистерін бір интерфейс арқылы пайдалану
✔ Factory арқылы қажетті сервисті таңдау
✔ Жеткізу бағасын есептеу