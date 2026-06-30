TP 4: Développement d’un Serveur TCP Multi-Thread avec Pool de Threads


Objectif

L’objectif de ce TP est de développer un serveur TCP multi-thread capable de :
- Gérer plusieurs clients simultanément
- Utiliser un pool de threads (ExecutorService)
- Répondre aux messages envoyés via Telnet

Les tests seront réalisés à l’aide du client Telnet.

Contexte

Vous devez développer un serveur Java qui :

- Écoute sur le port 5000
- Accepte plusieurs connexions clients
- Traite chaque client dans un thread provenant d’un pool fixe
- Répond dynamiquement aux messages envoyés
- 
Les clients se connecteront via la commande :
telnet localhost 5000

------------------------------

Tâches à réaliser

Tâche 1 : Création du serveur principal

![Capture1.PNG](captures/Capture1.PNG)

Tâche 2 : Création du gestionnaire de client

![Capture2.PNG](captures/Capture2.PNG)

Tâche 3 : Affichage et journalisation

Tests à réaliser
1. Lancer le serveur
2. Ouvrir plusieurs fenêtres CMD
3. Dans chaque fenêtre, exécuter : telnet localhost 5000
4. Envoyer des messages différents
5. Vérifier que :

○ Les clients sont traités en parallèle
○ Le serveur ne bloque pas
○ Le nombre de threads actifs ne dépasse pas 5

![Capture3.PNG](captures/Capture3.PNG)

![Capture4.PNG](captures/Capture4.PNG)