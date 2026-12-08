-- Members
INSERT INTO member (
        id,
        name,
        email,
        gender,
        membership_tier,
        birth_date,
        created_at
    )
VALUES (
        nextval('member_seq'),
        'Aarav Sharma',
        'aarav.sharma@example.com',
        'Male',
        'VIP',
        '1992-03-14',
        CURRENT_TIMESTAMP
    ),
    (
        nextval('member_seq'),
        'Priya Patel',
        'priya.patel@example.com',
        'Female',
        'PREMIUM',
        '1996-08-22',
        CURRENT_TIMESTAMP
    ),
    (
        nextval('member_seq'),
        'Rohan Verma',
        'rohan.verma@example.com',
        'Male',
        'BASIC',
        '1999-11-05',
        CURRENT_TIMESTAMP
    ),
    (
        nextval('member_seq'),
        'Ananya Iyer',
        'ananya.iyer@example.com',
        'Female',
        'VIP',
        '1990-01-30',
        CURRENT_TIMESTAMP
    ),
    (
        nextval('member_seq'),
        'Vikram Nair',
        'vikram.nair@example.com',
        'Male',
        'PREMIUM',
        '1988-07-19',
        CURRENT_TIMESTAMP
    ),
    (
        nextval('member_seq'),
        'Meera Reddy',
        'meera.reddy@example.com',
        'Female',
        'BASIC',
        '2001-04-12',
        CURRENT_TIMESTAMP
    ),
    (
        nextval('member_seq'),
        'Kabir Malhotra',
        'kabir.malhotra@example.com',
        'Male',
        'PREMIUM',
        '1994-09-27',
        CURRENT_TIMESTAMP
    ),
    (
        nextval('member_seq'),
        'Sneha Joshi',
        'sneha.joshi@example.com',
        'Female',
        'BASIC',
        '1997-12-03',
        CURRENT_TIMESTAMP
    ),
    (
        nextval('member_seq'),
        'Arjun Kapoor',
        'arjun.kapoor@example.com',
        'Male',
        'VIP',
        '1985-05-18',
        CURRENT_TIMESTAMP
    ),
    (
        nextval('member_seq'),
        'Divya Menon',
        'divya.menon@example.com',
        'Non-Binary',
        'PREMIUM',
        '1993-10-09',
        CURRENT_TIMESTAMP
    );

-- Trainers
INSERT INTO trainer (name, email, specialization)
VALUES (
        'Rajesh Kumar',
        'rajesh.kumar@fitnessstudio.in',
        'Strength & Conditioning'
    ),
    (
        'Neha Desai',
        'neha.desai@fitnessstudio.in',
        'Yoga & Mobility'
    ),
    (
        'Siddharth Rao',
        'siddharth.rao@fitnessstudio.in',
        'CrossFit & HIIT'
    ),
    (
        'Kavita Nair',
        'kavita.nair@fitnessstudio.in',
        'Pilates & Core'
    ),
    (
        'Aditya Menon',
        'aditya.menon@fitnessstudio.in',
        'Olympic Weightlifting'
    ),
    (
        'Pooja Sharma',
        'pooja.sharma@fitnessstudio.in',
        'Zumba & Cardio Dance'
    ),
    (
        'Manish Verma',
        'manish.verma@fitnessstudio.in',
        'Functional Training'
    ),
    (
        'Shreya Iyer',
        'shreya.iyer@fitnessstudio.in',
        'Rehabilitation & Calisthenics'
    ),
    (
        'Karan Malhotra',
        'karan.malhotra@fitnessstudio.in',
        'Boxing & Kickboxing'
    ),
    (
        'Anjali Gupta',
        'anjali.gupta@fitnessstudio.in',
        'Endurance & Kettlebell'
    );