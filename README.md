# TP 5 : Requêtes pour "salles disponibles par créneau", recherche multi-critères, pagination d'un listing
<img width="1872" height="951" alt="Capture d&#39;écran 2026-02-24 194755" src="https://github.com/user-attachments/assets/5c6f2cf7-edca-4cd9-a9ec-95a9ca27705b" />
<img width="1870" height="941" alt="Capture d&#39;écran 2026-02-24 194807" src="https://github.com/user-attachments/assets/c2544de1-6f5c-4bf0-8115-2de75ae82a63" />
<img width="1870" height="937" alt="Capture d&#39;écran 2026-02-24 194840" src="https://github.com/user-attachments/assets/7870745a-b00f-4ce9-afb3-e6c829b7b107" />
<img width="1873" height="930" alt="Capture d&#39;écran 2026-02-24 194856" src="https://github.com/user-attachments/assets/64b1f1f9-9237-4154-9bb2-9ae37abe96d6" />
<img width="1839" height="916" alt="Capture d&#39;écran 2026-02-24 194921" src="https://github.com/user-attachments/assets/74048743-8d26-4ecf-a3cb-b952796a9ee6" />

## L'application :

crée automatiquement la base de données

crée les tables

insère une salle

affiche la liste des salles
<img width="930" height="758" alt="Capture d&#39;écran 2026-02-24 200319" src="https://github.com/user-attachments/assets/16a0e5a0-81b9-4558-8fdf-be40e8ebac34" />

# Analyse des relations:

Un Utilisateur effectuer plusieurs Reservations: Relation OneToMany

Une Salle recevoir plusieurs Reservations: Relation OneToMany

Une Salle contenir plusieurs Equipements et un Equipement équiper plusieurs Salles: Relation ManyToMany
