package com.example.meapp

data class FilmModel(
    val id: String,
    val posterUrl: String,
    val name: String,
    val description: String?,
    val releaseDate: Int
)

data class FilmTemplate(
    val name: String,
    val posterUrl: String,
    val year: Int
)

object DataRepository {

    var filmsList: List<FilmModel> = emptyList()

    private val availableFilms = listOf(
        FilmTemplate("Snatch", "https://upload.wikimedia.org/wikipedia/en/a/a7/Snatch_ver4.jpg", 2000),
        FilmTemplate("Blood Diamond", "https://upload.wikimedia.org/wikipedia/en/5/5a/Blooddiamondposter.jpg", 2006),
        FilmTemplate("Shutter Island", "https://www.intofilm.org/intofilm-production/scaledcropped/970x546https%3A/s3-eu-west-1.amazonaws.com/images.cdn.filmclub.org/film__16222-shutter-island--hi_res-cf2aa890.jpg/film__16222-shutter-island--hi_res-cf2aa890.jpg", 2009),
        FilmTemplate("Inception", "https://play-lh.googleusercontent.com/buKf27Hxendp3tLNpNtP3E-amP0o4yYV-SGKyS2u-Y3GdGRTyfNCIT5WAVs2OudOz6so5K1jtYdAUKI9nw8", 2010),
        FilmTemplate("Avatar", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSdYGW8kq0HvX2Yzjd4wEco3iHSFAJtfziVFVEh40Mo5BA0vJN2zEpfhOY&s=10", 2009),
        FilmTemplate("The Matrix", "https://m.media-amazon.com/images/I/613ypTLZHsL._AC_UF1000,1000_QL80_.jpg", 1999),
        FilmTemplate("Avatar: The Way of Water", "https://m.media-amazon.com/images/M/MV5BNWI0Y2NkOWEtMmM2OC00MjQ3LWI1YzItZGQxYzQ3NzI4NWZmXkEyXkFqcGc@._V1_.jpg", 2022),
        FilmTemplate("Avatar 3", "https://image.starnewskorea.com/21/2026/01/2026010208090714793_1.jpg", 2025),
        FilmTemplate("Transformers", "https://m.media-amazon.com/images/M/MV5BZjM3ZDA2YmItMzhiMi00ZGI3LTg3ZGQtOTk3Nzk0MDY0ZDZhXkEyXkFqcGc@._V1_QL75_UY281_CR5,0,190,281_.jpg", 2007),
        FilmTemplate("Transformers: Revenge of the Fallen", "https://preview.redd.it/what-exactly-is-the-problem-with-transformers-revenge-of-v0-iv2ehm09jztb1.jpg?width=640&crop=smart&auto=webp&s=abedb6ef1409ff49055dba4401aca0320d688f47", 2009),
        FilmTemplate("Transformers: Dark of the Moon", "https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/p8176375_p_v8_ab.jpg", 2011),
        FilmTemplate("Fight Club", "https://s3.amazonaws.com/nightjarprod/content/uploads/sites/344/2024/08/21164326/pB8BM7pdSp6B6Ih7QZ4DrQ3PmJK-scaled.jpg", 1999),
        FilmTemplate("Se7en", "https://i.redd.it/23iqruq4vg0h1.jpeg", 1995),
        FilmTemplate("Interstellar", "https://m.media-amazon.com/images/I/91vIHsL-zjL._AC_UF894,1000_QL80_.jpg", 2014),
        FilmTemplate("Dune: Part One", "https://m.media-amazon.com/images/M/MV5BOTEwYWFjYmItZWJmNi00MGExLWI1MjktYzRiYjJkNzhiMWIxXkEyXkFqcGdeQXNuZXNodQ@@._V1_QL75_UX500_CR0,0,500,281_.jpg", 2021),
        FilmTemplate("Dune: Part Two", "https://upload.wikimedia.org/wikipedia/en/5/52/Dune_Part_Two_poster.jpeg", 2024),
        FilmTemplate("The Girl with the Dragon Tattoo", "https://m.media-amazon.com/images/M/MV5BMTczNDk4NTQ0OV5BMl5BanBnXkFtZTcwNDAxMDgxNw@@._V1_FMjpg_UX1000_.jpg", 2011),
        FilmTemplate("Knives Out", "https://m.media-amazon.com/images/M/MV5BZDU5ZTRkYmItZjg0Mi00ZTQwLThjMWItNWM3MTMxMzVjZmVjXkEyXkFqcGc@._V1_.jpg", 2019),
        FilmTemplate("Glass Onion: A Knives Out Mystery", "https://s3.amazonaws.com/nightjarprod/content/uploads/sites/192/2022/10/25111047/gOrfE0tX7aLjRR12vveQvBHHGa.jpg", 2022),
        FilmTemplate("The Lord of the Rings: The Fellowship of the Ring", "https://upload.wikimedia.org/wikipedia/en/thumb/4/40/Fellowship.JPG/500px-Fellowship.JPG", 2001),
        FilmTemplate("The Lord of the Rings: The Two Towers", "https://m.media-amazon.com/images/M/MV5BMGQxMDdiOWUtYjc1Ni00YzM1LWE2NjMtZTg3Y2JkMjEzMTJjXkEyXkFqcGc@._V1_QL75_UX190_CR0,7,190,281_.jpg", 2002),
        FilmTemplate("The Lord of the Rings: The Return of the King", "https://upload.wikimedia.org/wikipedia/ru/c/c2/The_Return_of_the_King_%28game%29.jpg", 2003),
        FilmTemplate("Gladiator", "https://upload.wikimedia.org/wikipedia/en/thumb/f/fb/Gladiator_%282000_film_poster%29.png/250px-Gladiator_%282000_film_poster%29.png", 2000),
        FilmTemplate("The Dark Knight", "https://m.media-amazon.com/images/M/MV5BMTMxNTMwODM0NF5BMl5BanBnXkFtZTcwODAyMTk2Mw@@._V1_.jpg", 2008),
        FilmTemplate("Pulp Fiction", "https://upload.wikimedia.org/wikipedia/en/thumb/3/3b/Pulp_Fiction_%281994%29_poster.jpg/250px-Pulp_Fiction_%281994%29_poster.jpg", 1994),
        FilmTemplate("Once Upon a Time... In Hollywood", "https://m.media-amazon.com/images/M/MV5BMzMzNmViNjYtN2ViNi00NDM3LWFlMmItNDYyMGIzY2EzZjE2XkEyXkFqcGc@._V1_FMjpg_UX1000_.jpg", 2019),
        FilmTemplate("La La Land", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTc-cgNyuy5r3n7L23qzOitENLphpQXKYMQsVqEDYMrocivbV4Nd5uz8OArmxRFFtcr0hX9mSfH2xME7X7NxqfuwJ4AWgf5MN5yU_qlEQ&s=10", 2016),
        FilmTemplate("Sicario", "https://m.media-amazon.com/images/I/91wJ9eJby7L._AC_UF1000,1000_QL80_.jpg", 2015),
        FilmTemplate("Sicario: Day of the Soldado", "https://m.media-amazon.com/images/I/81eZMsBfpuL._AC_UF1000,1000_QL80_.jpg", 2018),
        FilmTemplate("Demolition", "https://upload.wikimedia.org/wikipedia/ru/thumb/8/80/%D0%A0%D0%B0%D0%B7%D1%80%D1%83%D1%88%D0%B5%D0%BD%D0%B8%D0%B5_%28%D1%84%D0%B8%D0%BB%D1%8C%D0%BC%29.jpg/250px-%D0%A0%D0%B0%D0%B7%D1%80%D1%83%D1%88%D0%B5%D0%BD%D0%B8%D0%B5_%28%D1%84%D0%B8%D0%BB%D1%8C%D0%BC%29.jpg", 2015)
    )

    fun generateFilms(count: Int) {
        filmsList = List(count) { index ->
            val randomFilm = availableFilms.random()

            FilmModel(
                id = index.toString(),
                name = randomFilm.name,
                posterUrl = randomFilm.posterUrl,
                description = "Описание фильма",
                releaseDate = randomFilm.year
            )
        }
    }
}