FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY src/main/java/Calculator.java .
COPY src/test/java/CalculatorTest.java .

RUN javac Calculator.java CalculatorTest.java

RUN java CalculatorTest

CMD ["java", "Calculator"]
