Exercice 6 : Champs static
Objectif

Comprendre la différence entre variable statique et variable non statique.

Description

Création d’une classe Personne avec :

nbInstances (static) : compte le nombre total d’objets créés
nbLocal (non static) : propre à chaque objet
Fonctionnement

À chaque création d’un objet :

nbInstances augmente globalement
nbLocal vaut 1 pour chaque objet
Concepts utilisés
Mot-clé static
Constructeur
Variables de classe vs variables d’instance
Exemple d’exécution
(1,4)
Explication
nbLocal = 1 car chaque objet possède sa propre valeur
nbInstances = 4 car la variable est partagée entre tous les objets
