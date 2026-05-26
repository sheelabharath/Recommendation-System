# Recommendation-System

COMPANY: CODTECH IT SOLUTIONS

NAME: SHEELA BHARATH TEJA REDDY

INTERN ID: CTIS8514

DOMAIN: JAVA

DURATION: 4 WEEKS

MENTOR: NEELA SANTOSH

DESCRIPTION:During my internship at CODTECH IT Solutions, I developed an AI-Based Recommendation System in Java as part of Task 4. The program implements a User-Based Collaborative Filtering algorithm entirely in pure Java without any external libraries, making it lightweight and easy to understand. The system works by first building a user-product rating matrix using sample data where multiple users such as Alice, Bob, Charlie, Diana, and Eve have rated various products like Java Book, Python Book, ML Course, Data Science, Cloud, and Web Dev on a scale of 1 to 5. For the target user Bharath, the system calculates the Cosine Similarity score between Bharath and every other user in the matrix by computing the dot product of their rating vectors divided by the product of their magnitudes. This similarity score determines how closely each user's preferences match Bharath's taste. The top 3 most similar neighbours are then selected — Alice with a score of 0.8971, Bob with 0.7282, and Eve with 0.5618. The system then identifies products that Bharath has not yet rated but those similar neighbours have rated highly, calculates the average rating for each unseen product across the neighbours, and ranks them in descending order. The final output recommends Data Science with an average rating of 5.00, ML Course with 3.67, and Cloud with 3.00 as the top 3 personalized suggestions for Bharath. Key concepts used include nested HashMap for the rating matrix, Cosine Similarity for user comparison, sorting using Comparator, and Collections for data handling. This task gave me hands-on experience with recommendation engine logic, mathematical similarity algorithms, and data-driven decision making in Java, which are foundational skills in the field of artificial intelligence and machine learning. The entire program was developed and tested in VS Code using JDK 22.

#output:

<img width="1472" height="1566" alt="Image" src="https://github.com/user-attachments/assets/c3a724e1-d14d-40d4-9644-cc9ca7a97d5b" />
