package com.example.movies_app.data

// ---------------------------------------------------------------
// Models
// ---------------------------------------------------------------

data class Category(
    val id: Int,
    val name: String,
    val color: String          // card color on Categories screen -> Color.parseColor(category.color)
)

data class Movie(
    val id: Int,
    val title: String,
    val year: Int,
    val rating: Double,
    val description: String,
    val image: String,
    val durationMinutes: Int,
    val categoryIds: List<Int>,
    val director: String,
    val cast: List<String>,
    val isFeatured: Boolean = false,
    val isNewRelease: Boolean = false
) {

    // "2h 32m"
    val durationText: String
        get() = "${durationMinutes / 60}h ${durationMinutes % 60}m"
}

// ---------------------------------------------------------------
// Data
// ---------------------------------------------------------------

object MovieData {

    const val ACTION = 1
    const val DRAMA = 2
    const val SCI_FI = 3
    const val ANIMATION = 4
    const val COMEDY = 5
    const val THRILLER = 6

    val categories = listOf(
        Category(ACTION, "Action", "#7A2F3B"),
        Category(DRAMA, "Drama", "#3B2F7A"),
        Category(SCI_FI, "Sci-Fi", "#2F5E7A"),
        Category(ANIMATION, "Animation", "#2F7A55"),
        Category(COMEDY, "Comedy", "#7A5A2F"),
        Category(THRILLER, "Thriller", "#2A2A35")
    )

    val movies = listOf(

        Movie(
            id = 1,
            title = "The Dark Knight",
            year = 2008,
            rating = 9.0,
            description = "Batman faces the Joker, a criminal mastermind who wants to create chaos in Gotham City.",
            image = "https://image.tmdb.org/t/p/w500/qJ2tW6WMUDux911r6m7haRef0WH.jpg",
            durationMinutes = 152,
            categoryIds = listOf(ACTION, DRAMA),
            director = "Christopher Nolan",
            cast = listOf("Christian Bale", "Heath Ledger", "Aaron Eckhart")
        ),

        Movie(
            id = 2,
            title = "Inception",
            year = 2010,
            rating = 8.8,
            description = "A skilled thief enters people's dreams to steal secrets and is given an impossible mission.",
            image = "https://image.tmdb.org/t/p/w500/oYuLEt3zVCKq57qu2F8dT7NIa6f.jpg",
            durationMinutes = 148,
            categoryIds = listOf(SCI_FI, ACTION),
            director = "Christopher Nolan",
            cast = listOf("Leonardo DiCaprio", "Joseph Gordon-Levitt", "Elliot Page")
        ),

        Movie(
            id = 3,
            title = "Interstellar",
            year = 2014,
            rating = 8.7,
            description = "A team of astronauts travels through a wormhole to search for a new home for humanity.",
            image = "https://image.tmdb.org/t/p/w500/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg",
            durationMinutes = 169,
            categoryIds = listOf(SCI_FI, DRAMA),
            director = "Christopher Nolan",
            cast = listOf("Matthew McConaughey", "Anne Hathaway", "Jessica Chastain"),
            isFeatured = true
        ),

        Movie(
            id = 4,
            title = "Avengers: Endgame",
            year = 2019,
            rating = 8.4,
            description = "The Avengers unite for one final mission to restore the universe after a devastating loss.",
            image = "https://image.tmdb.org/t/p/w500/or06FN3Dka5tukK1e9sl16pB3iy.jpg",
            durationMinutes = 181,
            categoryIds = listOf(ACTION, SCI_FI),
            director = "Anthony Russo, Joe Russo",
            cast = listOf("Robert Downey Jr.", "Chris Evans", "Scarlett Johansson")
        ),

        Movie(
            id = 5,
            title = "Spider-Man: No Way Home",
            year = 2021,
            rating = 8.2,
            description = "Peter Parker asks Doctor Strange for help, but the spell creates unexpected consequences.",
            image = "https://image.tmdb.org/t/p/w500/1g0dhYtq4irTY1GPXvft6k4YLjm.jpg",
            durationMinutes = 148,
            categoryIds = listOf(ACTION, SCI_FI),
            director = "Jon Watts",
            cast = listOf("Tom Holland", "Zendaya", "Benedict Cumberbatch"),
            isNewRelease = true
        ),

        Movie(
            id = 6,
            title = "The Batman",
            year = 2022,
            rating = 7.8,
            description = "Batman investigates a series of crimes that reveal corruption throughout Gotham City.",
            image = "https://image.tmdb.org/t/p/w500/74xTEgt7R36Fpooo50r9T25onhq.jpg",
            durationMinutes = 176,
            categoryIds = listOf(ACTION, THRILLER),
            director = "Matt Reeves",
            cast = listOf("Robert Pattinson", "Zoë Kravitz", "Paul Dano"),
            isNewRelease = true
        ),

        Movie(
            id = 7,
            title = "Avatar: The Way of Water",
            year = 2022,
            rating = 7.5,
            description = "Jake Sully and his family explore the oceans of Pandora and face a new threat.",
            image = "https://image.tmdb.org/t/p/w500/t6HIqrRAclMCA60NsSmeqe9RmNV.jpg",
            durationMinutes = 192,
            categoryIds = listOf(SCI_FI, ACTION),
            director = "James Cameron",
            cast = listOf("Sam Worthington", "Zoe Saldaña", "Sigourney Weaver"),
            isNewRelease = true
        ),

        Movie(
            id = 8,
            title = "Dune",
            year = 2021,
            rating = 8.0,
            description = "Paul Atreides travels to a dangerous desert planet that holds the most valuable resource in the universe.",
            image = "https://image.tmdb.org/t/p/w500/d5NXSklXo0qyIYkgV94XAgMIckC.jpg",
            durationMinutes = 155,
            categoryIds = listOf(SCI_FI, DRAMA),
            director = "Denis Villeneuve",
            cast = listOf("Timothée Chalamet", "Rebecca Ferguson", "Oscar Isaac"),
            isFeatured = true,
            isNewRelease = true
        ),

        Movie(
            id = 9,
            title = "Joker",
            year = 2019,
            rating = 8.3,
            description = "A struggling comedian gradually transforms into the infamous criminal known as the Joker.",
            image = "https://image.tmdb.org/t/p/w500/udDclJoHjfjb8Ekgsd4FDteOkCU.jpg",
            durationMinutes = 122,
            categoryIds = listOf(DRAMA, THRILLER),
            director = "Todd Phillips",
            cast = listOf("Joaquin Phoenix", "Robert De Niro", "Zazie Beetz")
        ),

        Movie(
            id = 10,
            title = "Coco",
            year = 2017,
            rating = 8.4,
            description = "A young boy enters the Land of the Dead and discovers his family's musical history.",
            image = "https://image.tmdb.org/t/p/w500/gGEsBPAijhVUFoiNpgZXqRVWJt2.jpg",
            durationMinutes = 105,
            categoryIds = listOf(ANIMATION, COMEDY),
            director = "Lee Unkrich",
            cast = listOf("Anthony Gonzalez", "Gael García Bernal", "Benjamin Bratt")
        )
    )

    // ---------------------------------------------------------------
    // Helpers for the screens
    // ---------------------------------------------------------------

    // Home: big card at the top
    fun featured(): List<Movie> = movies.filter { it.isFeatured }

    // Home: "Popular" row (highest rating first)
    fun popular(): List<Movie> = movies.sortedByDescending { it.rating }

    // Home: "New releases" row
    fun newReleases(): List<Movie> = movies.filter { it.isNewRelease }

    // Home: search bar
    fun search(query: String): List<Movie> =
        movies.filter { it.title.contains(query, ignoreCase = true) }

    // Movie details (if you pass only the id instead of the whole Movie)
    fun getMovieById(id: Int): Movie? = movies.find { it.id == id }

    // Categories screen: movies of one category
    fun moviesInCategory(categoryId: Int): List<Movie> =
        movies.filter { categoryId in it.categoryIds }

    // Categories screen: "5 movies" under each card
    fun movieCount(categoryId: Int): Int = moviesInCategory(categoryId).size

    // Movie details: chips like "Action", "Drama"
    fun categoryNames(movie: Movie): List<String> =
        categories.filter { it.id in movie.categoryIds }.map { it.name }
}