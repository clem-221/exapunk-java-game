🎮 EXAPUNK - Version Java Swing
Une reproduction simplifiée du célèbre jeu de réflexion et de programmation, développée dans le cadre d'un projet académique à l'Université Sorbonne Paris Nord.

📝 Présentation du projet
Ce projet consiste à recréer les mécaniques de base d'EXAPUNK en utilisant le langage Java. 
L'objectif était de manipuler les interfaces graphiques et la gestion d'événements en temps réel.
J’étais chargé de tout ce qui touche à l’affichage de la fenêtre du jeu et des robots, l’interface, le design mais aussi les actions après appuie sur un
bouton (que ce soit le bouton RUN, STEP, PAUSE ou bien STOP, par raccourci clavier ou bien par clic avec la souris) .

-Mes principaux défis lors de la création de l'interface graphique furent de réussir à créer le plateau sur lequel les robots exapunks pourraient se déplacer,
avec les bonnes dimensions, d'intégrer les éditeurs de textes utilisés par le joueur pour faire déplacer les robots, mais surtout de réussisr à coordoner le tout
avec le code fourni par le responsable des événements asynchrones.
Après plusieurs tests, j'ai réussi à avoir un résulat satisfaisant niveau graphique, et à faire en sorte que les actions listener soient correctement synchronisés 
avec les tous les éléments composant l'interface graphique.

-Ce que j’aurai fait différemment si j’avais recommencé le projet
J’aurai approfondi mes recherches pour améliorer le design du jeu, notamment la police des écritures, changer le design des boutons afin qu’ils ressemblent un peu
plus aux boutons que l’on retrouve dans les vrais jeux vidéos. j'aurai également appris à créer plusieurs fenêtres interconnectées afin voir le changement de fenêtre
aptès chaque niveau dans le jeu.

Vous verrez plus en détail les classes que j'ai eu l'occasison d'inplémenter dans mon rapport de projet.

🚀 Fonctionnalités clés
Interface Graphique : Entièrement développée avec Java Swing.  
Interactions Utilisateurs : Gestion fluide des entrées clavier via des ActionListener et KeyListeners.  
Ambiance Sonore : Intégration d'une musique de fond avec l'API Javax.sound.  
Logique de Jeu : Système de déplacement et de résolution d'énigmes basé sur une architecture orientée objet.

🛠️ Technologies utilisées
Langage : Java   
Bibliothèques : Swing (GUI), AWT (Événements), Javax.sound (Audio) 
Outils : Git pour le versioning, Mattermost.

📦 Installation et Lancement
Cloner le dépôt : $git clone https://github.com/clem-221/exapunk-java-game.git
Compiler le projet : (Si tu utilises un IDE comme IntelliJ ou Eclipse, importe simplement le projet).
Lancer le jeu : Exécuter la classe principale (ex: Main.java).

👤 Auteurs
Clément SENE - Étudiant en licence 2 Informatique | Responsable du développement de l'interface graphique (Swing), gestion des entrées clavieret souris, et intégration audio. | LinkedIn : linkedin.com/in/clement-sene  
Kaba SAKHO - Étudiant en licence 2 Informatique | Chef de projet
Badr - Étudiant en licence 2 Informatique | Responsable du code métier
Sara - Étudiant en licence 2 Informatique | Responsable 
Idriss Gomis - Étudiant en licence 2 Informatique | Responsable des évébements asynchrones
