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
make all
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
make run ARGS='NB_ITE NB_STATION NB_USER OPTION'
```
Ici, les valeurs de **NB_ITE**, **NB_STATION** et **NB_USER** sont laissées à votre libre choix, mais doivent tout de même être comprise dans des intervalles définis.
La valeur **OPTION** est, comme son nom l'indique, optionnelle et permet de décider si la simulation sera interactive où non. Si vous souhaitez qu'elle le soit, indiquez l'option **-i** lors de l'execution, sinon ne donnez rien.
Pour connaître ces intervalles, vous pouvez lancer la commande sans arguments ce qui affichera le message suivant :
```bash
Usage : java -classpath classes Main {NB_ITERATION} {NB_STATIONS} {NB_USER} {OPTION}
Or : make run ARGS='{NB_ITERATION} {NB_STATIONS} {NB_USER} {OPTION}'
where :
{NB_ITERATION} -> Number of iteration you want in the Simulation. Must be between 1 and 200
{NB_STATION} -> Number of Station you want in the Simulation. Must be between 1 and 50
{NB_USER} -> Number of User you want in the Simulation. Must be between 1 and 22
{OPTION} "-i" if you want the simulation to be interactive, otherwise nothing.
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
Usage : java -classpath classes Main {NB_ITERATION} {NB_STATIONS} {NB_USER} {OPTION}
Or : make run ARGS='{NB_ITERATION} {NB_STATIONS} {NB_USER} {OPTION}'
where :
{NB_ITERATION} -> Number of iteration you want in the Simulation. Must be between 1 and 200
{NB_STATION} -> Number of Station you want in the Simulation. Must be between 1 and 50
{NB_USER} -> Number of User you want in the Simulation. Must be between 1 and 22
{OPTION} "-i" if you want the simulation to be interactive, otherwise nothing.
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

![UML des User](UML/UML-User.png "UML des User")

#### Les Factory des User
Nous avons mis en place, en utilisant le design pattern **Factory Method**, des factory pour les différents types de User qui permettront au programme principal de créer différents types de User aléatoirement.
Toutes les factory implémenteront la classe **UserFactory** et redéfiniront la méthode *createUser()*. 

![UML des UserFactory](UML/UML-UserFactory.png "UML des UserFactory")

#### OCP friendly ?
Cette implémentation respecte le principe OCP car si on prend l'exemple que l'on veuille créer un nouveau type de User, **PremiumUser**, qui paierait ses locations avec 50% de réduction, on pourrait simplement créer la classe correspondante qui hériterait de User et qui attribuerait à sa création une réduction égale à 0.5.
Il faudrait ensuite créer la factory correspondante pour que ce soit intégré au programme sans modifications du code source. Sachant que les tests ont été fait en utilisant la *Factory Method*, il suffirait, pour tester cette nouvelle classe, de créer la classe de test correspondante qui hériterait de **UserTest**.

### Les objets Vehicle
La base de ces objets est la classe mère abstraite **Vehicle** qui intègre les comportements principaux d'un véhicule et qui est héritée par les différents types de véhicules.
L'attribut redéfini par ses sous-classes est le prix qui varie selon le véhicule. Notre implémentation n'intègre que des vélos avec la classe **Bike** mais pourrait tout à fait en intégrer d'autres qui hériterait de **Vehicle**, nous en reparlerons plus tard.

![UML des Vehicle](UML/UML-Vehicle.png "UML des Vehicle")

#### Les Factory des Vehicle
Encore une fois en utilisant le pattern **Factory Method**, nous avons mis en place des factory permettant de créer des véhicules dans le ControlCenter de façon dynamique.
Ces classes de Factory qui créent des véhicules héritent toutes de la même classe **VehicleFactory** et redéfinissent toutes leur méthode *createVehicle()*.

![UML des VehicleFactory](UML/UML-VehicleFactory.png "UML des VehicleFactory")

#### Les Accessory
Comme le demande le sujet, un véhicule peut être équipé d'aucun, d'un seul ou bien de plusieurs accessoires. Pour implémenter cela, nous avons utilisé le pattern design **Decorator**. Chaque accéssoire sera donc un décorateur d'un objet **Vehicle** qui héritera de la classe **VehicleDecorator**.
Ainsi, les décorateurs pourront librement redéfinir les méthodes de **Vehicle** qu'ils veulent pour réécrire les différentes méthodes de la base qu'ils décorent.

![UML des Accessory](UML/UML-Accessory.png "UML des Accessory")


##### Les Factory des Accessory
À nouveau, nous avons utilisé la **Factory Method** pour décorer dynamiquement des véhicules avec des accéssoires dans notre programme principal.
C'est exactement le même fonctionnement que les fois précédentes, ici la classe que toutes les factory implémentent est la classe **AccessoryFactory** et elles redéfiniront chacunes leur méthode *decorate(). 

![UML des Factory des Accessory](UML/UML-AccessoryFactory.png "UML des Factory des Accessory")

#### Les State des Vehicle
Les véhicules ont quatre méthodes importantes : *rent()*, *deposit()*, *repair()* et *steal()*. Ces méthodes doivent agir différement selon l'état du véhicule car, par exemple, un véhicule cassé ne pourra pas être loué et ainsi de suite.
Pour éviter des conditionnels intempestifs, nous avons mis en place avec le design pattern **State** quatre états pour les véhicules selon s'ils sont disponibles (AvailableVehicle), loués (LocatedVehicle), cassés (BrokenVehicle) ou volés (StolenVehicle).
Ainsi, l'état d'un véhicule est un de ses attributs et c'est son état qui définit ses quatre méthodes importantes. L'état d'un véhicule peut donc être changé dynamiquement selon une situation donnée.

![Diagramme UML des State des Vehicle](UML/UML-VehicleState.png "Diagramme UML des State des Vehicle")

#### OCP friendly ?
Cette implémentation respecte le principe OCP car si on voulait par exemple ajouter un nouveau type de véhicule ou d'accéssoire, il nous suffirait de créer la classe source, la classe de sa factory et cette nouveauté serait alors directement implémenté dans le programme principal. Il n'y aurait alors aucune modification des classes sources déja éxistantes.

![UML final des Vehicle](UML/UML-VehicleAll.png "UML final des Vehicle")

### Les objets liés aux Stations
Nous avons implémenté les stations comme étant composées d'une liste de Spot, eux même composé ou non d'un véhicule.
Ces stations sont toutes gérées par un même centre de contrôle, dont on reparlera plus tard, et doivent l'informer de chaques évenements qu'elles subissent.
Le centre de contrôle pourra utiliser des **StationTracker** pour gérer les différents évenements subit par les Stations. 
Pour mettre cela au point, nous avons utilisé le design pattern **Observer**, dont les Stations seront les sujets d'observation. Pour cela, nous avons implémenté plusieurs objets permettant aux Stations de notifier leur(s) observateur(s) : les Event.

![UML des Station](UML/UML-Station.png "UML des Station")

#### Les Event
Les Event ont été mis au point afin d'êtres émis par une Station à son observateur à chaque action qu'elle subit. Par exemple, le **VehicleDepositedEvent** sera émis par une station à chaque fois qu'un véhicule sera retiré d'une station, le **StationEmptyEvent** à chaque fois qu'une station sera vide, ect. 

![UML des Events](UML/UML-Event.png "UML des Events")

#### Le Listener
L'interface **StationListener** a été mise au point pour représenter les observateurs des stations. Cette même interface donne les signatures des méthodes permettant de "réagir" aux différents évenements.
Cette interface sera notamment implémentée par le **ControlCenter**.

### Les objets liés au ControlCenter
Le ControlCenter doit, selon la consigne, être unique et n'avoir qu'une seule instance. Nous avons pû mettre cela en place grâce au design pattern **Singleton**.
Le ControlCenter fera aussi partie du pattern **Observer** énoncé plutôt, car il implémentera **StationListener** et réagira aux différents évenements subits par les Stations.

![UML du ControlCenter](UML/UML-ControlCenter.png "UML du ControlCenter")

#### La redistribution
L'une des façette les plus importantes du projet est la redistribution des véhicules si une station est vide/pleine depuis trop longtemps. Cette redistribution peut être effectuée de différentes manières, que l'on choisit.
Pour cela, nous avons utilisé le design pattern **Strategy**, qui nous permet de définir différents types de redistribution, toutes héritant de la classe abstraite **RedistributionStrategy**. Elles peuvent ainsi redéfinir librement leur méthode **redistribution()**.
La méthode *redistribution()* du ControlCenter reléguera donc son travail à la méthode du même nom de la strategie de redistribution qu'il a choisi.

![UML des Redistribution Strategy](UML/UML-Redistribution.png "UML des Redistribution Strategy")

#### Les Operator
Différents opérateurs peuvent agir sur les véhicules, sans que le ControlCenter ait à réguler leur comportement. Nous avons donc utilisé le design pattern **Visitor** pour que tous les opérateurs implémentent l'interface **Operator** qui a une méthode principale : *act()*.
Cette méthode leur permet de visiter le ControlCenter et d'agir en conséquence.

![UML des Operator](UML/UML-Operator.png "UML des Operator")

#### OCP friendly ?
Encore une fois, nous avons fait en sorte que notre code reste ouvert aux extensions et fermés aux modifications. 

Si on souhaitait rajouter une nouvelle stratégie de redistribution, il nous suffirait de créer la classe correspondante, de la faire hériter de **RedistributionStrategy** et de définir sa méthode *redistribution()*, tout le reste du code n'aurait pas à être modifié.

Même chose si on souhaitait un nouveau type d'opérateur, on crée sa classe qui implémente **Operator** et on définit sa méthode *act()*.


### Les Factory
Comme nous l'avons dit précédemment, nous avons utilisé à de nombreuses reprises le pattern design **Factory Method**. Pour permettre au programme principal d'utiliser toutes ces factory sans avoir à le modifier si l'on en ajoute une, nous avons mis en place un registre ainsi qu'un loader.
**FactoryRegistry** est la classe représentant le registre de toutes les Factory, il est utilisé par la classe mère **RedistributionStrategy** pour créer des véhicules au début de la simulation et par le programme principal **Simulation** pour créer des User. Mais les différentes Factory sont enregistrées dans le registre seulement lorsqu'elles sont chargées.
C'est le travail de la classe **FactoryLoader** qui charge les différentes classes de Factory et qui n'est utilisé qu'à la création du ControlCenter.

La dernière classe de ce paquetage est le **VehicleBuilder** qui utilise le design pattern **Builder** pour décorer de manière aléatoire des véhicules avec des accéssoires.

![UML des Factory](UML/UML-Factory.png "UML des Factory")
![UML du VehicleBuilder](UML/UML-VehicleBuilder.png "UML du VehicleBuilder")

#### OCP friendly ?
Nous avons déja évoqué le fait que les Factory rendaient notre code OCP friendly. Cela est renforcé par le fait que l'ajout d'une Factory ne necéssitera que l'ajout d'une ligne dans le **FactoryLoader** (qui fait partie du programme principal et dont la modification ne va pas à l'encontre du principe OCP).


### Les Exceptions 
Nous avons mis en place un grand nombre d'exceptions qui sont déclenchées dans diverses situations. Elles ont toutes été placées dans le paquetage *exception* et héritent de la classe **Exception**.

![UML des Exception](UML/UML-Exception.png "UML des Exceptions")

### UML Final
![UML Final du projet](UML/UML-All.png "UML final du projet")



### Simulation
La classe **Simulation** représente la face la plus importante du programme principal, elle initialise la simulation, exécute ses différentes itérations et la clotûre.
Nous avons décidé de mettre en place un minimum et un maximum d'itération ayant lieu durant une itération. Le nombre d'actions durant une itération est donc choisi aléatoirement entre ce minimum et ce maximum.
Nous avons également choisi de rendre cette simulation interactive, ce qui permettra à l'utilisateur de connaitre les statuts des stations et utilisateurs aprés chaque itération.

