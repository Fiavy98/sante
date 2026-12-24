-- ==========================================
-- 1. ROLES
-- ==========================================

INSERT INTO role (libelle)
VALUES
('ADMIN'),
('MEDECIN'),
('PATIENT');


-- ==========================================
-- 2. UTILISATEURS
-- Mot de passe pour tous : 123456
-- Hash BCrypt généré pour 123456
-- ==========================================

INSERT INTO utilisateur (email, mot_de_passe, id_role)
VALUES
(
    'patient1@gmail.com',
    '$2a$10$MrpbDK2AQEKZZS3ljhjCDe0omjfBaGQ5kWhnhokDQw0nXXCWm2ipS',
    (SELECT id FROM role WHERE libelle = 'PATIENT')
),
(
    'patient2@gmail.com',
    '$2a$10$MrpbDK2AQEKZZS3ljhjCDe0omjfBaGQ5kWhnhokDQw0nXXCWm2ipS',
    (SELECT id FROM role WHERE libelle = 'PATIENT')
),
(
    'medecin1@gmail.com',
    '$2a$10$MrpbDK2AQEKZZS3ljhjCDe0omjfBaGQ5kWhnhokDQw0nXXCWm2ipS',
    (SELECT id FROM role WHERE libelle = 'MEDECIN')
),
(
    'medecin2@gmail.com',
    '$2a$10$MrpbDK2AQEKZZS3ljhjCDe0omjfBaGQ5kWhnhokDQw0nXXCWm2ipS',
    (SELECT id FROM role WHERE libelle = 'MEDECIN')
);


-- ==========================================
-- 3. PATIENTS
-- ==========================================

INSERT INTO patients (
    utilisateur_id,
    nom,
    prenom,
    date_naissance,
    sexe,
    telephone,
    adresse
)
VALUES
(
    (SELECT id FROM utilisateur WHERE email = 'patient1@gmail.com'),
    'RAKOTO',
    'Jean',
    '2002-05-15',
    'M',
    '0341234567',
    'Antananarivo, Madagascar'
),
(
    (SELECT id FROM utilisateur WHERE email = 'patient2@gmail.com'),
    'RABE',
    'Marie',
    '2003-08-20',
    'F',
    '0327654321',
    'Fianarantsoa, Madagascar'
);


-- ==========================================
-- 4. MEDECINS
-- ==========================================

INSERT INTO medecins (
    utilisateur_id,
    nom,
    prenom,
    specialite
)
VALUES
(
    (SELECT id FROM utilisateur WHERE email = 'medecin1@gmail.com'),
    'ANDRIAMBOLOLONA',
    'Hery',
    'Cardiologie'
),
(
    (SELECT id FROM utilisateur WHERE email = 'medecin2@gmail.com'),
    'RASOLO',
    'Nadia',
    'Pédiatrie'
);


-- ==========================================
-- 5. DOSSIERS MEDICAUX
-- ==========================================

INSERT INTO dossiers_medicaux (
    patient_id,
    medecin_utilisateur_id,
    groupe_sanguin,
    allergies,
    antecedents_medicaux
)
VALUES
(
    (SELECT id FROM patients
     WHERE utilisateur_id = (
         SELECT id FROM utilisateur WHERE email = 'patient1@gmail.com'
     )),
    (SELECT id FROM utilisateur WHERE email = 'medecin1@gmail.com'),
    'O+',
    'Aucune allergie connue',
    'Aucun antécédent médical connu'
),
(
    (SELECT id FROM patients
     WHERE utilisateur_id = (
         SELECT id FROM utilisateur WHERE email = 'patient2@gmail.com'
     )),
    (SELECT id FROM utilisateur WHERE email = 'medecin2@gmail.com'),
    'A+',
    'Allergie à la pénicilline',
    'Asthme'
);
