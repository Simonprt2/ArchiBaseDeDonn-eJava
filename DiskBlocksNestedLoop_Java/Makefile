# Makefile pour TP3 - Disk Blocks Nested Loop
# Nom : Pariat
# Prénom : Simon
# TP n°3 V1

# Configuration
JAVAC = javac
JAVA = java
JUNIT_JAR = lib/junit-platform-console-standalone-1.9.3.jar
SRC_DIR = src
TEST_DIR = test
BIN_DIR = bin
TEST_BIN_DIR = test-bin
BDD_DIR = BDD
MAIN_CLASS = Main
TEST_CLASS = DiskBlockManagerTest

# Couleurs pour l'affichage
GREEN = \033[0;32m
RED = \033[0;31m
BLUE = \033[0;34m
NC = \033[0m # No Color

ORIGINAL_FILES = B00.txt B01.txt B03.txt B04.txt B06.txt B07.txt B10.txt B12.txt B13.txt B14.txt B15.txt B16.txt B20.txt B25.txt B39.txt B50.txt B55.txt B56.txt B60.txt B63.txt B65.txt B66.txt B67.txt B71.txt B82.txt B85.txt B87.txt B88.txt B89.txt

# Cible par défaut
all: compile test run

# Compilation du projet principal
compile:
	@echo "$(BLUE)🔨 Compilation des sources...$(NC)"
	@mkdir -p $(BIN_DIR)
	$(JAVAC) -d $(BIN_DIR) $(SRC_DIR)/*.java
	@echo "$(GREEN)✅ Compilation principale terminée$(NC)"

# Compilation des tests
compile-test: compile
	@echo "$(BLUE)🔨 Compilation des tests...$(NC)"
	@mkdir -p $(TEST_BIN_DIR)
	$(JAVAC) -cp "$(BIN_DIR):$(JUNIT_JAR)" -d $(TEST_BIN_DIR) $(TEST_DIR)/*.java
	@echo "$(GREEN)✅ Compilation des tests terminée$(NC)"

# Exécution des tests unitaires avec mode test activé
test: compile-test
	@echo "$(BLUE)🧪 Lancement des tests unitaires...$(NC)"
	$(JAVA) -Dtest.mode=true -jar $(JUNIT_JAR) --class-path "$(BIN_DIR):$(TEST_BIN_DIR)" --scan-class-path --include-classname=".*Test" --details=tree
	@echo "$(GREEN)✅ Tests terminés$(NC)"

# Exécution du programme principal
run: compile
	@echo "$(BLUE)🚀 Exécution du programme principal...$(NC)"
	$(JAVA) -cp $(BIN_DIR) $(MAIN_CLASS)
	@echo "$(GREEN)✅ Programme terminé - vérifiez RSDump.txt$(NC)"

# Exécution de la version optimisée NL2
run-nl2: compile
	@echo "$(BLUE)🚀 Exécution de la version optimisée NL2...$(NC)"
	$(JAVA) -cp $(BIN_DIR) DiskBlockManagerV3NL2
	@echo "$(GREEN)✅ Version NL2 terminée$(NC)"

# Nettoyage des fichiers générés
clean:
	@echo "$(BLUE)🧹 Nettoyage...$(NC)"
	rm -rf $(BIN_DIR) $(TEST_BIN_DIR) RSDump.txt TEST_BDD/
	@echo "$(GREEN)✅ Nettoyage terminé$(NC)"

# Nettoyage complet (y compris les résultats)
clean-all: clean
	@echo "$(BLUE)🧹 Nettoyage sécurisé...$(NC)"
	@if [ -d "$(BDD_DIR)" ]; then \
		for file in $(ORIGINAL_FILES); do \
			if [ -f "$(BDD_DIR)/$$file" ]; then \
				cp "$(BDD_DIR)/$$file" "$(BDD_DIR)/$$file.backup"; \
			fi; \
		done; \
		rm -f $(BDD_DIR)/B*.txt; \
		for file in $(ORIGINAL_FILES); do \
			if [ -f "$(BDD_DIR)/$$file.backup" ]; then \
				mv "$(BDD_DIR)/$$file.backup" "$(BDD_DIR)/$$file"; \
			fi; \
		done; \
	fi
	@echo "$(GREEN)✅ Nettoyage sécurisé terminé$(NC)"

# Préparation de l'environnement de test
setup-test-data:
	@echo "$(BLUE)📁 Création des données de test...$(NC)"
	@mkdir -p $(BDD_DIR)
	@echo "$(YELLOW)⚠️  Copiez vos fichiers BDD originaux dans le dossier $(BDD_DIR)/$(NC)"
	@echo "$(YELLOW)   Fichiers nécessaires: B00.txt, B03.txt, B16.txt, B13.txt, B85.txt, etc.$(NC)"

# Affichage de l'aide
help:
	@echo "$(BLUE)📋 Commandes disponibles:$(NC)"
	@echo "$(GREEN)make all$(NC)        - Compile, teste et exécute"
	@echo "$(GREEN)make compile$(NC)    - Compile le projet"
	@echo "$(GREEN)make test$(NC)       - Compile et exécute les tests"
	@echo "$(GREEN)make run$(NC)        - Exécute le programme principal"
	@echo "$(GREEN)make run-nl2$(NC)    - Exécute la version optimisée NL2"
	@echo "$(GREEN)make clean$(NC)      - Nettoie les fichiers compilés"
	@echo "$(GREEN)make setup-test-data$(NC) - Crée les données de test"
	@echo "$(GREEN)make help$(NC)       - Affiche cette aide"

# Cible pour vérifier l'environnement
check-env:
	@echo "$(BLUE)🔍 Vérification de l'environnement...$(NC)"
	@which $(JAVAC) > /dev/null && echo "$(GREEN)✅ javac trouvé$(NC)" || echo "$(RED)❌ javac non trouvé$(NC)"
	@which $(JAVA) > /dev/null && echo "$(GREEN)✅ java trouvé$(NC)" || echo "$(RED)❌ java non trouvé$(NC)"
	@[ -f "$(JUNIT_JAR)" ] && echo "$(GREEN)✅ JUnit trouvé$(NC)" || echo "$(RED)❌ JUnit non trouvé dans $(JUNIT_JAR)$(NC)"
	@echo "$(GREEN)✅ Vérification terminée$(NC)"

.PHONY: all compile compile-test test run run-nl2 clean clean-all setup-test-data help check-env