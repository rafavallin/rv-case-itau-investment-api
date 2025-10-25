.PHONY: build run clean docker

build:
	mvn -DskipTests package

run: build
	java -jar target/rv-case-itau-investment-api-0.0.1-SNAPSHOT.jar

clean:
	mvn clean

docker: build
	docker build -t rv-case-itau-investment-api:latest .
