# Makefile pour TP2 - Architecture BD
JAVA = java
JAVAC = javac
JUNIT_JAR = lib/junit-platform-console-standalone-1.9.3.jar

# Dossiers
SRC_DIR = src
TEST_DIR = test
BIN_DIR = bin
TEST_BIN_DIR = test-bin
LIB_DIR = lib

# Fichiers sources
SOURCES = $(wildcard $(SRC_DIR)/*.java)
TEST_SOURCES = $(wildcard $(TEST_DIR)/*.java)

# Cibles principales
all: compile test

# Compilation
compile:
	@echo "Compilation des sources..."
	mkdir -p $(BIN_DIR)
	$(JAVAC) -d $(BIN_DIR) $(SOURCES)

# Compilation des tests
compile-test: compile
	@echo "Compilation des tests..."
	mkdir -p $(TEST_BIN_DIR)
	$(JAVAC) -d $(TEST_BIN_DIR) -cp $(BIN_DIR):$(JUNIT_JAR) $(TEST_SOURCES)

# Exécution des tests
test: compile-test
	@echo "Exécution des tests JUnit..."
	$(JAVA) -jar $(JUNIT_JAR) --class-path $(TEST_BIN_DIR):$(BIN_DIR) --scan-class-path

# Exécution du programme
run: compile
	@echo "Exécution du programme principal..."
	$(JAVA) -cp $(BIN_DIR) Main

# Nettoyage
clean:
	@echo "Nettoyage des fichiers compilés..."
	rm -rf $(BIN_DIR) $(TEST_BIN_DIR)

# Installation des dépendances
setup:
	@echo "Configuration de l'environnement..."
	mkdir -p $(LIB_DIR) $(SRC_DIR) $(TEST_DIR)
	# Télécharger JUnit si nécessaire
	# wget -O $(JUNIT_JAR) https://repo1.maven.org/maven.org/...

.PHONY: all compile compile-test test run clean setup