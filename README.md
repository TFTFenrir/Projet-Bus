# COO Projet

Binôme : Ismael KOUBAA
         Guillaume Goetghebeur


# How To
## Compilation
Pour l'instant, on ne compilera que les packages *vehicle* et *accessory* avec les commandes :
```bash
make vehicle
make accessory
```

## Test
Pour compiler et executer les tests, on utilise :
```bash
make test
```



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

