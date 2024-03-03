# Makefile pour compiler le jeu Exapunks

# Définition des variables
JAVAC=javac
SOURCES=$(wildcard *.java)
CLASSES=$(SOURCES:.java=.class)
MAIN_CLASS=Main

# Cible par défaut
all: $(CLASSES)

# Règle pour compiler les fichiers Java
$(CLASSES): $(SOURCES)
	$(JAVAC) $(SOURCES)

# Exécuter le programme
run: all
	java -cp . $(MAIN_CLASS)

# Nettoyer les fichiers compilés
clean:
	rm -f *.class

