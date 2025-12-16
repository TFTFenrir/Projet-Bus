# COO Projet

Ce projet de COO est réalisé par :
* **Ismael KOUBAA**
* **Guillaume Goetghebeur**

Eleves en L3 INFORMATIQUE à l'Université de Lille

## Introduction
Nous utiliserons ici les connaissances et compétences acquises lors des cours de POO et de COO afin de mettre en place un système autonome de location de vélo.\
Notre modélisation et notre code seront écrit de sorte à respecter les principes **SOLID** et utiliseront les *designs pattern* utiles.\
Le programme final modélisera un enchainement aléatoire de retrait/dépot de véhicule, tout étant relié par un seul centre de contrôle.

## How To
Pour limiter le nombre de commandes, un Makefile a été mis en place. Les différentes commandes qui vous seront données utiliseront ce Makefile et devront être exécutées dans le répertoire **coo-projet/**
### Compilation
Afin de compiler l'ensemble des fichiers source de ce projet, vous devrez utiliser la commande suivante :
```bash
make vehicle
```
Tous les fichiers classes résultants de cette commande se trouveront dans le répertoire **coo-projet/classes/** que vous pourrez nettoyer en utilisant la commande :
```bash
make clean
```

### Documentation 
Pour générer la documentation du projet, vous pourrez utiliser la commande :
```bash 
make doc
```
Vous pourrez ensuite consulter cette documentation en ouvrant le fichier **coo-projet/doc/index.html** dans votre navigateur préféré :).
Tous les fichiers liés à la documentation résultants de cette commande se trouveront dans le répertoire **coo-projet/doc/** que vous pourrez nettoyer en utilisant la commande :
```bash
make clean
```

### Test
Pour compiler et exécuter l'ensemble des classes de tests,vous pouvez utiliser la commande :
```bash
make test
```

### Execution du code
Aprés avoir compilé l'ensemble du code (sans erreurs bien sûr) vous pourrez exécuter le-dît code.
L'exécution du code utilisera, elle aussi, le Makefile, avec la commande :
```bash
make run ARGS='NB_ITE NB_STATION NB_USER'
```
Ici, les valeurs de **NB_ITE**, **NB_STATION** et **NB_USER** sont laissées à votre libre choix, mais doivent tout de même être comprise dans des intervalles définis.
Pour connaître ces intervalles, vous pouvez lancer la commande sans arguments ce qui affichera le message suivant :
```bash
Usage : java -classpath classes Main {NB_ITERATION} {NB_STATIONS} {NB_USER}
Or : make run ARGS='{NB_ITERATION} {NB_STATIONS} {NB_USER}'
where :
{NB_ITERATION} -> Number of iteration you want in the Simulation. Must be between 1 and VALEUR_INDICATIVE
{NB_STATION} -> Number of Station you want in the Simulation. Must be between 1 and VALEUR_INDICATIVE
{NB_USER} -> Number of User you want in the Simulation. Must be between 1 and VALEUR_INDICATIVE
```
Ce message s'affichera également si vous tentez d'exécuter le code avec des arguments invalides.
Une fois que vous avez correctement réussi à exécuter le code, la simulation débutera avec les paramètres que vous avez choisis.

### Archive JAR
Aprés avoir compilé l'ensemble du code du projet, vous pourrez créer une archive du projet et exécuter la dîte archive.
#### Création d'une archive JAR
Pour créer l'archive JAR contenant le code du projet, vous pouvez utiliser la commande :
```bash
make archive.jar
```
Ce qui créera le répertoire **jar/** qui contiendra **archive.jar**.
Ce répertoire pourra être nettoyé en utilisant la commande :
```bash 
make clean
```

#### Exécution de l'archive
Vous pourrez exécuter l'archive, aprés l'avoir créé, à l'aide de la commande :
```bash 
make archive ARGS='NB_ITE NB_STATION NB_USER'
```
Comme pour une exécution normale, le message suivant s'affichera si vos paramètres sont incorrects :
```bash 
Usage : java -classpath classes Main {NB_ITERATION} {NB_STATIONS} {NB_USER}
Or : make run ARGS='{NB_ITERATION} {NB_STATIONS} {NB_USER}'
where :
{NB_ITERATION} -> Number of iteration you want in the Simulation. Must be between 1 and VALEUR_INDICATIVE
{NB_STATION} -> Number of Station you want in the Simulation. Must be between 1 and VALEUR_INDICATIVE
{NB_USER} -> Number of User you want in the Simulation. Must be between 1 and VALEUR_INDICATIVE
```

## Elements de conception
### Structure globale du projet
Le projet est structuré en plusieurs paquetages de façon à diviser les tâches :
```bash
coo-proojet / 
    | src                           #Code source du projet
        | control                   #Gère tout ce qui est lié au centre de contrôle
            | operator              #Gère les différents opérateurs (réparateur,voleur,ect)
            | redistribution        #Gère les différentes stratégie de redistribution de véhicule
        | exception                 #Contient toutes les exception créées pour ce projet
        | factory                   #Contient un registre qui contient toutes les factory pour les utiliser dans le programme principal
        | simulation                #Squelette d'une simulation
        | station                   #Gère tout ce qui est lié aux Stations
            | event                 #Gère tous les évenements qui peuvent survenir dans une station
            | listener              #Gère le coté Observer des Stations
        | user                      #Gère tout ce qui est lié aux utilisateurs
            | factory               #Contient toutes les factory permettant de créer des utilisateurs
        | vehicle                   #Gère tout ce qui est lié aux véhicules
            | accessory             #Gère toutes les décoration possibles pour les véhicules
                | factory           #Contient toutes les factory permettant d'ajouter des accessoires aux véhicules
            | factory               #Contient toutes les factory permettant de créer des véhicules
            | state                 #Gère les différents états possibles d'un véhicule
    | tests                         #Contient tout les tests permettant d'assurer le bon fonctionnement des différentes méthodes
        | ...                       #Constitué de la même manière que le dossier src
```

Nous allons maintenant expliquer chacune des implémentations dans ces paquetages et les différents patterns utilisés ainsi que leur utilité.

### Les objets User
La base de ces objets est la classe mère **User** qui intègre les comportements principaux de ces objets comme l'attribution de son argent, d'un nom lors de sa création ainsi que sa méthode pour louer un véhicule.
Cette méthode calcule d'ailleurs le montant payé par le User lors de la location en se basant sur un attribut **reduction**. 
Par exemple, le **StudentUser** a un attribut **reduction** initialisé à 0.1 car il paye la location 10% moins chère qu'un User standard.

->**TODO : Intégrer le diagramme UML des User**<-

#### Les Factory des User
Nous avons mis en place, en utilisant le design pattern **Factory Method**, des factory pour les différents types de User qui permettront au programme principal de créer différents types de User aléatoirement.
Toutes les factory implémenteront la classe **UserFactory** et redéfiniront la méthode *createUser()*. 

->**TODO : Intégrer le diagramme UML des UserFactory**<-

#### OCP friendly ?
Cette implémentation respecte le principe OCP car si on prend l'exemple que l'on veuille créer un nouveau type de User, **PremiumUser**, qui paierait ses locations avec 50% de réduction, on pourrait simplement créer la classe correspondante qui hériterait de User et qui attribuerait à sa création une réduction égale à 0.5.
Il faudrait ensuite créer la factory correspondante pour que ce soit intégré au programme sans modifications du code source. Sachant que les tests ont été fait en utilisant la *Factory Method*, il suffirait, pour tester cette nouvelle classe, de créer la classe de test correspondante qui hériterait de **UserTest**.

### Les objets Vehicle
La base de ces objets est la classe mère abstraite **Vehicle** qui intègre les comportements principaux d'un véhicule et qui est héritée par les différents types de véhicules.
L'attribut redéfini par ses sous-classes est le prix qui varie selon le véhicule. Notre implémentation n'intègre que des vélos avec la classe **Bike** mais pourrait tout à fait en intégrer d'autres qui hériterait de **Vehicle**, nous en reparlerons plus tard.

#### Les Factory des Vehicle
Encore une fois en utilisant le pattern **Factory Method**, nous avons mis en place des factory permettant de créer des véhicules dans le ControlCenter de façon dynamique.
Ces classes de Factory qui créent des véhicules héritent toutes de la même classe **VehicleFactory** et redéfinissent toutes leur méthode *createVehicle()*.

#### Les Accessory
Comme le demande le sujet, un véhicule peut être équipé d'aucun, d'un seul ou bien de plusieurs accessoires. Pour implémenter cela, nous avons utilisé le pattern design **Decorator**. Chaque accéssoire sera donc un décorateur d'un objet **Vehicle** qui héritera de la classe **VehicleDecorator**.
Ainsi, les décorateurs pourront librement redéfinir les méthodes de **Vehicle** qu'ils veulent pour réécrire les différentes méthodes de la base qu'ils décorent.

##### Les Factory des Accessory
À nouveau, nous avons utilisé la **Factory Method** pour décorer dynamiquement des véhicules avec des accéssoires dans notre programme principal.
C'est exactement le même fonctionnement que les fois précédentes, ici la classe que toutes les factory implémentent est la classe **AccessoryFactory** et elles redéfiniront chacunes leur méthode *decorate(). 

#### Les State des Vehicle
Les véhicules ont quatre méthodes importantes : *rent()*, *deposit()*, *repair()* et *steal()*. Ces méthodes doivent agir différement selon l'état du véhicule car, par exemple, un véhicule cassé ne pourra pas être loué et ainsi de suite.
Pour éviter des conditionnels intempestifs, nous avons mis en place avec le design pattern **State** quatre états pour les véhicules selon s'ils sont disponibles (AvailableVehicle), loués (LocatedVehicle), cassés (BrokenVehicle) ou volés (StolenVehicle).
Ainsi, l'état d'un véhicule est un de ses attributs et c'est son état qui définit ses quatre méthodes importantes. L'état d'un véhicule peut donc être changé dynamiquement selon une situation donnée.

![Diagramme UML des State des Vehicle](UML/VehicleStateUML.png "Diagramme UML des State des Vehicle")

#### OCP friendly ?
Cette implémentation respecte le principe OCP car si on voulait par exemple ajouter un nouveau type de véhicule ou d'accéssoire, il nous suffirait de créer la classe source, la classe de sa factory et cette nouveauté serait alors directement implémenté dans le programme principal. Il n'y aurait alors aucune modification des classes sources déja éxistantes.

### Les objets liés aux Stations
Nous avons implémenté les stations comme étant composées d'une liste de Spot, eux même composé ou non d'un véhicule.
Ces stations sont toutes gérées par un même centre de contrôle, dont on reparlera plus tard, et doivent l'informer de chaques évenements qu'elles subissent.
Le centre de contrôle pourra utiliser des **StationTracker** pour gérer les différents évenements subit par les Stations. 
Pour mettre cela au point, nous avons utilisé le design pattern **Observer**, dont les Stations seront les sujets d'observation. Pour cela, nous avons implémenté plusieurs objets permettant aux Stations de notifier leur(s) observateur(s) : les Event.

#### Les Event
Les Event ont été mis au point afin d'êtres émis par une Station à son observateur à chaque action qu'elle subit. Par exemple, le **VehicleDepositedEvent** sera émis par une station à chaque fois qu'un véhicule sera retiré d'une station, le **StationEmptyEvent** à chaque fois qu'une station sera vide, ect.  

#### Le Listener
L'interface **StationListener** a été mise au point pour représenter les observateurs des stations. Cette même interface donne les signatures des méthodes permettant de "réagir" aux différents évenements.
Cette interface sera notamment implémentée par le **ControlCenter**.

### Les objets liés au ControlCenter
Le ControlCenter doit, selon la consigne, être unique et n'avoir qu'une seule instance. Nous avons pû mettre cela en place grâce au design pattern **Singleton**.
Le ControlCenter fera aussi partie du pattern **Observer** énoncé plutôt, car il implémentera **StationListener** et réagira aux différents évenements subits par les Stations.

#### La redistribution
L'une des façette les plus importantes du projet est la redistribution des véhicules si une station est vide/pleine depuis trop longtemps. Cette redistribution peut être effectuée de différentes manières, que l'on choisit.
Pour cela, nous avons utilisé le design pattern **Strategy**, qui nous permet de définir différents types de redistribution, toutes héritant de la classe abstraite **RedistributionStrategy**. Elles peuvent ainsi redéfinir librement leur méthode **redistribution()**.
La méthode *redistribution()* du ControlCenter reléguera donc son travail à la méthode du même nom de la strategie de redistribution qu'il a choisi.

#### Les Operator
Différents opérateurs peuvent agir sur les véhicules, sans que le ControlCenter ait à réguler leur comportement. Nous avons donc utilisé le design pattern **Visitor** pour que tous les opérateurs implémentent l'interface **Operator** qui a une méthode principale : *act()*.
Cette méthode leur permet de visiter le ControlCenter et d'agir en conséquence.

->**TODO : Ajouter l'UML du ControlCenter et du reste**<-

**TODO :finir les explications**











# Cahier des charges 

## Semaine 1 
* Modélisation du diagramme UML (sur starUML) et réflexion pour respecter le principe O.C.P 
* Organisation du dépôt
![diagrammeUML](UML/UMLv1.png)

## Semaine 2 
Modification du précédent UML et début d'écriture du code

## Semaine 3 
* Finalisation des UML de **Vehicle** et **VehicleState** :
![UML Vehicle](UML/VehicleUML.png "UML Vehicle")
![UML VehicleState](UML/VehicleStateUML.png "UML VehicleState")
* Ecriture des methodes de tests afin de s'assurer du bon fonctionnement des méthodes liées aux classes **Vehicle** et **VehicleState**
* Ecriture des Exceptions nécéssaires à ces tests 
* Ecriture des methodes principales des classes **Vehicle** et **VehicleState** 
* Vérification que les tests écrits précédemments sont corrects (Test -> **OK**)
* Début d'écriture des classes **Spot** et **ControlCenter**



# Explication des différentes implémentations

## Vehicle
Nous avons implémenter les Véhicules avec une classe mère abstraite qui défini la grande partie des méthodes nécéssaires. Hériteront ensuite de cette classe les différentes véhicules comme les vélos ou autre.
Nous avons modélisé les accessoires comme les paniers, les lampes excetera comme des Decorateurs de la classe Vehicle. 
Pour définir si le vehicule est libre, loué ou autre, nous avons modélisé des états qui répondront aux méthodes importantes de la classe Vehicle de manière différente. Un vehicule aura donc un attribut **state**
