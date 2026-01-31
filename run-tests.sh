#!/bin/bash
echo "Запуск тестового проекта"
echo ""

echo "1. Запуск веб-тестов"
mvn clean test -DsuiteXmlFile=testng-web.xml

echo ""
echo "2. Запуск мобильных тестов"
echo "Убедитесь, что Appium сервер запущен на http://127.0.0.1:4723"
mvn clean test -DsuiteXmlFile=testng-mobile.xml

echo ""
echo "Тестирование завершено"