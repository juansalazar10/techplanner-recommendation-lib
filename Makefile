CC = gcc
CFLAGS = -std=c99 -Wall -Wextra -O2
SRC = main.c models.c service.c validator.c
TARGET = recommendation-lib.exe

.PHONY: all clean run

all: $(TARGET)

$(TARGET): $(SRC)
	$(CC) $(CFLAGS) -o $@ $^

run: $(TARGET)
	./$(TARGET)

clean:
	rm -f $(TARGET)
