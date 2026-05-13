package com.akshara.data.database

import com.akshara.data.model.Chapter
import com.akshara.data.model.Question
import com.akshara.data.model.Subject

object DummyDataGenerator {

    fun getSubjects(): List<Subject> {
        return listOf(
            Subject(1, "Mathematics", "ic_math", "#FEEBC8", "Numbers, Algebra, Geometry"),
            Subject(2, "Science", "ic_science", "#C6F6D5", "Physics, Chemistry, Biology"),
            Subject(3, "Social Studies", "ic_social", "#BEE3F8", "History, Geography, Civics")
        )
    }

    fun getChapters(): List<Chapter> {
        return listOf(
            // Math
            Chapter(101, 1, "Algebra Basics", "Algebra uses letters (like x, y) to represent unknown numbers. This helps in writing general formulas and solving complex problems easily.\n\n📚 Core Concepts:\n• Variables: Symbols holding unknown values (e.g., x, y).\n• Constants: Fixed numbers (e.g., 5, -10).\n• Expressions vs Equations: An expression is a mathematical phrase (2x + 3), while an equation asserts equality (2x + 3 = 7).\n\n📐 Important Rules:\n• Commutative: a + b = b + a\n• Associative: (a + b) + c = a + (b + c)\n• Distributive: a(b + c) = ab + ac\n\n📝 Example:\nIf 3x + 5 = 20, subtract 5 from both sides to get 3x = 15. Divide by 3 to find x = 5.", false, 10),
            Chapter(102, 1, "Geometry & Formulas", "Geometry focuses on shapes, sizes, relative positions, and properties of space.\n\n🔺 Triangle Formulas:\n• Area = ½ × base × height\n• Pythagorean Theorem (Right Triangle): a² + b² = c² (where c is the hypotenuse)\n\n🟩 Rectangle & Square:\n• Area of Rectangle = length × width\n• Perimeter of Rectangle = 2(length + width)\n• Area of Square = side²\n\n🔵 Circles:\n• Area = πr² (where π ≈ 3.14159, r = radius)\n• Circumference = 2πr\n\n💡 Tip: The sum of angles in any triangle is always 180°.", false, 15),
            Chapter(103, 1, "Fractions & Decimals", "Fractions represent parts of a whole, written as a numerator (top) over a denominator (bottom).\n\n🍰 Types of Fractions:\n• Proper: Numerator < Denominator (e.g., 3/4)\n• Improper: Numerator ≥ Denominator (e.g., 5/4)\n• Mixed: Whole number + fraction (e.g., 1 ¼)\n\n🔄 Operations:\n• Addition/Subtraction: You MUST find a common denominator first!\n   Example: 1/2 + 1/4 = 2/4 + 1/4 = 3/4\n• Multiplication: Multiply tops together and bottoms together. (a/b) × (c/d) = (ac)/(bd)\n• Division: Flip the second fraction and multiply. (a/b) ÷ (c/d) = (a/b) × (d/c)", false, 10),
            Chapter(104, 1, "Trigonometry Basics", "Trigonometry explores the relationships between the sides and angles of right-angled triangles.\n\n📐 SOH-CAH-TOA Mnemonic:\n• SOH: Sin(θ) = Opposite / Hypotenuse\n• CAH: Cos(θ) = Adjacent / Hypotenuse\n• TOA: Tan(θ) = Opposite / Adjacent\n\n🔑 Key Values to Remember:\n• Sin(30°) = 0.5\n• Cos(60°) = 0.5\n• Tan(45°) = 1\n\nApplications: Used in architecture, engineering, and physics to calculate heights and distances without measuring them directly.", false, 20),
            // Science
            Chapter(201, 2, "Physics: Motion", "Motion is the change in position of an object over time. It is described in terms of displacement, distance, velocity, acceleration, speed, and time.\n\nKey Concepts:\n- Speed: Distance traveled per unit time.\n- Velocity: Speed in a given direction.\n- Acceleration: Rate of change of velocity.\n- Newton's First Law (Inertia): An object remains at rest or in uniform motion unless acted upon by a force.\n- Work: Force multiplied by displacement.", false, 20),
            Chapter(202, 2, "Chemistry: Elements", "An element is a pure substance consisting only of atoms that all have the same numbers of protons in their atomic nuclei.\n\nKey Concepts:\n- Atomic Number: Number of protons in the nucleus.\n- Symbols: Chemical symbols like O (Oxygen), H (Hydrogen), Au (Gold).\n- Compounds: Substances formed by two or more elements (e.g., H2O, NaCl).\n- Mixtures & Alloys: A mixture of metals is called an alloy.\n- pH Scale: Measures acidity. 7 is neutral (water).", false, 15),
            Chapter(203, 2, "Biology: Cell Structure", "The cell is the basic structural and functional unit of life. All living organisms are made up of cells.\n\nKey Concepts:\n- Nucleus: The brain of the cell containing DNA.\n- Mitochondria: Powerhouse of the cell, generates energy.\n- Cell Membrane: Protects the cell and regulates what goes in and out.\n- Chloroplast: Found in plant cells, site of photosynthesis.", false, 25),
            // Social Studies
            Chapter(301, 3, "History of India", "The history of India spans thousands of years, from ancient civilizations like the Indus Valley to the struggle for independence from British rule.\n\nKey Concepts:\n- Maurya Empire: Ruled by Ashoka the Great.\n- Mughal Empire: Built the Taj Mahal.\n- British Rule: Started formally after the 1857 rebellion (First War of Independence).\n- Independence: Achieved on August 15, 1947.\n- Mahatma Gandhi: Known as the Father of the Nation, led movements like the Dandi March.", false, 12),
            Chapter(302, 3, "Geography", "Geography is the study of places and the relationships between people and their environments.\n\nKey Concepts:\n- Continents: Large landmasses. Asia is the largest.\n- Oceans: Pacific is the largest ocean.\n- Mountains & Rivers: Mount Everest is the highest peak. The Nile is historically the longest river.\n- Deserts: The Sahara is the largest hot desert.\n- Planets: Mars is known as the Red Planet.", false, 14),
            Chapter(303, 3, "Civics: Constitution", "A constitution is a supreme law of a country, outlining the framework and principal functions of organs of the government.\n\nKey Concepts:\n- Preamble: Introduction to the Constitution.\n- Fundamental Rights: Basic human rights guaranteed to all citizens.\n- Democracy: Government of the people, by the people, for the people.", false, 15)
        )
    }

    fun getQuestions(): List<Question> {
        val questions = mutableListOf<Question>()

        // ==========================================
        // MATH: Algebra Basics (Chapter 101)
        // ==========================================
        questions.add(Question(1001, 101, "What is 2x = 10?", "x=5", "x=2", "x=10", "x=0", 'A', "Divide both sides by 2: 10 / 2 = 5."))
        questions.add(Question(1002, 101, "Solve for y: y + 3 = 7", "y=3", "y=4", "y=10", "y=7", 'B', "Subtract 3 from both sides: 7 - 3 = 4."))
        questions.add(Question(1003, 101, "If 3z - 4 = 11, what is z?", "z=5", "z=4", "z=3", "z=15", 'A', "Add 4 to get 3z = 15, then divide by 3 to get z = 5."))
        questions.add(Question(1004, 101, "Expand: 2(a + 3)", "2a + 3", "2a + 6", "a + 6", "2a + 5", 'B', "Multiply 2 with both a and 3: 2a + 6."))
        questions.add(Question(1005, 101, "Solve: x/2 = 8", "x=4", "x=10", "x=16", "x=6", 'C', "Multiply both sides by 2: 8 * 2 = 16."))
        questions.add(Question(1006, 101, "What is the value of 5^2?", "10", "25", "20", "15", 'B', "5 squared means 5 * 5 = 25."))
        questions.add(Question(1007, 101, "Simplify: 4x + 2x - x", "5x", "6x", "4x", "7x", 'A', "4x + 2x is 6x. Then 6x - 1x = 5x."))
        questions.add(Question(1008, 101, "If a=2 and b=3, find a+b^2", "11", "5", "8", "25", 'A', "Calculate b^2 first (9), then add a (2). Total is 11."))
        questions.add(Question(1009, 101, "Solve for x: 5x = 0", "x=5", "x=0", "x=1", "Undefined", 'B', "Any number times 0 is 0. So x must be 0."))
        questions.add(Question(1010, 101, "Find the perimeter of a square with side 's'", "s^2", "4s", "2s", "s/4", 'B', "Perimeter is the total boundary. 4 sides of length s = 4s."))

        // ==========================================
        // MATH: Geometry (Chapter 102)
        // ==========================================
        questions.add(Question(1011, 102, "Sum of angles in a triangle is?", "180°", "360°", "90°", "270°", 'A', "The sum of interior angles of any triangle is always 180 degrees."))
        questions.add(Question(1012, 102, "What is a shape with 5 sides called?", "Hexagon", "Pentagon", "Octagon", "Square", 'B', "A polygon with 5 sides is called a Pentagon."))
        questions.add(Question(1013, 102, "Area of a rectangle?", "L + W", "2(L+W)", "L * W", "L / W", 'C', "Area is calculated by multiplying Length and Width."))
        questions.add(Question(1014, 102, "What is the longest side of a right triangle?", "Base", "Perpendicular", "Hypotenuse", "Altitude", 'C', "The side opposite the 90° angle is the Hypotenuse."))
        questions.add(Question(1015, 102, "A circle has a radius of 5. What is its diameter?", "5", "10", "15", "20", 'B', "Diameter is twice the radius. 5 * 2 = 10."))
        questions.add(Question(1016, 102, "Area of a circle formula?", "π * r", "2 * π * r", "π * r^2", "π * d", 'C', "The area of a circle is Pi times the radius squared."))
        questions.add(Question(1017, 102, "How many degrees in a full circle?", "90°", "180°", "360°", "400°", 'C', "A complete rotation around a point is 360 degrees."))
        questions.add(Question(1018, 102, "If two lines never meet, they are?", "Perpendicular", "Parallel", "Intersecting", "Tangent", 'B', "Lines that remain the same distance apart and never touch are parallel."))
        questions.add(Question(1019, 102, "An angle less than 90° is called?", "Obtuse", "Right", "Straight", "Acute", 'D', "An acute angle is strictly between 0 and 90 degrees."))
        questions.add(Question(1020, 102, "A triangle with all equal sides is called?", "Isosceles", "Scalene", "Equilateral", "Right", 'C', "Equilateral means all three sides and angles are equal."))

        // ==========================================
        // SCIENCE: Physics Motion (Chapter 201)
        // ==========================================
        questions.add(Question(2001, 201, "What is the unit of force?", "Joule", "Newton", "Watt", "Pascal", 'B', "Force is measured in Newtons (N)."))
        questions.add(Question(2002, 201, "Formula for speed?", "Distance/Time", "Time/Distance", "Mass*Acceleration", "Work/Time", 'A', "Speed is the distance traveled per unit of time."))
        questions.add(Question(2003, 201, "Newton's First Law is also called?", "Law of Motion", "Law of Force", "Law of Inertia", "Law of Gravity", 'C', "An object at rest stays at rest due to Inertia."))
        questions.add(Question(2004, 201, "What is the acceleration due to gravity on Earth?", "9.8 m/s²", "10.5 m/s²", "8.5 m/s²", "11.2 m/s²", 'A', "Earth's standard gravity is approximately 9.8 m/s²."))
        questions.add(Question(2005, 201, "Which of these is a scalar quantity?", "Velocity", "Force", "Acceleration", "Speed", 'D', "Speed only has magnitude, while velocity has direction too."))
        questions.add(Question(2006, 201, "Work done is zero if?", "Displacement is zero", "Force is high", "Mass is high", "Time is zero", 'A', "Work = Force x Displacement. If displacement is 0, work is 0."))
        questions.add(Question(2007, 201, "Kinetic energy formula?", "mgh", "1/2 mv²", "F*d", "ma", 'B', "Kinetic energy depends on mass and velocity squared."))
        questions.add(Question(2008, 201, "Friction always acts in which direction?", "Same as motion", "Opposite to motion", "Perpendicular", "Upwards", 'B', "Friction opposes relative motion between surfaces."))
        questions.add(Question(2009, 201, "Unit of Power?", "Joule", "Newton", "Watt", "Volt", 'C', "Power is the rate of doing work, measured in Watts."))
        questions.add(Question(2010, 201, "Rate of change of velocity is?", "Speed", "Distance", "Momentum", "Acceleration", 'D', "Acceleration measures how fast velocity is changing."))

        // ==========================================
        // SCIENCE: Chemistry Elements (Chapter 202)
        // ==========================================
        questions.add(Question(2011, 202, "Chemical symbol for Gold?", "Ag", "Au", "Go", "Gd", 'B', "Au comes from the Latin word 'Aurum'."))
        questions.add(Question(2012, 202, "Atomic number of Oxygen?", "6", "7", "8", "9", 'C', "Oxygen has 8 protons, hence its atomic number is 8."))
        questions.add(Question(2013, 202, "What is the lightest element?", "Helium", "Hydrogen", "Lithium", "Carbon", 'B', "Hydrogen is the first element on the periodic table."))
        questions.add(Question(2014, 202, "H2O is the chemical formula for?", "Salt", "Air", "Water", "Acid", 'C', "Two Hydrogen atoms and one Oxygen atom make Water."))
        questions.add(Question(2015, 202, "Which gas do plants absorb?", "Oxygen", "Nitrogen", "Carbon Dioxide", "Helium", 'C', "Plants absorb CO2 for photosynthesis."))
        questions.add(Question(2016, 202, "NaCl is commonly known as?", "Sugar", "Salt", "Baking Soda", "Bleach", 'B', "Sodium Chloride is common table salt."))
        questions.add(Question(2017, 202, "Protons have what charge?", "Positive", "Negative", "Neutral", "Variable", 'A', "Protons are positive, electrons are negative, neutrons are neutral."))
        questions.add(Question(2018, 202, "Most abundant gas in Earth's atmosphere?", "Oxygen", "Carbon Dioxide", "Nitrogen", "Argon", 'C', "Nitrogen makes up about 78% of the atmosphere."))
        questions.add(Question(2019, 202, "What is a mixture of metals called?", "Compound", "Isotope", "Alloy", "Molecule", 'C', "An alloy is a homogeneous mixture of two or more metals."))
        questions.add(Question(2020, 202, "pH of pure water is?", "0", "7", "14", "10", 'B', "Pure water is neutral, with a pH of 7."))

        // ==========================================
        // SOCIAL STUDIES: History (Chapter 301)
        // ==========================================
        questions.add(Question(3001, 301, "Who is the Father of the Nation in India?", "Nehru", "Gandhi", "Bose", "Patel", 'B', "Mahatma Gandhi is recognized as the Father of the Nation."))
        questions.add(Question(3002, 301, "India got independence in which year?", "1945", "1946", "1947", "1950", 'C', "India gained independence on August 15, 1947."))
        questions.add(Question(3003, 301, "Who was the first Prime Minister of India?", "Rajendra Prasad", "J.L. Nehru", "Indira Gandhi", "Sardar Patel", 'B', "Jawaharlal Nehru served as the first Prime Minister."))
        questions.add(Question(3004, 301, "The Dandi March was related to?", "Salt Tax", "Land Tax", "Indigo Farming", "Arms Act", 'A', "Gandhi marched to produce salt, protesting the British Salt Law."))
        questions.add(Question(3005, 301, "Which empire built the Taj Mahal?", "Maurya", "Gupta", "Mughal", "Maratha", 'C', "Mughal Emperor Shah Jahan built the Taj Mahal."))
        questions.add(Question(3006, 301, "Quit India Movement started in?", "1930", "1942", "1945", "1920", 'B', "It was launched in August 1942 calling for an end to British rule."))
        questions.add(Question(3007, 301, "Who wrote the Indian National Anthem?", "Tagore", "Chatterjee", "Naidu", "Bose", 'A', "Rabindranath Tagore composed 'Jana Gana Mana'."))
        questions.add(Question(3008, 301, "The capital of India was shifted from Calcutta to Delhi in?", "1905", "1911", "1920", "1947", 'B', "The shift occurred during the Delhi Durbar in 1911."))
        questions.add(Question(3009, 301, "Ashoka belonged to which dynasty?", "Gupta", "Maurya", "Chola", "Pallava", 'B', "Ashoka the Great was an Indian emperor of the Maurya Dynasty."))
        questions.add(Question(3010, 301, "First war of Indian Independence was in?", "1857", "1947", "1757", "1901", 'A', "The 1857 rebellion is often called the First War of Independence."))

        // ==========================================
        // SOCIAL STUDIES: Geography (Chapter 302)
        // ==========================================
        questions.add(Question(3011, 302, "Which is the largest continent?", "Africa", "Asia", "Europe", "North America", 'B', "Asia is the largest and most populous continent."))
        questions.add(Question(3012, 302, "Longest river in the world?", "Amazon", "Nile", "Yangtze", "Mississippi", 'B', "The Nile River in Africa is traditionally considered the longest."))
        questions.add(Question(3013, 302, "Highest mountain peak?", "K2", "Kangchenjunga", "Everest", "Kilimanjaro", 'C', "Mount Everest is the highest peak above sea level."))
        questions.add(Question(3014, 302, "Which ocean is the largest?", "Atlantic", "Indian", "Arctic", "Pacific", 'D', "The Pacific Ocean covers the largest surface area."))
        questions.add(Question(3015, 302, "Capital of Australia?", "Sydney", "Melbourne", "Canberra", "Perth", 'C', "Canberra is the capital city of Australia."))
        questions.add(Question(3016, 302, "Which planet is known as the Red Planet?", "Venus", "Mars", "Jupiter", "Saturn", 'B', "Mars appears red due to iron oxide on its surface."))
        questions.add(Question(3017, 302, "What is the capital of Japan?", "Seoul", "Beijing", "Tokyo", "Kyoto", 'C', "Tokyo is the capital and largest city of Japan."))
        questions.add(Question(3018, 302, "Sahara desert is located in?", "Asia", "South America", "Africa", "Australia", 'C', "The Sahara is the largest hot desert, located in North Africa."))
        questions.add(Question(3019, 302, "Which country has the most population?", "India", "USA", "Indonesia", "Russia", 'A', "India recently surpassed China as the most populous country."))
        questions.add(Question(3020, 302, "What is the currency of UK?", "Euro", "Dollar", "Pound", "Yen", 'C', "The Pound Sterling is the official currency of the United Kingdom."))

        return questions
    }
}
