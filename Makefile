.PHONY: build, clean, copy

build:
	./gradlew

clean:
	./gradlew clean build

copy:
	cp build/libs/Improvement-1.0.0.jar map/plugins/Improvement-1.0.0.jar